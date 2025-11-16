package com.github.mechalopa.regionesanomalae.registry;

import com.github.mechalopa.regionesanomalae.RegionesAnomalae;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

public class ModConfiguredFeatures
{
	public static final ResourceKey<ConfiguredFeature<?, ?>> MYSTICAL_BIRCH = createKey("mystical_birch");
	public static final ResourceKey<ConfiguredFeature<?, ?>> MYSTICAL_BIRCH_BEES_005 = createKey("mystical_birch_bees_005");
	public static final ResourceKey<ConfiguredFeature<?, ?>> SPOOKY_SPRUCE = createKey("spooky_spruce");
	public static final ResourceKey<ConfiguredFeature<?, ?>> MEGA_SPOOKY_SPRUCE = createKey("mega_spooky_spruce");
	public static final ResourceKey<ConfiguredFeature<?, ?>> ALLIUM_MEGABLOOM = createKey("allium_megabloom");
	public static final ResourceKey<ConfiguredFeature<?, ?>> CORNFLOWER_MEGABLOOM = createKey("cornflower_megabloom");
	public static final ResourceKey<ConfiguredFeature<?, ?>> DAISY_MEGABLOOM = createKey("daisy_megabloom");
	public static final ResourceKey<ConfiguredFeature<?, ?>> DANDELION_MEGABLOOM = createKey("dandelion_megabloom");
	public static final ResourceKey<ConfiguredFeature<?, ?>> POPPY_MEGABLOOM = createKey("poppy_megabloom");
	public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_LIME_GLOWCAP_PLANTED = createKey("huge_lime_glowcap_planted");
	public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_SKYBLUE_GLOWCAP_PLANTED = createKey("huge_skyblue_glowcap_planted");
	public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_PINK_GLOWCAP_PLANTED = createKey("huge_pink_glowcap_planted");

	private static ResourceKey<ConfiguredFeature<?, ?>> createKey(String name)
	{
		return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(RegionesAnomalae.MODID, name));
	}
}