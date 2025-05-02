package com.github.mechalopa.strangebiomez.world.level.levelgen.feature.megabloom;

import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.MegabloomConfiguration;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public abstract class AbstractMegabloomFeature extends Feature<MegabloomConfiguration>
{
	public AbstractMegabloomFeature(Codec<MegabloomConfiguration> codec)
	{
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<MegabloomConfiguration> context)
	{
		MegabloomConfiguration config = context.config();
		BlockPos blockpos = context.origin();
		WorldGenLevel worldgenlevel = context.level();
		RandomSource random = context.random();
		int stemHeight = this.getStemHeight(random, config);
		BlockPos.MutableBlockPos mutableblockpos = new BlockPos.MutableBlockPos();

		if (!this.isValidPosition(worldgenlevel, blockpos, stemHeight, mutableblockpos, config))
		{
			return false;
		}
		else
		{
			this.makePetals(worldgenlevel, random, blockpos, stemHeight, mutableblockpos, config);
			this.placeTrunk(worldgenlevel, random, blockpos, config, stemHeight, mutableblockpos);
			return true;
		}
	}

	protected void placeTrunk(LevelAccessor level, RandomSource random, BlockPos pos, MegabloomConfiguration config, int stemHeight, BlockPos.MutableBlockPos mutablePos)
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

	protected int getStemHeight(RandomSource random, MegabloomConfiguration config)
	{
		return random.nextInt(config.stemHeightRand()) + config.stemBaseHeight();
	}

	protected boolean isValidPosition(LevelAccessor level, BlockPos pos, int stemHeight, BlockPos.MutableBlockPos mutablePos, MegabloomConfiguration config)
	{
		int i = pos.getY();
		final int maxTotalHeight = stemHeight + this.getPetalHeight();

		if (i >= level.getMinBuildHeight() + 1 && i + maxTotalHeight < level.getMaxBuildHeight())
		{
			BlockState blockstate = level.getBlockState(pos.below());

			if (!isDirt(blockstate))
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

	protected int getTreeRadiusForHeight(int baseStemHeight, int petalRadius, int y)
	{
		return y < baseStemHeight ? 0 : petalRadius;
	}

	protected abstract int getPetalHeight();

	protected abstract int getPetalRadius();

	protected abstract void makePetals(LevelAccessor level, RandomSource random, BlockPos pos, int stemHeight, BlockPos.MutableBlockPos mutablePos, MegabloomConfiguration config);
}