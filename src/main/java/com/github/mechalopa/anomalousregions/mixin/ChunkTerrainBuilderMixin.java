package com.github.mechalopa.anomalousregions.mixin;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import com.github.mechalopa.anomalousregions.util.ModTags;
import com.github.mechalopa.anomalousregions.world.level.levelgen.ModSurfaceExtensions;

import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.chunk.CarvingMask;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.ChunkTerrainBuilder;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.levelgen.NoiseColumn;
import net.minecraft.world.level.levelgen.SurfaceExtensions;
import net.minecraft.world.level.levelgen.densityfunction.DensityVolume;

@Mixin(ChunkTerrainBuilder.class)
public abstract class ChunkTerrainBuilderMixin
{
	@Inject(method = "fillChunk", at = @At(value = "INVOKE", target="Lnet/minecraft/core/Holder;is(Lnet/minecraft/resources/ResourceKey;)Z", ordinal = 0, shift = At.Shift.AFTER), locals = LocalCapture.CAPTURE_FAILEXCEPTION)
	public void anomalousregions$fillChunk(final ChunkAccess chunk, final NoiseChunk noiseChunk, final CarvingMask carvingMask, CallbackInfo ci, DensityVolume volume, int x, int blockX, int z, int blockZ, NoiseColumn column, int initialHeight, Holder<Biome> surfaceBiome)
	{
		if (surfaceBiome.is(ModTags.BiomeTags.HAS_ELDRITCH_VALLEY_HOODOOS))
		{
			ModSurfaceExtensions.extendEldritchValley(((SurfaceExtensionsAccessor)(Object)this.surfaceExtensions), column, blockX, blockZ, initialHeight);
		}
	}

	@SuppressWarnings("deprecation")
	@Shadow
	@Final
	public SurfaceExtensions surfaceExtensions;
}