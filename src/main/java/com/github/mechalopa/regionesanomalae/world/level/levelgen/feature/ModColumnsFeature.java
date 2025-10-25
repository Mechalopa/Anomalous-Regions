package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature;

import javax.annotation.Nullable;

import com.github.mechalopa.regionesanomalae.util.ModUtils;
import com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations.ModColumnsConfiguration;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public class ModColumnsFeature extends Feature<ModColumnsConfiguration>
{
	public ModColumnsFeature(Codec<ModColumnsConfiguration> codec)
	{
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<ModColumnsConfiguration> context)
	{
		ModColumnsConfiguration config = context.config();
		BlockPos blockpos = context.origin();
		WorldGenLevel worldgenlevel = context.level();
		RandomSource random = context.random();

		if (!canPlaceAt(worldgenlevel, blockpos.mutable(), config))
		{
			return false;
		}
		else
		{
			int j = config.height().sample(random);
			boolean flag = random.nextFloat() < config.clusteringChance();
			int k = Math.min(j, flag ? 5 : 8);
			int l = flag ? 50 : 15;
			boolean flag1 = false;

			for (BlockPos blockpos1 : BlockPos.randomBetweenClosed(random, l, blockpos.getX() - k, blockpos.getY(), blockpos.getZ() - k, blockpos.getX() + k, blockpos.getY(), blockpos.getZ() + k))
			{
				int i1 = j - blockpos1.distManhattan(blockpos);

				if (i1 >= 0)
				{
					flag1 |= this.placeColumn(worldgenlevel, blockpos1, i1, config.reach().sample(random), config);
				}
			}

			return flag1;
		}
	}

	private boolean placeColumn(LevelAccessor level, BlockPos pos, int distance, int reach, ModColumnsConfiguration config)
	{
		boolean flag = false;

		for (BlockPos blockpos : BlockPos.betweenClosed(pos.getX() - reach, pos.getY(), pos.getZ() - reach, pos.getX() + reach, pos.getY(), pos.getZ() + reach))
		{
			int i = blockpos.distManhattan(pos);
			BlockPos blockpos1 = ModUtils.isEmptyOrWaterOrLava(level, blockpos) ? findSurface(level, blockpos.mutable(), i, config) : findAir(level, blockpos.mutable(), i, config);

			if (blockpos1 != null)
			{
				int j = distance - i / 2;

				for (BlockPos.MutableBlockPos mutableblockpos = blockpos1.mutable(); j >= 0; j--)
				{
					if (ModUtils.isEmptyOrWaterOrLava(level, mutableblockpos))
					{
						this.setBlock(level, mutableblockpos, config.state());
						mutableblockpos.move(Direction.UP);
						flag = true;
					}
					else
					{
						if (!level.getBlockState(mutableblockpos).is(config.state().getBlock()))
						{
							break;
						}

						mutableblockpos.move(Direction.UP);
					}
				}
			}
		}

		return flag;
	}

	@Nullable
	private static BlockPos findSurface(LevelAccessor level, BlockPos.MutableBlockPos pos, int distance, ModColumnsConfiguration config)
	{
		while (pos.getY() > level.getMinBuildHeight() + 1 && distance > 0)
		{
			distance--;

			if (canPlaceAt(level, pos, config))
			{
				return pos;
			}

			pos.move(Direction.DOWN);
		}

		return null;
	}

	private static boolean canPlaceAt(LevelAccessor level, BlockPos.MutableBlockPos pos, ModColumnsConfiguration config)
	{
		if (!ModUtils.isEmptyOrWaterOrLava(level, pos))
		{
			return false;
		}
		else
		{
			BlockState blockstate = level.getBlockState(pos.move(Direction.DOWN));
			pos.move(Direction.UP);
			return !blockstate.isAir() && !blockstate.is(config.cannotPlaceOn());
		}
	}

	@Nullable
	private static BlockPos findAir(LevelAccessor level, BlockPos.MutableBlockPos pos, int distance, ModColumnsConfiguration config)
	{
		while (pos.getY() < level.getMaxBuildHeight() && distance > 0)
		{
			distance--;
			BlockState blockstate = level.getBlockState(pos);

			if (blockstate.is(config.cannotPlaceOn()))
			{
				return null;
			}

			if (blockstate.isAir())
			{
				return pos;
			}

			pos.move(Direction.UP);
		}

		return null;
	}
}