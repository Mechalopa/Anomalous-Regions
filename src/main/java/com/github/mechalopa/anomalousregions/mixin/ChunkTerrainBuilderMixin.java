package com.github.mechalopa.anomalousregions.mixin;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import com.github.mechalopa.anomalousregions.util.ModTags;

import net.minecraft.core.Holder;
import net.minecraft.util.Mth;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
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
			extendEldritchValley(((SurfaceExtensionsAccessor)(Object)this.surfaceExtensions), column, blockX, blockZ, initialHeight);
		}
	}

	private static void extendEldritchValley(SurfaceExtensionsAccessor extensions, NoiseColumn column, int blockX, int blockZ, int initialHeight)
	{
		final double d0 = extensions.anomalousregions$badlandsSurfaceNoise().get(blockX, 0.0D, blockZ) * 8.25D;
		final double pillarNoiseScale = 0.15D;
		final double pillarBuffer = Math.min(Math.abs(d0), extensions.anomalousregions$badlandsPillarNoise().get(blockX * pillarNoiseScale, 0.0D, blockZ * pillarNoiseScale) * 15.0F);

		if (pillarBuffer > 0.0D)
		{
			final double floorNoiseSampleResolution = 0.75D;
			final double floorAmplitude = 1.5D;
			final double pillarFloor = Math.abs(extensions.anomalousregions$badlandsPillarRoofNoise().get(blockX * floorNoiseSampleResolution, 0.0D, blockZ * floorNoiseSampleResolution) * floorAmplitude);
			final double extensionTop = (64 + (d0 > 0.0D ? 8 : 0)) + Math.min(pillarBuffer * pillarBuffer * 2.5D, Math.ceil(pillarFloor * 50.0D) + 24.0D);
			int startBlockY = Math.min(Mth.floor(extensionTop), column.maxBlockY());
			final int i = initialHeight - extensions.anomalousregions$seaLevel();

			if (i >= 16)
			{
				int base = i >= 64 ? 64 : i >= 48 ? 48 : 16;
				startBlockY += Math.min(i - base, 80);
			}

			if (column.topBlockY() + 1 <= startBlockY)
			{
				for (int y = startBlockY; y >= column.minBlockY(); y--)
				{
					BlockState block = column.getBlock(y);

					if (block == NoiseColumn.SOLID)
					{
						break;
					}

					if (block.is(Blocks.WATER))
					{
						return;
					}
				}

				for (int y = startBlockY; y >= column.minBlockY() && column.isEmpty(y); y--)
				{
					column.setSolid(y);
				}
			}
		}
	}

	@SuppressWarnings("deprecation")
	@Shadow
	@Final
	public SurfaceExtensions surfaceExtensions;
}