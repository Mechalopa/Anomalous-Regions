package com.github.mechalopa.regionesanomalae.registry;

import com.github.mechalopa.regionesanomalae.RegionesAnomalae;
import com.github.mechalopa.regionesanomalae.util.datamaps.MegabloomingFlower;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.datamaps.DataMapType;

public class ModDataMaps
{
	public static final DataMapType<Block, MegabloomingFlower> MEGABLOOMING_FLOWERS = DataMapType.builder(ResourceLocation.fromNamespaceAndPath(RegionesAnomalae.MODID, "megablooming_flowers"), Registries.BLOCK, MegabloomingFlower.CODEC).synced(MegabloomingFlower.CODEC, false).build();
}