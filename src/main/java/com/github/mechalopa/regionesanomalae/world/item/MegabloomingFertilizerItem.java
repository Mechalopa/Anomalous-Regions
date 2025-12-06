package com.github.mechalopa.regionesanomalae.world.item;

import java.util.Optional;

import javax.annotation.Nullable;

import com.github.mechalopa.regionesanomalae.registry.ModDataMaps;
import com.github.mechalopa.regionesanomalae.util.ModTags;
import com.github.mechalopa.regionesanomalae.util.datamaps.MegabloomingFlower;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.OptionalDispenseItemBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.event.level.BlockGrowFeatureEvent;

public class MegabloomingFertilizerItem extends Item
{
	public MegabloomingFertilizerItem(Item.Properties properties)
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

				if (level instanceof ServerLevel && MegabloomingFertilizerItem.grow(stack, level, blockpos, null))
				{
					if (!level.isClientSide())
					{
						level.levelEvent(1505, blockpos, 15);
					}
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

		if (blockstate1.is(ModTags.BlockTags.MEGABLOOMING_SOILS))
		{
			Holder<Block> holder = blockstate.getBlockHolder();
			MegabloomingFlower data = holder.getData(ModDataMaps.MEGABLOOMING_FLOWERS);

			if (data != null && data.megabloomFeature() != null && data.chance() > 0.0F)
			{
				if (level instanceof ServerLevel)
				{
					if (level.getRandom().nextDouble() < data.chance())
					{
						growFeature((ServerLevel)level, pos, blockstate, level.getRandom(), data.megabloomFeature());
					}

					stack.shrink(1);
				}

				return true;
			}
		}

		return false;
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

	public static boolean growableToMegabloom(BlockState state)
	{
		Holder<Block> holder = state.getBlockHolder();
		MegabloomingFlower data = holder.getData(ModDataMaps.MEGABLOOMING_FLOWERS);
		return data != null && data.megabloomFeature() != null && data.chance() > 0.0F;
	}
}