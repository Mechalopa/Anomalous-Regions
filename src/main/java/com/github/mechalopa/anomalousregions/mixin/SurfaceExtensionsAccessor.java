package com.github.mechalopa.anomalousregions.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.world.level.levelgen.SurfaceExtensions;
import net.minecraft.world.level.levelgen.synth.Noise;

@SuppressWarnings("deprecation")
@Mixin(SurfaceExtensions.class)
public interface SurfaceExtensionsAccessor
{
	@Accessor("seaLevel")
	public int anomalousregions$seaLevel();

	@Accessor("badlandsPillarNoise")
	public Noise anomalousregions$badlandsPillarNoise();
	
	@Accessor("badlandsPillarRoofNoise")
	public Noise anomalousregions$badlandsPillarRoofNoise();
	
	@Accessor("badlandsSurfaceNoise")
	public Noise anomalousregions$badlandsSurfaceNoise();
}