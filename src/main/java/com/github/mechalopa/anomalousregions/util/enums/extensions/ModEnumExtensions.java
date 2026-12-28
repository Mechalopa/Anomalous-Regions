package com.github.mechalopa.anomalousregions.util.enums.extensions;

import com.github.mechalopa.anomalousregions.AnomalousRegions;
import com.github.mechalopa.anomalousregions.util.ModUtils;

import net.minecraft.world.level.biome.BiomeSpecialEffects;

public class ModEnumExtensions
{
	public static Object magicalForestGrassColorModifier(int idx, Class<?> type)
	{
		return type.cast(switch (idx)
		{
			case 0 -> AnomalousRegions.MODID + ":magical_forest";
			case 1 -> (BiomeSpecialEffects.GrassColorModifier.ColorModifier)(x, z, color) -> ModUtils.getMagicalForestGrassColor(x, z, color);
			default -> throw new IllegalArgumentException("Unexpected parameter index: " + idx);
		}); 
	}
}