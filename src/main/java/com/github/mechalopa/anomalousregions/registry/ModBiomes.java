package com.github.mechalopa.anomalousregions.registry;

import com.github.mechalopa.anomalousregions.AnomalousRegions;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;

public class ModBiomes
{
	//unused
	public static final ResourceKey<Biome> ELDRITCH_VALLEY = createKey("eldritch_valley");

	private static ResourceKey<Biome> createKey(String name)
	{
		return ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath(AnomalousRegions.MODID, name));
	}
}