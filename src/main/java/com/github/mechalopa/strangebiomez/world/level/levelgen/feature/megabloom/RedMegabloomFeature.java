package com.github.mechalopa.strangebiomez.world.level.levelgen.feature.megabloom;

import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.MegabloomConfiguration;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;

public class RedMegabloomFeature extends AbstractMegabloomFeature
{
	public RedMegabloomFeature(Codec<MegabloomConfiguration> codec)
	{
		super(codec);
	}

	@Override
	protected void makePetals(LevelAccessor level, RandomSource random, BlockPos pos, int treeHeight, MutableBlockPos mutablePos, MegabloomConfiguration config)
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
					mutablePos.setWithOffset(pos, j, treeHeight, k);

					if (!level.getBlockState(mutablePos).isSolidRender(level, mutablePos))
					{
						BlockState blockstate = config.petalProvider().getState(random, pos);
						this.setBlock(level, mutablePos, blockstate);
					}
				}
			}
		}
	}

	@Override
	protected int getTreeRadiusForHeight(int p_65094_, int height, int foliageRadius, int y)
	{
		return y <= 3 ? 0 : foliageRadius;
	}
}