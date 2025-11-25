package com.github.mechalopa.regionesanomalae.world.level.block;

import java.util.Optional;

import com.github.mechalopa.regionesanomalae.ModConfigs;
import com.github.mechalopa.regionesanomalae.util.ModTags;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.common.IShearable;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.event.level.BlockGrowFeatureEvent;

public class TallGlowcapBlock extends DoublePlantBlock implements BonemealableBlock, IShearable
{
	public static final MapCodec<TallGlowcapBlock> CODEC = RecordCodecBuilder.mapCodec(p -> p.group(ResourceKey.codec(Registries.CONFIGURED_FEATURE).fieldOf("feature").forGetter(p1 -> p1.feature), propertiesCodec()).apply(p, TallGlowcapBlock::new));
	private final ResourceKey<ConfiguredFeature<?, ?>> feature;

	public TallGlowcapBlock(ResourceKey<ConfiguredFeature<?, ?>> feature, BlockBehaviour.Properties properties)
	{
		super(properties);
		this.feature = feature;
	}

	@Override
	public MapCodec<TallGlowcapBlock> codec()
	{
		return CODEC;
	}

	@Override
	protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos)
	{
		return state.isSolidRender(level, pos) || state.is(ModTags.BlockTags.GLOWCAP_BLOCKS) || state.is(ModTags.BlockTags.GLOWCAP_STEMS) || super.mayPlaceOn(state, level, pos);
	}

	public boolean growGlowcap(ServerLevel level, BlockPos pos, BlockState state, RandomSource random)
	{
		if (state.hasProperty(DoublePlantBlock.HALF) && state.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.LOWER)
		{
			Optional<? extends Holder<ConfiguredFeature<?, ?>>> optional = level.registryAccess().registryOrThrow(Registries.CONFIGURED_FEATURE).getHolder(this.feature);
			BlockGrowFeatureEvent event = EventHooks.fireBlockGrowFeature(level, random, pos, optional.orElse(null));

			if (event.isCanceled())
			{
				return false;
			}

			optional = Optional.ofNullable(event.getFeature());

			if (optional.isEmpty())
			{
				return false;
			}
			else
			{
				level.removeBlock(pos.above(), false);
				level.removeBlock(pos, false);

				if (optional.get().value().place(level, level.getChunkSource().getGenerator(), random, pos))
				{
					return true;
				}
				else
				{
					level.setBlock(pos.above(), state.setValue(DoublePlantBlock.HALF, DoubleBlockHalf.UPPER), 3);
					level.setBlock(pos, state.setValue(DoublePlantBlock.HALF, DoubleBlockHalf.LOWER), 3);
					return false;
				}
			}
		}
		else
		{
			return false;
		}
	}

	@Override
	public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state)
	{
		return ModConfigs.cachedServer.TALL_GLOWCAP_GROW_CHANCE > 0.0D;
	}

	@Override
	public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state)
	{
		return level.getRandom().nextFloat() < ModConfigs.cachedServer.TALL_GLOWCAP_GROW_CHANCE;
	}

	@Override
	public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state)
	{
		if (state.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.LOWER)
		{
			this.growGlowcap(level, pos, state, random);
		}
		else
		{
			BlockPos blockpos = pos.below();
			this.performBonemeal(level, random, blockpos, level.getBlockState(blockpos));
		}
	}

	public static Block create(ResourceKey<ConfiguredFeature<?, ?>> feature, MapColor mapColor)
	{
		return new TallGlowcapBlock(feature, BlockBehaviour.Properties.of().mapColor(mapColor).noCollission().instabreak().sound(SoundType.GRASS).lightLevel(p -> 7).pushReaction(PushReaction.DESTROY));
	}
}