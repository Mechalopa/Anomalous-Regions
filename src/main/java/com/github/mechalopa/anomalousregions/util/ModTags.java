package com.github.mechalopa.anomalousregions.util;

import com.github.mechalopa.anomalousregions.AnomalousRegions;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;

public class ModTags
{
	public static final class BiomeTags
	{
		public static final TagKey<Biome> HAS_ELDRITCH_VALLEY_HOODOOS = createBiomeTag("has_eldritch_valley_hoodoos");
	}

	private static TagKey<Biome> createBiomeTag(String name)
	{
		return TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath(AnomalousRegions.MODID, name));
	}
}