package com.github.mechalopa.strangebiomez.world.level.levelgen.feature.megabloom;

import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.MegabloomConfiguration;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class DaisyMegabloomFeature extends AbstractMegabloomFeature
{
	public DaisyMegabloomFeature(Codec<MegabloomConfiguration> codec)
	{
		super(codec);
	}

	@Override
	protected void makePetals(LevelAccessor level, RandomSource random, BlockPos pos, int stemHeight, MutableBlockPos mutablePos, MegabloomConfiguration config)
	{
		int i = this.getPetalRadius();

		for (int j = stemHeight; j < stemHeight + this.getPetalHeight(); j++)
		{
			for (int k = -i; k <= i; k++)
			{
				for (int l = -i; l <= i; l++)
				{
					boolean flag = j == stemHeight && Math.abs(k) + Math.abs(l) <= 4;
					boolean flag1 = j == stemHeight + 1 && k >= -1 && k <= 1 && l >= -1 && l <= 1;

					if (flag || flag1)
					{
						mutablePos.setWithOffset(pos, k, j, l);

						if (!level.getBlockState(mutablePos).isSolidRender(level, mutablePos))
						{
							BlockState blockstate = flag1 ? Blocks.YELLOW_CONCRETE.defaultBlockState() : config.petalProvider().getState(random, pos);
							this.setBlock(level, mutablePos, blockstate);
						}
					}
				}
			}
		}
	}

	@Override
	protected int getPetalHeight()
	{
		return 2;
	}

	@Override
	protected int getPetalRadius()
	{
		return 3;
	}
}