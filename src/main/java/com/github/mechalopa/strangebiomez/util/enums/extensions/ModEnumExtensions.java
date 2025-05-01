package com.github.mechalopa.strangebiomez.util.enums.extensions;

import com.github.mechalopa.strangebiomez.StrangeBiomez;
import com.github.mechalopa.strangebiomez.util.ModUtils;

import net.minecraft.world.level.biome.BiomeSpecialEffects;

public class ModEnumExtensions
{
	public static Object magicalForestGrassColorModifier(int idx, Class<?> type)
	{
		return type.cast(switch (idx){
			case 0 -> StrangeBiomez.MODID + ":magical_forest";
			case 1 -> (BiomeSpecialEffects.GrassColorModifier.ColorModifier)(x, z, color) -> ModUtils.getMagicalForestGrassColor(x, z, color);
			default -> throw new IllegalArgumentException("Unexpected parameter index: " + idx);
		});
	}
}