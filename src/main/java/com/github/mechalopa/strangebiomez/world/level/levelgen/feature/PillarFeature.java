package com.github.mechalopa.strangebiomez.world.level.levelgen.feature;

import com.github.mechalopa.strangebiomez.util.ModUtils;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;

public class PillarFeature extends Feature<SimpleBlockConfiguration>
{
	public PillarFeature(Codec<SimpleBlockConfiguration> codec)
	{
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<SimpleBlockConfiguration> context)
	{
		SimpleBlockConfiguration config = context.config();
		BlockPos blockpos = context.origin();
		WorldGenLevel worldgenlevel = context.level();
		RandomSource randomsource = context.random();

		if (ModUtils.isEmptyOrWaterOrLava(worldgenlevel, blockpos) && !ModUtils.isEmptyOrWaterOrLava(worldgenlevel, blockpos.above()))
		{
			BlockPos.MutableBlockPos mutableblockpos = blockpos.mutable();
			BlockPos.MutableBlockPos mutableblockpos1 = blockpos.mutable();
			boolean flag = true;
			boolean flag1 = true;
			boolean flag2 = true;
			boolean flag3 = true;

			while (ModUtils.isEmptyOrWaterOrLava(worldgenlevel, mutableblockpos))
			{
				if (worldgenlevel.isOutsideBuildHeight(mutableblockpos))
				{
					return true;
				}

				worldgenlevel.setBlock(mutableblockpos, getState(randomsource, mutableblockpos, config), 2);
				flag = flag && this.placeHangOff(worldgenlevel, randomsource, mutableblockpos1.setWithOffset(mutableblockpos, Direction.NORTH), config);
				flag1 = flag1 && this.placeHangOff(worldgenlevel, randomsource, mutableblockpos1.setWithOffset(mutableblockpos, Direction.SOUTH), config);
				flag2 = flag2 && this.placeHangOff(worldgenlevel, randomsource, mutableblockpos1.setWithOffset(mutableblockpos, Direction.WEST), config);
				flag3 = flag3 && this.placeHangOff(worldgenlevel, randomsource, mutableblockpos1.setWithOffset(mutableblockpos, Direction.EAST), config);
				mutableblockpos.move(Direction.DOWN);
			}

			mutableblockpos.move(Direction.UP);
			this.placeBaseHangOff(worldgenlevel, randomsource, mutableblockpos1.setWithOffset(mutableblockpos, Direction.NORTH), config);
			this.placeBaseHangOff(worldgenlevel, randomsource, mutableblockpos1.setWithOffset(mutableblockpos, Direction.SOUTH), config);
			this.placeBaseHangOff(worldgenlevel, randomsource, mutableblockpos1.setWithOffset(mutableblockpos, Direction.WEST), config);
			this.placeBaseHangOff(worldgenlevel, randomsource, mutableblockpos1.setWithOffset(mutableblockpos, Direction.EAST), config);
			mutableblockpos.move(Direction.DOWN);
			BlockPos.MutableBlockPos mutableblockpos2 = new BlockPos.MutableBlockPos();

			for (int i = -3; i < 4; i++)
			{
				for (int j = -3; j < 4; j++)
				{
					int k = Mth.abs(i) * Mth.abs(j);

					if (randomsource.nextInt(10) < 10 - k)
					{
						mutableblockpos2.set(mutableblockpos.offset(i, 0, j));
						int l = 3;

						while (ModUtils.isEmptyOrWaterOrLava(worldgenlevel, mutableblockpos1.setWithOffset(mutableblockpos2, Direction.DOWN)))
						{
							mutableblockpos2.move(Direction.DOWN);

							if (--l <= 0)
							{
								break;
							}
						}

						if (!ModUtils.isEmptyOrWaterOrLava(worldgenlevel, mutableblockpos1.setWithOffset(mutableblockpos2, Direction.DOWN)))
						{
							worldgenlevel.setBlock(mutableblockpos2, getState(randomsource, mutableblockpos2, config), 2);
						}
					}
				}
			}

			return true;
		}
		else
		{
			return false;
		}
	}

	private void placeBaseHangOff(LevelAccessor level, RandomSource random, BlockPos pos, SimpleBlockConfiguration config)
	{
		if (random.nextBoolean())
		{
			level.setBlock(pos, getState(random, pos, config), 2);
		}
	}

	private boolean placeHangOff(LevelAccessor level, RandomSource random, BlockPos pos, SimpleBlockConfiguration config)
	{
		if (random.nextInt(10) != 0)
		{
			level.setBlock(pos, getState(random, pos, config), 2);
			return true;
		}
		else
		{
			return false;
		}
	}

	private static BlockState getState(RandomSource random, BlockPos pos, SimpleBlockConfiguration config)
	{
        return config.toPlace().getState(random, pos);
	}
}