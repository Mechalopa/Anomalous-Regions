package com.github.mechalopa.anomalousregions.util;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.biome.Biome;

public class ModUtils
{
	public static int getMagicalForestGrassColor(double x, double z, int color)
	{
		return getGrassColor(x, z, 5233023, 6470055, 0.15D, 0.05D);
	}

	@SuppressWarnings("removal")
	public static int getGrassColor(double x, double z, int primaryColor, int secondaryColor, double scale, double threshold)
	{
		final double groundValue = Biome.BIOME_INFO_NOISE.get(x * scale, z * scale);
		return groundValue < threshold ? primaryColor : secondaryColor;
	}

	public static boolean canPlace(BlockPos origin, BlockPos pos)
	{
	    return Math.abs((pos.getX() >> 4) - (origin.getX() >> 4)) <= 1 && Math.abs((pos.getZ() >> 4) - (origin.getZ() >> 4)) <= 1;
	}
}