package com.github.mechalopa.regionesanomalae.world.level.block;

import com.github.mechalopa.regionesanomalae.ModConfigs;
import com.github.mechalopa.regionesanomalae.registry.ModBlocks;
import com.github.mechalopa.regionesanomalae.util.ModTags;
import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.common.IShearable;

public class GlowcapBlock extends BushBlock implements BonemealableBlock, IShearable
{
	public static final MapCodec<GlowcapBlock> CODEC = simpleCodec(GlowcapBlock::new);
	protected static final VoxelShape SHAPE = Block.box(4.0D, 0.0D, 4.0D, 12.0D, 9.0D, 12.0D);

	public GlowcapBlock(BlockBehaviour.Properties properties)
	{
		super(properties);
	}

	@Override
	public MapCodec<GlowcapBlock> codec()
	{
		return CODEC;
	}

	@Override
	protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos)
	{
		return state.isSolidRender(level, pos) || state.is(ModTags.BlockTags.GLOWCAP_BLOCKS) || state.is(ModTags.BlockTags.GLOWCAP_STEMS) || super.mayPlaceOn(state, level, pos);
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context)
	{
		return SHAPE;
	}

	@Override
	public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state)
	{
		return ModConfigs.cachedServer.GLOWCAP_GROW_CHANCE > 0.0D && this.getTallGlowcap(state).defaultBlockState().canSurvive(level, pos) && level.isEmptyBlock(pos.above());
	}

	@Override
	public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state)
	{
		return level.getRandom().nextFloat() < ModConfigs.cachedServer.GLOWCAP_GROW_CHANCE;
	}

	@Override
	public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state)
	{
		TallGlowcapBlock tallglowcapblock = this.getTallGlowcap(state);

		if (tallglowcapblock.defaultBlockState().canSurvive(level, pos) && level.isEmptyBlock(pos.above()))
		{
			TallGlowcapBlock.placeAt(level, tallglowcapblock.defaultBlockState(), pos, 2);
		}
	}

	protected TallGlowcapBlock getTallGlowcap(BlockState state)
	{
		return (TallGlowcapBlock)(state.is(ModBlocks.PINK_GLOWCAP.get()) ? ModBlocks.TALL_PINK_GLOWCAP.get() : state.is(ModBlocks.SKYBLUE_GLOWCAP.get()) ? ModBlocks.TALL_SKYBLUE_GLOWCAP.get() : ModBlocks.TALL_LIME_GLOWCAP.get());
	}

	public static Block create(MapColor mapColor)
	{
		return new GlowcapBlock(BlockBehaviour.Properties.of().mapColor(mapColor).noCollission().instabreak().sound(SoundType.GRASS).lightLevel(p -> 7).pushReaction(PushReaction.DESTROY));
	}
}