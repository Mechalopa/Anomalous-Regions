package com.github.mechalopa.strangebiomez.world.level.levelgen.feature.megabloom;

import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.IMegabloomConfiguration;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelWriter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;

public interface IMegabloomFeature
{
	public default void placeTrunk(LevelAccessor level, RandomSource random, BlockPos pos, IMegabloomConfiguration config, int stemHeight, BlockPos.MutableBlockPos mutablePos)
	{
		for (int i = 0; i < stemHeight; i++)
		{
			mutablePos.set(pos).move(Direction.UP, i);

			if (!level.getBlockState(mutablePos).isSolidRender(level, mutablePos))
			{
				this.setStemBlock(level, mutablePos, config.stemProvider().getState(random, pos));
			}
		}
	}

	public void setStemBlock(LevelWriter level, BlockPos pos, BlockState state);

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

			if (!Feature.isDirt(blockstate))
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