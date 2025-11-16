package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature;

import com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations.ModHugeMushroomConfiguration;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.HugeMushroomBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public class HugeGlowcapFeature extends Feature<ModHugeMushroomConfiguration>
{
	public HugeGlowcapFeature(Codec<ModHugeMushroomConfiguration> codec)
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

	protected void makeCap(LevelAccessor level, RandomSource random, BlockPos pos, int stemHeight, MutableBlockPos mutablePos, ModHugeMushroomConfiguration config)
	{
		int i = config.foliageRadius();

		for (int j = -i; j <= i; j++)
		{
			for (int k = -i; k <= i; k++)
			{
				boolean flag = j == -i;
				boolean flag1 = j == i;
				boolean flag2 = k == -i;
				boolean flag3 = k == i;
				boolean flag4 = flag || flag1;
				boolean flag5 = flag2 || flag3;

				if (!flag4 || !flag5)
				{
					mutablePos.setWithOffset(pos, j, stemHeight, k);

					if (!level.getBlockState(mutablePos).isSolidRender(level, mutablePos))
					{
						boolean flag6 = flag || flag5 && j == 1 - i;
						boolean flag7 = flag1 || flag5 && j == i - 1;
						boolean flag8 = flag2 || flag4 && k == 1 - i;
						boolean flag9 = flag3 || flag4 && k == i - 1;
						BlockState blockstate = config.capProvider().getState(random, pos);

						if (blockstate.hasProperty(HugeMushroomBlock.WEST) && blockstate.hasProperty(HugeMushroomBlock.EAST) && blockstate.hasProperty(HugeMushroomBlock.NORTH) && blockstate.hasProperty(HugeMushroomBlock.SOUTH))
						{
							blockstate = blockstate.setValue(HugeMushroomBlock.WEST, Boolean.valueOf(flag6)).setValue(HugeMushroomBlock.EAST, Boolean.valueOf(flag7)).setValue(HugeMushroomBlock.NORTH, Boolean.valueOf(flag8)).setValue(HugeMushroomBlock.SOUTH, Boolean.valueOf(flag9));
						}

						this.setBlock(level, mutablePos, blockstate);
					}
				}
			}
		}
	}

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
		return random.nextInt(config.stemHeightRand()) + config.stemBaseHeight();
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
							BlockState blockstate = level.getBlockState(mutablePos.setWithOffset(pos, l, j, i1));

							if (!blockstate.isAir() && !blockstate.is(BlockTags.LEAVES))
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

	protected int getTreeRadiusForHeight(int baseStemHeight, int foliageRadius, int y)
	{
		return y < baseStemHeight ? 0 : foliageRadius;
	}

	public int getFoliageHeight()
	{
		return 1;
	}
}