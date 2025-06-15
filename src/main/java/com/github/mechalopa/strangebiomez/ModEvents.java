package com.github.mechalopa.strangebiomez;

import java.util.List;

import com.github.mechalopa.strangebiomez.registry.ModItems;
import com.github.mechalopa.strangebiomez.util.ModTags;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.ExtraMonsterRoomFeature;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.npc.VillagerTrades.ItemListing;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.BasicItemListing;
import net.neoforged.neoforge.event.entity.living.FinalizeSpawnEvent;
import net.neoforged.neoforge.event.village.WandererTradesEvent;
import net.neoforged.neoforge.registries.datamaps.DataMapsUpdatedEvent;

@EventBusSubscriber(modid = StrangeBiomez.MODID, bus = EventBusSubscriber.Bus.GAME)
public class ModEvents
{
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
	public static void onWandererTrades(WandererTradesEvent event)
	{
		if (ModConfigs.cachedServer.ADDITIONAL_WANDERER_TRADES)
		{
			List<ItemListing> genericTrades = event.getGenericTrades();
			genericTrades.add(new BasicItemListing(5, new ItemStack(ModItems.MYSTICAL_BIRCH_SAPLING.get()), 8, 1, 0.05F));
			genericTrades.add(new BasicItemListing(5, new ItemStack(ModItems.SPOOKY_SPRUCE_SAPLING.get()), 8, 1, 0.05F));
			genericTrades.add(new BasicItemListing(1, new ItemStack(ModItems.CURLY_GRASS.get()), 12, 1, 0.05F));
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