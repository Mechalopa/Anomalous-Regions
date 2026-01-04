package com.github.mechalopa.regionesanomalae.util;

import java.util.List;
import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.feature.DripstoneUtils;
import net.minecraft.world.level.material.Fluids;

public class ModUtils
{
	public static int getMysticalBirchPrimaryColor()
	{
		return 5420751;
	}

	public static int getMysticalBirchSecondaryColor()
	{
		return 4623555;
	}

	public static int getSpookySprucePrimaryColor()
	{
		return 8814946;
	}

	public static int getSpookySpruceSecondaryColor()
	{
		return 6513734;
	}

	public static int getUmbralColor()
	{
		return 5985635;
	}

	public static int getMagicalForestGrassColor(double x, double z, int color)
	{
		return getGrassColor(x, z, 5233023, 6470055, 0.15D, 0.05D, false);
	}

	@SuppressWarnings("removal")
	public static int getGrassColor(double x, double z, int primaryColor, int secondaryColor, double scale, double threshold, boolean useNoiseOffsets)
	{
		final double d0 = Biome.BIOME_INFO_NOISE.getValue(x * scale, z * scale, useNoiseOffsets);
		return d0 < threshold ? primaryColor : secondaryColor;
	}

	public static boolean isEmptyOrWater(LevelAccessor level, BlockPos pos)
	{
		return level.isStateAtPosition(pos, DripstoneUtils::isEmptyOrWater);
	}

	public static boolean isEmptyOrWaterOrLava(LevelAccessor level, BlockPos pos)
	{
		return level.isStateAtPosition(pos, DripstoneUtils::isEmptyOrWaterOrLava);
	}

	public static BlockState tryWaterlogged(LevelAccessor level, BlockPos pos, BlockState state)
	{
		if (state.hasProperty(BlockStateProperties.WATERLOGGED))
		{
			boolean flag = level.getFluidState(pos).getType() == Fluids.WATER;

			if (state.getValue(BlockStateProperties.WATERLOGGED).booleanValue() ^ flag)
			{
				return state.setValue(BlockStateProperties.WATERLOGGED, Boolean.valueOf(flag));
			}
		}

		return state;
	}

	@SuppressWarnings("deprecation")
	public static int getSeaLevel(LevelReader level)
	{
		return level.getSeaLevel();
	}

	public static boolean always(BlockState state, BlockGetter level, BlockPos pos)
	{
		return true;
	}

	public static boolean never(BlockState state, BlockGetter level, BlockPos pos)
	{
		return false;
	}

	@Deprecated
	public static boolean hasSpreadableNeighbourPos(LevelReader level, BlockPos pos, BlockState state)
	{
		return getSpreadableNeighbourPos(Direction.Plane.HORIZONTAL.stream().toList(), level, pos, state).isPresent();
	}

	@Deprecated
	public static Optional<BlockPos> findSpreadableNeighbourPos(LevelReader level, RandomSource random, BlockPos pos, BlockState state)
	{
		return getSpreadableNeighbourPos(Direction.Plane.HORIZONTAL.shuffledCopy(random), level, pos, state);
	}

	@Deprecated
	private static Optional<BlockPos> getSpreadableNeighbourPos(List<Direction> list, LevelReader level, BlockPos pos, BlockState state)
	{
		for (Direction direction : list)
		{
			BlockPos pos1 = pos.relative(direction);

			if (level.isEmptyBlock(pos1) && state.canSurvive(level, pos1))
			{
				return Optional.of(pos1);
			}
		}

		return Optional.empty();
	}
}