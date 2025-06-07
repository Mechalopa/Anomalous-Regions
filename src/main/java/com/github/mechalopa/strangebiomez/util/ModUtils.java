package com.github.mechalopa.strangebiomez.util;

import javax.annotation.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.feature.DripstoneUtils;

public class ModUtils
{
	public static void shrink(ItemStack stack, ServerLevel serverLevel, @Nullable LivingEntity livingEntity)
	{
		if (stack != null && !stack.isEmpty() && stack.getItem() != null)
		{
			if (!stack.isDamageableItem())
			{
				stack.shrink(1);
			}
			else if (livingEntity != null)
			{
				EquipmentSlot equipmentslot = stack.equals(livingEntity.getItemBySlot(EquipmentSlot.OFFHAND)) ? EquipmentSlot.OFFHAND : EquipmentSlot.MAINHAND;
				stack.hurtAndBreak(1, livingEntity, equipmentslot);
			}
			else
			{
				stack.hurtAndBreak(1, serverLevel, null, p -> {});
			}
		}
	}

	@SuppressWarnings("removal")
	public static int getMagicalForestGrassColor(double x, double z, int color)
	{
		double d0 = Biome.BIOME_INFO_NOISE.getValue(x * 0.15D, z * 0.15D, false);
		return d0 < 0.05D ? 5233023 : 6470055;
	}

	public static boolean isEmptyOrWater(LevelAccessor level, BlockPos pos)
	{
		return level.isStateAtPosition(pos, DripstoneUtils::isEmptyOrWater);
	}

	public static boolean isEmptyOrWaterOrLava(LevelAccessor level, BlockPos pos)
	{
		return level.isStateAtPosition(pos, DripstoneUtils::isEmptyOrWaterOrLava);
	}

	@SuppressWarnings("deprecation")
	public static int getSeaLevel(LevelReader level)
	{
		return level.getSeaLevel();
	}
}