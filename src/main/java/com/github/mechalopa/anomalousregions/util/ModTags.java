package com.github.mechalopa.anomalousregions.util;

import com.github.mechalopa.anomalousregions.AnomalousRegions;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.biome.Biome;

public class ModTags
{
	public static final class BiomeTags
	{
		public static final TagKey<Biome> HAS_ELDRITCH_VALLEY_HOODOOS = createBiomeTag("has_eldritch_valley_hoodoos");
		public static final TagKey<Biome> SPAWNS_MOBS_WITH_CARVED_PUMPKIN = createBiomeTag("spawns_mobs_with_carved_pumpkin");
		public static final TagKey<Biome> SPAWNS_SKELETON_HORSEMEN_NATURALLY = createBiomeTag("spawns_skeleton_horsemen_naturally");
	}

	public static final class EntityTypeTags
	{
		public static final TagKey<EntityType<?>> CAN_SPAWN_AS_SKELETON_HORSEMAN = createEntityTypeTag("can_spawn_as_skeleton_horseman");
		public static final TagKey<EntityType<?>> CAN_SPAWN_WEARING_CARVED_PUMPKIN = createEntityTypeTag("can_spawn_wearing_carved_pumpkin");
	}

	private static TagKey<Biome> createBiomeTag(String name)
	{
		return TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath(AnomalousRegions.MODID, name));
	}

	private static TagKey<EntityType<?>> createEntityTypeTag(String name)
	{
		return TagKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(AnomalousRegions.MODID, name));
	}
}