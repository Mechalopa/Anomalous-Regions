package com.github.mechalopa.regionesanomalae.world.level.block.grower;

import java.util.Optional;

import com.github.mechalopa.regionesanomalae.registry.ModConfiguredFeatures;

import net.minecraft.world.level.block.grower.TreeGrower;

public class ModTreeGrower
{
	public static final TreeGrower MYSTICAL_BIRCH = new TreeGrower("mystical_birch", Optional.empty(), Optional.of(ModConfiguredFeatures.MYSTICAL_BIRCH), Optional.of(ModConfiguredFeatures.MYSTICAL_BIRCH_BEES_005));
	public static final TreeGrower SPOOKY_SPRUCE = new TreeGrower("spooky_spruce", Optional.of(ModConfiguredFeatures.MEGA_SPOOKY_SPRUCE), Optional.of(ModConfiguredFeatures.SPOOKY_SPRUCE), Optional.empty());
	public static final TreeGrower UMBRAL_TREE = new TreeGrower("umbral_tree", Optional.of(ModConfiguredFeatures.UMBRAL_TREE), Optional.empty(), Optional.empty());
}