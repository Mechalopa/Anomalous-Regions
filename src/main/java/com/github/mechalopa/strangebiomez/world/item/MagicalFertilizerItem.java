package com.github.mechalopa.strangebiomez.world.item;

import java.util.Optional;

import javax.annotation.Nullable;

import com.github.mechalopa.strangebiomez.registry.ModConfiguredFeatures;
import com.github.mechalopa.strangebiomez.util.ModTags;
import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Pair;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.OptionalDispenseItemBehavior;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.util.ParticleUtils;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.event.level.BlockGrowFeatureEvent;

public class MagicalFertilizerItem extends Item
{
	public static final ImmutableList<Pair<TagKey<Block>, ResourceKey<ConfiguredFeature<?, ?>>>> MEGABLOOM_FEATURE_KEY_FROM_BLOCK_TAGS = ImmutableList.of(
			Pair.of(ModTags.BlockTags.GROWABLE_TO_DANDELION_MEGABLOOM, ModConfiguredFeatures.DANDELION_MEGABLOOM),
			Pair.of(ModTags.BlockTags.GROWABLE_TO_POPPY_MEGABLOOM, ModConfiguredFeatures.POPPY_MEGABLOOM),
			Pair.of(ModTags.BlockTags.GROWABLE_TO_ALLIUM_MEGABLOOM, ModConfiguredFeatures.ALLIUM_MEGABLOOM),
			Pair.of(ModTags.BlockTags.GROWABLE_TO_DAISY_MEGABLOOM, ModConfiguredFeatures.DAISY_MEGABLOOM),
			Pair.of(ModTags.BlockTags.GROWABLE_TO_CORNFLOWER_MEGABLOOM, ModConfiguredFeatures.CORNFLOWER_MEGABLOOM));

	public MagicalFertilizerItem(Item.Properties properties)
	{
		super(properties);
		DispenserBlock.registerBehavior(this, new OptionalDispenseItemBehavior()
		{
			@Override
			protected ItemStack execute(BlockSource source, ItemStack stack)
			{
				this.setSuccess(true);
				Level level = source.level();
				BlockPos blockpos = source.pos().relative(source.state().getValue(DispenserBlock.FACING));

				if (level instanceof ServerLevel && MagicalFertilizerItem.grow(stack, level, blockpos, null))
				{
					if (!level.isClientSide())
					{
						level.levelEvent(1505, blockpos, 15);
					}

					addGrowthParticles(level, blockpos, 15);
				}
				else
				{
					this.setSuccess(false);
				}

				return stack;
			}
		});
	}

	@Override
	public InteractionResult useOn(UseOnContext context)
	{
		Level level = context.getLevel();
		BlockPos blockpos = context.getClickedPos();

		if (grow(context.getItemInHand(), level, blockpos, context.getPlayer()))
		{
			if (!level.isClientSide())
			{
				context.getPlayer().gameEvent(GameEvent.ITEM_INTERACT_FINISH);
				level.levelEvent(1505, blockpos, 15);
			}

			addGrowthParticles(level, blockpos, 15);

			return InteractionResult.sidedSuccess(level.isClientSide());
		}
		else
		{
			return InteractionResult.PASS;
		}
	}

	public static boolean grow(ItemStack stack, Level level, BlockPos pos, @Nullable Player player)
	{
		BlockState blockstate = level.getBlockState(pos);
		BlockState blockstate1 = level.getBlockState(pos.below());

		if (blockstate1.is(ModTags.BlockTags.MEGABLOOM_GROW_BLOCK))
		{
			ResourceKey<ConfiguredFeature<?, ?>> megabloomfeaturekey = getMegabloomFeatureKey(blockstate);

			if (megabloomfeaturekey != null)
			{
				if (level instanceof ServerLevel)
				{
					if (level.getRandom().nextDouble() < 0.45D)
					{
						growFeature((ServerLevel)level, pos, blockstate, level.getRandom(), megabloomfeaturekey);
					}

					stack.shrink(1);
				}

				return true;
			}
		}

		return false;
	}

	@Nullable
	public static ResourceKey<ConfiguredFeature<?, ?>> getMegabloomFeatureKey(BlockState state)
	{
		for (Pair<TagKey<Block>, ResourceKey<ConfiguredFeature<?, ?>>> pair : MEGABLOOM_FEATURE_KEY_FROM_BLOCK_TAGS)
		{
			if (state.is(pair.getFirst()))
			{
				return pair.getSecond();
			}
		}

		return null;
	}

	public static boolean growFeature(ServerLevel level, BlockPos pos, BlockState state, RandomSource random, ResourceKey<ConfiguredFeature<?, ?>> feature)
	{
		Optional<? extends Holder<ConfiguredFeature<?, ?>>> optional = level.registryAccess().registryOrThrow(Registries.CONFIGURED_FEATURE).getHolder(feature);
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
			level.removeBlock(pos, false);

			if (optional.get().value().place(level, level.getChunkSource().getGenerator(), random, pos))
			{
				return true;
			}
			else
			{
				level.setBlock(pos, state, 3);
				return false;
			}
		}
	}

    public static void addGrowthParticles(LevelAccessor level, BlockPos pos, int data)
    {
		if (!(level.getBlockState(pos).getBlock() instanceof BonemealableBlock))
		{
			ParticleUtils.spawnParticleInBlock(level, pos, data, ParticleTypes.HAPPY_VILLAGER);
        }
    }
}