package com.github.mechalopa.strangebiomez.registry;

import com.github.mechalopa.strangebiomez.StrangeBiomez;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

public class ModConfiguredFeatures
{
	public static final ResourceKey<ConfiguredFeature<?, ?>> CYANIC_BIRCH = createKey("cyanic_birch");
	public static final ResourceKey<ConfiguredFeature<?, ?>> CYANIC_BIRCH_BEES_005 = createKey("cyanic_birch_bees_005");
	public static final ResourceKey<ConfiguredFeature<?, ?>> HAUNTED_SPRUCE = createKey("haunted_spruce");
	public static final ResourceKey<ConfiguredFeature<?, ?>> MEGA_HAUNTED_SPRUCE = createKey("mega_haunted_spruce");

	private static ResourceKey<ConfiguredFeature<?, ?>> createKey(String name)
	{
		return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(StrangeBiomez.MODID, name));
	}
}