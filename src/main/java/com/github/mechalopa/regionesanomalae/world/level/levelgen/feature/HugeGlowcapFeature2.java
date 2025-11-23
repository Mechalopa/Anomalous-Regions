package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature;

import com.github.mechalopa.regionesanomalae.util.ModTags;
import com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations.ModHugeMushroomConfiguration;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;

public class HugeGlowcapFeature2 extends AbstractModHugeMushroomFeature
{
	public HugeGlowcapFeature2(Codec<ModHugeMushroomConfiguration> codec)
	{
		super(codec);
	}

	@Override
	protected void makeCap(LevelAccessor level, RandomSource random, BlockPos pos, int stemHeight, MutableBlockPos mutablePos, ModHugeMushroomConfiguration config)
	{
		for (int i = stemHeight - 1; i <= stemHeight + 1; i++)
		{
			int j = i < stemHeight + 1 ? config.foliageRadius() : config.foliageRadius() - 1;

			for (int k = -j; k <= j; k++)
			{
				for (int l = -j; l <= j; l++)
				{
					boolean flag = k == -j;
					boolean flag1 = k == j;
					boolean flag2 = l == -j;
					boolean flag3 = l == j;
					boolean flag4 = flag || flag1;
					boolean flag5 = flag2 || flag3;

					if (i >= stemHeight + 1 || (i == stemHeight && (!flag4 || !flag5)) || flag4 != flag5)
					{
						mutablePos.setWithOffset(pos, k, i * -config.surface().getY(), l);

						if (!level.getBlockState(mutablePos).isSolidRender(level, mutablePos))
						{
							BlockState blockstate = config.capProvider().getState(random, pos);
							this.setBlock(level, mutablePos, blockstate);
						}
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
		return y < baseStemHeight - 1 ? 0 : foliageRadius;
	}

	@Override
	public int getFoliageHeight()
	{
		return 2;
	}
}