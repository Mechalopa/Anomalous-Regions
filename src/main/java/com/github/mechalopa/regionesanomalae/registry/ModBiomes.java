package com.github.mechalopa.regionesanomalae.registry;

import com.github.mechalopa.regionesanomalae.RegionesAnomalae;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;

public class ModBiomes
{
	public static final ResourceKey<Biome> ABANDONED_FIELDS = createKey("abandoned_fields");
	public static final ResourceKey<Biome> BONEYARD = createKey("boneyard");
	public static final ResourceKey<Biome> ELDRITCH_VALLEY = createKey("eldritch_valley");
	public static final ResourceKey<Biome> GLOWCAP_GROTTO = createKey("glowcap_grotto");
	public static final ResourceKey<Biome> GOODLANDS = createKey("goodlands");
	public static final ResourceKey<Biome> HAUNTED_WOODS = createKey("haunted_woods");
	public static final ResourceKey<Biome> INSANE_PEAKS = createKey("insane_peaks");
	public static final ResourceKey<Biome> MAGICAL_FOREST = createKey("magical_forest");
	public static final ResourceKey<Biome> MEGABLOOMING_GARDEN = createKey("megablooming_garden");
	public static final ResourceKey<Biome> PUMPKIN_PATCHES = createKey("pumpkin_patches");
	public static final ResourceKey<Biome> SNOWY_GARDEN = createKey("snowy_garden");
	public static final ResourceKey<Biome> SPIKY_REEFS = createKey("spiky_reefs");
	public static final ResourceKey<Biome> UMBRAL_FOREST = createKey("umbral_forest");
	public static final ResourceKey<Biome> VOLCANIC_PEAKS = createKey("volcanic_peaks");

	private static ResourceKey<Biome> createKey(String name)
	{
		return ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(RegionesAnomalae.MODID, name));
	}
}