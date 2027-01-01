package com.github.mechalopa.anomalousregions.world.level.levelgen;

import com.github.mechalopa.anomalousregions.mixin.SurfaceExtensionsAccessor;

import net.minecraft.util.Mth;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.NoiseColumn;

public class ModSurfaceExtensions
{
	public static void extendEldritchValley(SurfaceExtensionsAccessor extensions, NoiseColumn column, int blockX, int blockZ, int initialHeight)
	{
		final double surfaceNoise = extensions.anomalousregions$badlandsSurfaceNoise().get(blockX, 0.0D, blockZ) * 8.25D;
		final double pillarNoiseScale = 0.15D;
		final double pillarBuffer = Math.min(Math.abs(surfaceNoise), extensions.anomalousregions$badlandsPillarNoise().get(blockX * pillarNoiseScale, 0.0D, blockZ * pillarNoiseScale) * 15.0F);

		if (pillarBuffer > 0.0D)
		{
			final double floorNoiseSampleResolution = 0.75D;
			final double pillarFloor = Math.abs(extensions.anomalousregions$badlandsPillarRoofNoise().get(blockX * floorNoiseSampleResolution, 0.0D, blockZ * floorNoiseSampleResolution) * 1.5D);
			final double extensionTop = (64 + (surfaceNoise > 0.0D ? 8 : 0)) + Math.min(pillarBuffer * pillarBuffer * 2.5D, Math.ceil(pillarFloor * 50.0D) + 24.0D);
			int startBlockY = Math.min(Mth.floor(extensionTop), column.maxBlockY());
			final int heightAboveSeaLevel = initialHeight - extensions.anomalousregions$seaLevel();

			if (heightAboveSeaLevel >= 16)
			{
				int heightThreshold = heightAboveSeaLevel >= 64 ? 64 : heightAboveSeaLevel >= 48 ? 48 : 16;
				startBlockY += Math.min(heightAboveSeaLevel - heightThreshold, 80);
			}

			if (column.topBlockY() + 1 <= startBlockY)
			{
				for (int y = startBlockY; y >= column.minBlockY(); y--)
				{
					BlockState blockState = column.getBlock(y);

					if (blockState == NoiseColumn.SOLID)
					{
						break;
					}

					if (blockState.is(Blocks.WATER))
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
}