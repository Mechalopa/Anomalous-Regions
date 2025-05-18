package com.github.mechalopa.strangebiomez;

import java.util.List;

import com.github.mechalopa.strangebiomez.registry.ModBlocks;
import com.github.mechalopa.strangebiomez.registry.ModItems;
import com.github.mechalopa.strangebiomez.util.ModTags;
import com.github.mechalopa.strangebiomez.util.ModUtils;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.ExtraMonsterRoomFeature;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.npc.VillagerTrades.ItemListing;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.BasicItemListing;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.event.entity.living.FinalizeSpawnEvent;
import net.neoforged.neoforge.event.entity.player.BonemealEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.village.WandererTradesEvent;
import net.neoforged.neoforge.registries.datamaps.DataMapsUpdatedEvent;

@EventBusSubscriber(modid = StrangeBiomez.MODID, bus = EventBusSubscriber.Bus.GAME)
public class ModEvents
{
	@SubscribeEvent
	public static void onBonemeal(BonemealEvent event)
	{
		if (!event.isCanceled() && !event.getLevel().isClientSide() && event.getLevel() instanceof ServerLevel && event.getState() != null)
		{
			ServerLevel serverLevel = (ServerLevel)event.getLevel();
			BlockPos pos = event.getPos();

			if (ModConfigs.cachedServer.TWISTING_DEAD_BUSH_CONVERT_CHANCE > 0.0D && event.getState().is(ModTags.BlockTags.CONVERTABLE_TO_TWISTING_DEAD_BUSH) && serverLevel.getBiome(pos).is(ModTags.BiomeTags.PRODUCES_TWISTING_DEAD_BUSH) && convertTwistingDeadBush(serverLevel, pos, serverLevel.getRandom(), ModConfigs.cachedServer.TWISTING_DEAD_BUSH_CONVERT_CHANCE, event))
			{
				ModUtils.shrink(event.getStack(), serverLevel, event.getPlayer());
			}
		}
	}

	private static boolean convertTwistingDeadBush(ServerLevel serverLevel, BlockPos blockpos, RandomSource random, double chance, BonemealEvent event)
	{
		BlockState blockState = ModBlocks.TWISTING_DEAD_BUSH.get().defaultBlockState();

		if (blockState.canSurvive(serverLevel, blockpos) && serverLevel.isEmptyBlock(blockpos.above()))
		{
			if (random.nextDouble() < chance)
			{
				BlockPos blockpos1 = blockpos.above();
				serverLevel.setBlockAndUpdate(blockpos, DoublePlantBlock.copyWaterloggedFrom(serverLevel, blockpos, blockState.setValue(DoublePlantBlock.HALF, DoubleBlockHalf.LOWER)));
				serverLevel.setBlockAndUpdate(blockpos1, DoublePlantBlock.copyWaterloggedFrom(serverLevel, blockpos1, blockState.setValue(DoublePlantBlock.HALF, DoubleBlockHalf.UPPER)));
			}

			event.setSuccessful(true);
			return true;
		}

		return false;
	}

	@SubscribeEvent
	public static void onFinalizeSpawn(FinalizeSpawnEvent event)
	{
		if (!event.isCanceled() && event.getLevel() != null && !event.getLevel().isClientSide() && event.getLevel() instanceof ServerLevel && (event.getSpawnType() == MobSpawnType.NATURAL || event.getSpawnType() == MobSpawnType.CHUNK_GENERATION || event.getSpawnType() == MobSpawnType.EVENT || event.getSpawnType() == MobSpawnType.JOCKEY || event.getSpawnType() == MobSpawnType.PATROL || event.getSpawnType() == MobSpawnType.REINFORCEMENT || event.getSpawnType() == MobSpawnType.STRUCTURE))
		{
			ServerLevel serverLevel = (ServerLevel)event.getLevel();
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
	public static void onBlockBreak(BlockEvent.BreakEvent event)
	{
		if (!event.isCanceled() && !event.getLevel().isClientSide() && event.getPlayer() != null && event.getState() != null && event.getState().is(ModBlocks.SILVER_SPROUTS.get()))
		{
			Player player = event.getPlayer();

			if (!player.isSpectator() && player.isAlive() && player.getRandom().nextDouble() < ModConfigs.cachedServer.SILVER_SPROUTS_INFESTED_EFFECT_CHANCE)
			{
				ItemStack stack = player.getMainHandItem();

				if (stack.isEmpty() || (!stack.canPerformAction(ItemAbilities.SHEARS_DIG) && !EnchantmentHelper.hasTag(stack, ModTags.EnchantmentTags.PREVENTS_SILVER_SPROUTS_INFESTED_EFFECTS)))
				{
					player.addEffect(new MobEffectInstance(MobEffects.INFESTED, 100, 0));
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
			genericTrades.add(new BasicItemListing(5, new ItemStack(ModItems.CYANIC_BIRCH_SAPLING.get()), 8, 1, 0.05F));
			genericTrades.add(new BasicItemListing(5, new ItemStack(ModItems.HAUNTED_SPRUCE_SAPLING.get()), 8, 1, 0.05F));
			genericTrades.add(new BasicItemListing(1, new ItemStack(ModItems.CURLY_GRASS.get()), 12, 1, 0.05F));
			genericTrades.add(new BasicItemListing(1, new ItemStack(ModItems.GLOWCAP.get()), 12, 1, 0.05F));
			genericTrades.add(new BasicItemListing(1, new ItemStack(ModItems.MAGICAL_GLOWCAP.get()), 12, 1, 0.05F));
		}
	}

	@SubscribeEvent
	public static void onDataMapsUpdated(DataMapsUpdatedEvent event)
	{
		ExtraMonsterRoomFeature.refreshMobList(event);
	}
}