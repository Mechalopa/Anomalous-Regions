package com.github.mechalopa.strangebiomez.world.level.levelgen.feature;

import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.ModSpikeConfiguration;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public class ModSpikeFeature extends Feature<ModSpikeConfiguration>
{
	public ModSpikeFeature(Codec<ModSpikeConfiguration> codec)
	{
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<ModSpikeConfiguration> context)
	{
		ModSpikeConfiguration config = context.config();
		BlockPos blockpos = context.origin();
		RandomSource randomsource = context.random();
		WorldGenLevel worldgenlevel = context.level();

		while (worldgenlevel.isEmptyBlock(blockpos) && blockpos.getY() > worldgenlevel.getMinBuildHeight() + 2)
		{
			blockpos = blockpos.below();
		}

		if (!config.allowedPlacement().test(worldgenlevel, blockpos))
		{
			return false;
		}
		else
		{
			blockpos = blockpos.above(randomsource.nextInt(4));
			int i = randomsource.nextInt(4) + 7;
			int j = i / 4 + randomsource.nextInt(2);

			if (j > 1 && randomsource.nextFloat() < config.chanceOfTallerSpike())
			{
				blockpos = blockpos.above(10 + randomsource.nextInt(30));
			}

			for (int k = 0; k < i; k++)
			{
				float f = (1.0F - (float)k / (float)i) * j;
				int l = Mth.ceil(f);

				for (int i1 = -l; i1 <= l; i1++)
				{
					float f1 = Mth.abs(i1) - 0.25F;

					for (int j1 = -l; j1 <= l; j1++)
					{
						float f2 = Mth.abs(j1) - 0.25F;

						if ((i1 == 0 && j1 == 0 || !(f1 * f1 + f2 * f2 > f * f)) && (i1 != -l && i1 != l && j1 != -l && j1 != l || !(randomsource.nextFloat() > 0.75F)))
						{
							if (canReplace(worldgenlevel, blockpos.offset(i1, k, j1), config))
							{
								worldgenlevel.setBlock(blockpos.offset(i1, k, j1), config.state(), 2);
							}

							if (k != 0 && l > 1)
							{
								if (canReplace(worldgenlevel, blockpos.offset(i1, -k, j1), config))
								{
									worldgenlevel.setBlock(blockpos.offset(i1, -k, j1), config.state(), 2);
								}
							}
						}
					}
				}
			}

			int k1 = j - 1;

			if (k1 < 0)
			{
				k1 = 0;
			}
			else if (k1 > 1)
			{
				k1 = 1;
			}

			for (int l1 = -k1; l1 <= k1; l1++)
			{
				for (int i2 = -k1; i2 <= k1; i2++)
				{
					BlockPos blockpos1 = blockpos.offset(l1, -1, i2);
					int j2 = 50;

					if (Math.abs(l1) == 1 && Math.abs(i2) == 1)
					{
						j2 = randomsource.nextInt(5);
					}

					while (blockpos1.getY() > 50)
					{
						if (!canReplace(worldgenlevel, blockpos1, config))
						{
							break;
						}

						worldgenlevel.setBlock(blockpos1, config.state(), 2);
						blockpos1 = blockpos1.below();

						if (--j2 <= 0)
						{
							blockpos1 = blockpos1.below(randomsource.nextInt(5) + 1);
							j2 = randomsource.nextInt(5);
						}
					}
				}
			}

			return true;
		}
	}

	private static boolean canReplace(WorldGenLevel worldgenlevel, BlockPos pos, ModSpikeConfiguration config)
	{
		return config.target().test(worldgenlevel, pos);
	}
}