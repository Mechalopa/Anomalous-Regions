package com.github.mechalopa.strangebiomez.world.level.block.grower;

import java.util.Optional;

import com.github.mechalopa.strangebiomez.registry.ModConfiguredFeatures;

import net.minecraft.world.level.block.grower.TreeGrower;

public class ModTreeGrower
{
	public static final TreeGrower CYANIC_BIRCH = new TreeGrower("cyanic_birch", Optional.empty(), Optional.of(ModConfiguredFeatures.CYANIC_BIRCH), Optional.of(ModConfiguredFeatures.CYANIC_BIRCH_BEES_005));
	public static final TreeGrower HAUNTED_SPRUCE = new TreeGrower("haunted_spruce", Optional.of(ModConfiguredFeatures.MEGA_HAUNTED_SPRUCE), Optional.of(ModConfiguredFeatures.HAUNTED_SPRUCE), Optional.empty());
}