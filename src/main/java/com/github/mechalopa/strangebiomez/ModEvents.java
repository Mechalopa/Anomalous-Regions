package com.github.mechalopa.strangebiomez;

import java.util.List;

import com.github.mechalopa.strangebiomez.registry.ModItems;
import com.github.mechalopa.strangebiomez.util.ModTags;
import com.github.mechalopa.strangebiomez.util.ModUtils;
import com.github.mechalopa.strangebiomez.world.level.block.PileBlock;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.ExtraMonsterRoomFeature;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.npc.VillagerTrades.ItemListing;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.BasicItemListing;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.event.entity.living.FinalizeSpawnEvent;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.village.WandererTradesEvent;
import net.neoforged.neoforge.registries.datamaps.DataMapsUpdatedEvent;

@SuppressWarnings("removal")
@EventBusSubscriber(modid = StrangeBiomez.MODID, bus = EventBusSubscriber.Bus.GAME)
public class ModEvents
{
	@SubscribeEvent
	public static void onUsingItem(LivingEntityUseItemEvent.Tick event)
	{
		if (event.getDuration() > 0 && event.getEntity() != null && event.getEntity() instanceof Player player && player.level() != null)
		{
			ItemStack stack = event.getItem();

			if (stack.canPerformAction(ItemAbilities.BRUSH_BRUSH))
			{
				HitResult hitresult = ProjectileUtil.getHitResultOnViewVector(player, p -> !p.isSpectator() && p.isPickable(), player.blockInteractionRange());

				if (hitresult instanceof BlockHitResult blockhitresult && hitresult.getType() == HitResult.Type.BLOCK)
				{
					int i = stack.getItem().getUseDuration(stack, player) - event.getDuration() + 1;
					boolean flag = i % 10 == 5;

					if (flag)
					{
						Level level = player.level();
						BlockPos blockpos = blockhitresult.getBlockPos();
						BlockState blockstate = level.getBlockState(blockpos);

						if (!level.isClientSide() && blockstate.getBlock() != null && blockstate.getBlock() instanceof PileBlock pileblock)
						{
							BlockPos blockpos1 = blockpos;

							while (level.getBlockState(blockpos1.above()).is(pileblock))
							{
								blockpos1 = blockpos1.above();
							}

							BlockState blockstate1 = level.getBlockState(blockpos1);
							boolean flag1 = false;
							int j = blockstate1.getValue(PileBlock.LAYERS);

							if (j > 1)
							{
								flag1 = level.setBlock(blockpos1, blockstate1.setValue(PileBlock.LAYERS, Integer.valueOf(Math.min(8, j - 1))), 3);
							}
							else
							{
								flag1 = level.setBlock(blockpos1, (level.getFluidState(blockpos1).isEmpty() ? Blocks.AIR : Blocks.WATER).defaultBlockState(), 3);
							}

							if (flag1)
							{
								Block.popResource(level, blockpos, new ItemStack(pileblock.asItem()));
								ModUtils.shrink(stack, level, player);
							}
						}
					}
				}
			}
		}
	}

	@SubscribeEvent
	public static void onFinalizeSpawn(FinalizeSpawnEvent event)
	{
		if (!event.isCanceled() && event.getLevel() != null && !event.getLevel().isClientSide() && event.getLevel() instanceof ServerLevel serverLevel && (event.getSpawnType() == MobSpawnType.NATURAL || event.getSpawnType() == MobSpawnType.CHUNK_GENERATION || event.getSpawnType() == MobSpawnType.EVENT || event.getSpawnType() == MobSpawnType.JOCKEY || event.getSpawnType() == MobSpawnType.PATROL || event.getSpawnType() == MobSpawnType.REINFORCEMENT || event.getSpawnType() == MobSpawnType.STRUCTURE))
		{
			Mob mob = event.getEntity();

			if (mob != null && serverLevel.getBiome(mob.blockPosition()).is(ModTags.BiomeTags.MOBS_SPAWN_EQUIPPED_WITH_CARVED_PUMPKIN) && mob.getType().is(ModTags.EntityTypeTags.CAN_SPAWN_EQUIPPED_WITH_CARVED_PUMPKIN) && mob.getItemBySlot(EquipmentSlot.HEAD).isEmpty())
			{
				RandomSource randomsource = serverLevel.getRandom();

				if (randomsource.nextFloat() < 0.25F)
				{
					mob.setItemSlot(EquipmentSlot.HEAD, new ItemStack(randomsource.nextFloat() < 0.1F ? Blocks.JACK_O_LANTERN : Blocks.CARVED_PUMPKIN));
					mob.setDropChance(EquipmentSlot.HEAD, 0.0F);
				}
			}
		}
	}

	@SubscribeEvent
	public static void onWandererTrades(WandererTradesEvent event)
	{
		if (ModConfigs.cachedServer.ADDITIONAL_WANDERER_TRADES)
		{
			List<ItemListing> genericTrades = event.getGenericTrades();
			genericTrades.add(new BasicItemListing(5, new ItemStack(ModItems.MYSTICAL_BIRCH_SAPLING.get()), 8, 1, 0.05F));
			genericTrades.add(new BasicItemListing(5, new ItemStack(ModItems.SPOOKY_SPRUCE_SAPLING.get()), 8, 1, 0.05F));
			genericTrades.add(new BasicItemListing(1, new ItemStack(ModItems.LIME_GLOWCAP.get()), 12, 1, 0.05F));
			genericTrades.add(new BasicItemListing(1, new ItemStack(ModItems.SKYBLUE_GLOWCAP.get()), 12, 1, 0.05F));
			genericTrades.add(new BasicItemListing(1, new ItemStack(ModItems.PINK_GLOWCAP.get()), 12, 1, 0.05F));
		}
	}

	@SubscribeEvent
	public static void onDataMapsUpdated(DataMapsUpdatedEvent event)
	{
		ExtraMonsterRoomFeature.refreshMobList(event);
	}
}