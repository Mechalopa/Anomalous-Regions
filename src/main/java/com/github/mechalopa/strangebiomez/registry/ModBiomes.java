package com.github.mechalopa.strangebiomez.registry;

import com.github.mechalopa.strangebiomez.StrangeBiomez;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;

public class ModBiomes
{
	public static final ResourceKey<Biome> ELDRITCH_VALLEY = createKey("eldritch_valley");
	public static final ResourceKey<Biome> HAUNTED_WOODS = createKey("haunted_woods");
	public static final ResourceKey<Biome> INSANE_PEAKS = createKey("insane_peaks");
	public static final ResourceKey<Biome> MAGICAL_FOREST = createKey("magical_forest");
	public static final ResourceKey<Biome> MEGABLOOM_GARDEN = createKey("megabloom_garden");
	public static final ResourceKey<Biome> PUMPKIN_FIELDS = createKey("pumpkin_fields");
//	public static final ResourceKey<Biome> SUBTERRANEAN_DEN = createKey("subterranean_den");
	public static final ResourceKey<Biome> SPIKY_REEFS = createKey("spiky_reefs");

	private static ResourceKey<Biome> createKey(String name)
	{
		return ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(StrangeBiomez.MODID, name));
	}
}