package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature;

import javax.annotation.Nullable;

import com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations.SkullPoleConfiguration;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;

public class SkullPoleFeature extends Feature<SkullPoleConfiguration>
{
	public SkullPoleFeature(Codec<SkullPoleConfiguration> codec)
	{
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<SkullPoleConfiguration> context)
	{
		SkullPoleConfiguration config = context.config();
		BlockPos blockpos = context.origin();
		WorldGenLevel worldgenlevel = context.level();
		RandomSource random = context.random();

		if (worldgenlevel.isEmptyBlock(blockpos))
		{
			generatePole(worldgenlevel, blockpos, random, config);
			return true;
		}
		else
		{
			return false;
		}
	}

	private static void generatePole(LevelAccessor level, BlockPos pos, RandomSource random, SkullPoleConfiguration config)
	{
		if (allNeighborsEmptyOrReplaceableOrLeaves(level, pos, null))
		{
			placeFance(level, pos, config);
		}

		generatePoleRecursive(level, pos, random, pos, config, config.maxHorizontalDistance(), config.iterationCount().sample(random), 0);
	}

	private static void generatePoleRecursive(LevelAccessor level, BlockPos branchPos, RandomSource random, BlockPos originalBranchPos, SkullPoleConfiguration config, int maxHorizontalDistance, int iterationCount, int iterations)
	{
		int i = random.nextInt(2) + 1;

		if (iterations == 0)
		{
			i += random.nextInt(2);
		}

		for (int j = 0; j < i; j++)
		{
			BlockPos blockpos = branchPos.above(j + 1);

			if (!allNeighborsEmptyOrReplaceableOrLeaves(level, blockpos, null))
			{
				placeSkullOrTorch(level, random, blockpos, config);
				return;
			}

			placeFance(level, blockpos, config);
			placeFance(level, blockpos.below(), config);
		}

		boolean flag = false;

		if (iterations < iterationCount - 1)
		{
			int l = random.nextInt(3) + 1;

			for (int k = 0; k < l; k++)
			{
				Direction direction = Direction.Plane.HORIZONTAL.getRandomDirection(random);
				BlockPos blockpos1 = branchPos.above(i).relative(direction);

				if (Math.abs(blockpos1.getX() - originalBranchPos.getX()) < maxHorizontalDistance && Math.abs(blockpos1.getZ() - originalBranchPos.getZ()) < maxHorizontalDistance && level.isEmptyBlock(blockpos1) && level.isEmptyBlock(blockpos1.below()) && allNeighborsEmptyOrReplaceableOrLeaves(level, blockpos1, direction.getOpposite()))
				{
					flag = true;
					placeFance(level, blockpos1, config);
					placeFance(level, blockpos1.relative(direction.getOpposite()), config);
					generatePoleRecursive(level, blockpos1, random, originalBranchPos, config, maxHorizontalDistance, iterationCount, iterations + 1);
				}
			}

			if (flag && random.nextInt(4) == 0)
			{
				placeSkullOrTorch(level, random, branchPos.above(i + 1), config);
			}
		}

		if (!flag)
		{
			BlockPos blockpos2 = branchPos.above(i);

			if (random.nextInt(3) != 0 && allNeighborsEmptyOrReplaceableOrLeaves(level, blockpos2, null))
			{
				placeFance(level, blockpos2, config);
				placeSkullOrTorch(level, random, blockpos2.above(), config);
			}
			else
			{
				placeSkullOrTorch(level, random, blockpos2, config);
			}
		}
	}

	private static boolean allNeighborsEmptyOrReplaceableOrLeaves(LevelReader level, BlockPos pos, @Nullable Direction excludingSide)
	{
		for (Direction direction : Direction.Plane.HORIZONTAL)
		{
			if (direction != excludingSide && !isEmptyOrReplaceableOrLeaves(level, pos.relative(direction)))
			{
				return false;
			}
		}

		return true;
	}

	@SuppressWarnings("deprecation")
	private static boolean isEmptyOrReplaceableOrLeaves(LevelReader level, BlockPos pos)
	{
		if (level.isEmptyBlock(pos))
		{
			return true;
		}
		else
		{
			BlockState blockstate = level.getBlockState(pos);
			return blockstate.is(BlockTags.LEAVES) || blockstate.canBeReplaced() && !blockstate.isSolid() && blockstate.getFluidState().isEmpty();
		}
	}

	private static void placeFance(LevelAccessor level, BlockPos pos, SkullPoleConfiguration config)
	{
		BlockState fenceblockstate = config.fence();
		Block fenceblock = fenceblockstate.getBlock();

		if (fenceblock != null && fenceblock instanceof FenceBlock)
		{
			FluidState fluidstate = level.getFluidState(pos);
			BlockPos blockpos1 = pos.north();
			BlockPos blockpos2 = pos.east();
			BlockPos blockpos3 = pos.south();
			BlockPos blockpos4 = pos.west();
			BlockState blockstate = level.getBlockState(blockpos1);
			BlockState blockstate1 = level.getBlockState(blockpos2);
			BlockState blockstate2 = level.getBlockState(blockpos3);
			BlockState blockstate3 = level.getBlockState(blockpos4);
			fenceblockstate = fenceblockstate
					.setValue(BlockStateProperties.NORTH, Boolean.valueOf(((FenceBlock)fenceblock).connectsTo(blockstate, blockstate.isFaceSturdy(level, blockpos1, Direction.SOUTH), Direction.SOUTH)))
					.setValue(BlockStateProperties.EAST, Boolean.valueOf(((FenceBlock)fenceblock).connectsTo(blockstate1, blockstate1.isFaceSturdy(level, blockpos2, Direction.WEST), Direction.WEST)))
					.setValue(BlockStateProperties.SOUTH, Boolean.valueOf(((FenceBlock)fenceblock).connectsTo(blockstate2, blockstate2.isFaceSturdy(level, blockpos3, Direction.NORTH), Direction.NORTH)))
					.setValue(BlockStateProperties.WEST, Boolean.valueOf(((FenceBlock)fenceblock).connectsTo(blockstate3, blockstate3.isFaceSturdy(level, blockpos4, Direction.EAST), Direction.EAST)));

			if (fenceblockstate.hasProperty(BlockStateProperties.WATERLOGGED))
			{
				fenceblockstate = fenceblockstate.setValue(BlockStateProperties.WATERLOGGED, Boolean.valueOf(fluidstate.getType() == Fluids.WATER));
			}
		}

		level.setBlock(pos, fenceblockstate, 2);
	}

	private static void placeSkullOrTorch(LevelAccessor level, RandomSource random, BlockPos pos, SkullPoleConfiguration config)
	{
		if (random.nextFloat() < config.chanceOfSkull())
		{
			if (!isEmptyOrReplaceableOrLeaves(level, pos.below()))
			{
				placeSkull(level, random, pos, config);
			}
		}
		else
		{
			placeTorch(level, pos, config);
		}
	}

	private static void placeTorch(LevelAccessor level, BlockPos pos, SkullPoleConfiguration config)
	{
		BlockState blockstate = config.torch();

		if (blockstate.canSurvive(level, pos))
		{
			level.setBlock(pos, blockstate, 2);
		}
	}

	private static void placeSkull(LevelAccessor level, RandomSource random, BlockPos pos, SkullPoleConfiguration config)
	{
		BlockState blockstate = config.skull();

		if (blockstate.hasProperty(BlockStateProperties.ROTATION_16))
		{
			blockstate = blockstate.setValue(BlockStateProperties.ROTATION_16, Integer.valueOf(random.nextInt(16)));
		}

		level.setBlock(pos, blockstate, 2);
	}
}