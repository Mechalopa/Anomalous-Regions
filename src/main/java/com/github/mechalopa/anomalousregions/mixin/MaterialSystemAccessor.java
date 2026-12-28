package com.github.mechalopa.anomalousregions.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.world.level.levelgen.PositionalRandomFactory;
import net.minecraft.world.level.levelgen.material.MaterialSystem;

@Mixin(MaterialSystem.class)
public interface MaterialSystemAccessor
{
	@Accessor("noiseRandom")
	public PositionalRandomFactory anomalousregions$noiseRandom();
}