package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature;

import com.github.mechalopa.regionesanomalae.util.ModTags;
import com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations.ModHugeMushroomConfiguration;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.HugeMushroomBlock;
import net.minecraft.world.level.block.state.BlockState;

public class HugeGlowcapFeature extends AbstractModHugeMushroomFeature
{
	public HugeGlowcapFeature(Codec<ModHugeMushroomConfiguration> codec)
	{
		super(codec);
	}

	@Override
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

	@Override
	protected boolean validState(BlockState blockstate, boolean planted)
	{
		return super.validState(blockstate, planted) || (planted ? blockstate.is(ModTags.BlockTags.REPLACEABLE_BY_PLANTED_HUGE_GLOWCAPS) : blockstate.is(ModTags.BlockTags.REPLACEABLE_BY_HUGE_GLOWCAPS));
	}

	@Override
	protected int getTreeRadiusForHeight(int baseStemHeight, int foliageRadius, int y)
	{
		return y < baseStemHeight ? 0 : foliageRadius;
	}

	@Override
	public int getFoliageHeight()
	{
		return 1;
	}
}