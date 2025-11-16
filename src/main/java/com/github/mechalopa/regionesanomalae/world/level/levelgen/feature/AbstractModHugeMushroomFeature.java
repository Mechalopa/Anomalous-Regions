package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature;

import com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations.ModHugeMushroomConfiguration;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public abstract class AbstractModHugeMushroomFeature extends Feature<ModHugeMushroomConfiguration>
{
	public AbstractModHugeMushroomFeature(Codec<ModHugeMushroomConfiguration> codec)
	{
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<ModHugeMushroomConfiguration> context)
	{
		WorldGenLevel worldgenlevel = context.level();
		BlockPos blockpos = context.origin();
		RandomSource random = context.random();
		ModHugeMushroomConfiguration config = context.config();
		final int stemHeight = this.getStemHeight(random, config);
		BlockPos.MutableBlockPos mutableBlockpos = new BlockPos.MutableBlockPos();

		if (!this.isValidPosition(worldgenlevel, blockpos, stemHeight, mutableBlockpos, config))
		{
			return false;
		}
		else
		{
			this.makeCap(worldgenlevel, random, blockpos, stemHeight, mutableBlockpos, config);
			this.placeTrunk(worldgenlevel, random, blockpos, config, stemHeight, mutableBlockpos);
			return true;
		}
	}

	protected abstract void makeCap(LevelAccessor level, RandomSource random, BlockPos pos, int stemHeight, MutableBlockPos mutablePos, ModHugeMushroomConfiguration config);

	protected void placeTrunk(LevelAccessor level, RandomSource random, BlockPos pos, ModHugeMushroomConfiguration config, int stemHeight, BlockPos.MutableBlockPos mutablePos)
	{
		for (int i = 0; i < stemHeight; i++)
		{
			mutablePos.set(pos).move(Direction.UP, i);

			if (!level.getBlockState(mutablePos).isSolidRender(level, mutablePos))
			{
				this.setBlock(level, mutablePos, config.stemProvider().getState(random, pos));
			}
		}
	}

	protected int getStemHeight(RandomSource random, ModHugeMushroomConfiguration config)
	{
		int i = random.nextInt(config.stemHeightRand()) + config.stemBaseHeight();

		if (random.nextFloat() < config.chanceOfTallerStem())
		{
			i *= 2;
		}

		return i;
	}

	protected boolean isValidPosition(WorldGenLevel level, BlockPos pos, int stemHeight, BlockPos.MutableBlockPos mutablePos, ModHugeMushroomConfiguration config)
	{
		int i = pos.getY();
		final int maxTotalHeight = stemHeight + this.getFoliageHeight();

		if (i >= level.getMinBuildHeight() + 1 && i + maxTotalHeight < level.getMaxBuildHeight())
		{
			if (!config.allowedPlacement().test(level, pos.below()))
			{
				return false;
			}
			else
			{
				for (int j = 0; j <= maxTotalHeight; j++)
				{
					int k = this.getTreeRadiusForHeight(config.stemBaseHeight(), config.foliageRadius(), j);

					for (int l = -k; l <= k; l++)
					{
						for (int i1 = -k; i1 <= k; i1++)
						{
							if (!this.validState(level.getBlockState(mutablePos.setWithOffset(pos, l, j, i1)), config.planted()))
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

	protected boolean validState(BlockState blockstate, boolean planted)
	{
		return blockstate.isAir();
	}

	protected abstract int getTreeRadiusForHeight(int baseStemHeight, int foliageRadius, int y);

	protected abstract int getFoliageHeight();
}