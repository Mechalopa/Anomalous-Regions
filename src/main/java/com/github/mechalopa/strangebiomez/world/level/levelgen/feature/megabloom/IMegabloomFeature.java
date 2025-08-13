package com.github.mechalopa.strangebiomez.world.level.levelgen.feature.megabloom;

import java.util.List;
import java.util.Optional;

import com.github.mechalopa.strangebiomez.util.ModTags;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.IMegabloomConfiguration;

import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.LevelWriter;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.BeehiveBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BeehiveBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;

public interface IMegabloomFeature
{
	public default boolean place(BlockPos pos, WorldGenLevel level, RandomSource random, IMegabloomConfiguration config)
	{
		final int stemHeight = this.getStemHeight(random, config);
		BlockPos.MutableBlockPos mutableblockpos = new BlockPos.MutableBlockPos();

		if (!this.isValidPosition(level, pos, stemHeight, mutableblockpos, config))
		{
			return false;
		}
		else
		{
			this.makePetals(level, random, pos, config, stemHeight, mutableblockpos);
			this.placeTrunk(level, random, pos, config, stemHeight, mutableblockpos);

			return true;
		}
	}

	public default void makePetals(LevelAccessor level, RandomSource random, BlockPos pos, IMegabloomConfiguration config, int stemHeight, MutableBlockPos mutablePos)
	{
		final int i = this.getPetalRadius();

		for (int j = stemHeight; j < stemHeight + this.getPetalHeight(); j++)
		{
			for (int k = -i; k <= i; k++)
			{
				for (int l = -i; l <= i; l++)
				{
					if (this.isPetalPlaceable(i, stemHeight, k, j, l))
					{
						mutablePos.setWithOffset(pos, k, j, l);

						if (!level.getBlockState(mutablePos).isSolidRender(level, mutablePos))
						{
							BlockState blockstate = config.petalProvider(this.isAnotherPetalColor(i, stemHeight, k, j, l)).getState(random, pos);
							this.setBlock(level, mutablePos, blockstate);
						}
					}
				}
			}
		}
	}

	public default boolean isAnotherPetalColor(int petalRadius, int stemHeight, int x, int y, int z)
	{
		return false;
	}

	public default void placeTrunk(LevelAccessor level, RandomSource random, BlockPos pos, IMegabloomConfiguration config, int stemHeight, BlockPos.MutableBlockPos mutablePos)
	{
		boolean flag = random.nextFloat() < config.beehiveProbability();

		for (int i = 0; i < stemHeight; i++)
		{
			mutablePos.set(pos).move(Direction.UP, i);

			if (!level.getBlockState(mutablePos).isSolidRender(level, mutablePos))
			{
				this.setBlock(level, mutablePos, config.stemProvider().getState(random, pos));
			}

			if (flag && ((i == stemHeight - 2 && random.nextFloat() < 0.5F) || i >= stemHeight - 1))
			{
				for (Direction direction : Direction.Plane.HORIZONTAL.shuffledCopy(random))
				{
					BlockPos pos1 = mutablePos.immutable().relative(direction);

					if (!level.getBlockState(pos1).isSolidRender(level, pos1))
					{
						this.setBlock(level, pos1, Blocks.BEE_NEST.defaultBlockState().setValue(BeehiveBlock.FACING, direction));
						level.getBlockEntity(pos1, BlockEntityType.BEEHIVE).ifPresent(p -> {
							for (int k = 0; k < 2 + random.nextInt(2); k++)
							{
								p.storeBee(BeehiveBlockEntity.Occupant.create(random.nextInt(599)));
							}
						});

						flag = false;
						break;
					}
				}
			}
		}
	}

	public static Optional<BlockPos> findSpreadableNeighbourPos(LevelReader level, RandomSource random, BlockPos pos, BlockState state)
	{
		return getSpreadableNeighbourPos(Direction.Plane.HORIZONTAL.shuffledCopy(random), level, pos, state);
	}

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

	public void setBlock(LevelWriter level, BlockPos pos, BlockState state);

	public default int getStemHeight(RandomSource random, IMegabloomConfiguration config)
	{
		return random.nextInt(config.stemHeightRand()) + config.stemBaseHeight();
	}

	public default boolean isValidPosition(LevelAccessor level, BlockPos pos, int stemHeight, BlockPos.MutableBlockPos mutablePos, IMegabloomConfiguration config)
	{
		int i = pos.getY();
		final int maxTotalHeight = stemHeight + this.getPetalHeight();

		if (i >= level.getMinBuildHeight() + 1 && i + maxTotalHeight < level.getMaxBuildHeight())
		{
			BlockState blockstate = level.getBlockState(pos.below());

			if (!Feature.isDirt(blockstate) && !blockstate.is(ModTags.BlockTags.MEGABLOOM_GROW_BLOCK))
			{
				return false;
			}
			else
			{
				for (int j = 0; j <= maxTotalHeight; j++)
				{
					int k = this.getTreeRadiusForHeight(config.stemBaseHeight(), this.getPetalRadius(), j);

					for (int l = -k; l <= k; l++)
					{
						for (int i1 = -k; i1 <= k; i1++)
						{
							BlockState blockstate1 = level.getBlockState(mutablePos.setWithOffset(pos, l, j, i1));

							if (!blockstate1.isAir() && !blockstate1.is(BlockTags.LEAVES))
							{
								return false;
							}
						}
					}
				}

				return true;
			}
		}
		else
		{
			return false;
		}
	}

	public default int getTreeRadiusForHeight(int baseStemHeight, int petalRadius, int y)
	{
		return y < baseStemHeight ? 0 : petalRadius;
	}

	public boolean isPetalPlaceable(int petalRadius, int stemHeight, int x, int y, int z);

	public int getPetalHeight();

	public int getPetalRadius();
}