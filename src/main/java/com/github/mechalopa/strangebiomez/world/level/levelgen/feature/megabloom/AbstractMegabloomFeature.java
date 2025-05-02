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
	protected void placeTrunk(LevelAccessor level, RandomSource random, BlockPos pos, MegabloomConfiguration config, int maxHeight, BlockPos.MutableBlockPos mutablePos)
	{
		for (int i = 0; i < maxHeight; i++)
		{
			mutablePos.set(pos).move(Direction.UP, i);

			if (!level.getBlockState(mutablePos).isSolidRender(level, mutablePos))
			{
				this.setBlock(level, mutablePos, config.stemProvider().getState(random, pos));
			}
		}
	}

	protected int getTreeHeight(RandomSource random)
	{
		int i = random.nextInt(3) + 4;
		return i;
	}

	protected boolean isValidPosition(LevelAccessor level, BlockPos pos, int maxHeight, BlockPos.MutableBlockPos mutablePos, MegabloomConfiguration config)
	{
		int i = pos.getY();

		if (i >= level.getMinBuildHeight() + 1 && i + maxHeight + 1 < level.getMaxBuildHeight())
		{
			BlockState blockstate = level.getBlockState(pos.below());

			if (!isDirt(blockstate))
			{
				return false;
			}
			else
			{
				for (int j = 0; j <= maxHeight; j++)
				{
					int k = this.getTreeRadiusForHeight(-1, -1, config.foliageRadius(), j);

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
		int i = this.getTreeHeight(random);
		BlockPos.MutableBlockPos mutableblockpos = new BlockPos.MutableBlockPos();

		if (!this.isValidPosition(worldgenlevel, blockpos, i, mutableblockpos, config))
		{
			return false;
		}
		else
		{
			this.makePetals(worldgenlevel, random, blockpos, i, mutableblockpos, config);
			this.placeTrunk(worldgenlevel, random, blockpos, config, i, mutableblockpos);
			return true;
		}
	}

	protected abstract int getTreeRadiusForHeight(int p_65094_, int height, int foliageRadius, int y);

	protected abstract void makePetals(LevelAccessor level, RandomSource random, BlockPos pos, int treeHeight, BlockPos.MutableBlockPos mutablePos, MegabloomConfiguration config);
}