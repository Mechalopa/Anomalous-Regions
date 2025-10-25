package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature;

import com.github.mechalopa.regionesanomalae.util.ModUtils;
import com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations.ModSpikeConfiguration;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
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
		WorldGenLevel worldgenlevel = context.level();
		RandomSource random = context.random();

		while (config.allowedUnderwater() ? ModUtils.isEmptyOrWater(worldgenlevel, blockpos) : worldgenlevel.isEmptyBlock(blockpos) && blockpos.getY() > worldgenlevel.getMinBuildHeight() + 2)
		{
			blockpos = blockpos.below();
		}

		if (!config.allowedPlacement().test(worldgenlevel, blockpos) || (config.checkSeaLevel() && blockpos.getY() >= ModUtils.getSeaLevel(worldgenlevel) - 2))
		{
			return false;
		}
		else
		{
			blockpos = blockpos.above(random.nextInt(4));
			int i = config.height().sample(random);
			int j = Math.min(i / config.widthElementA().sample(random) + config.widthElementB().sample(random), config.maxWidth());

			if (j > 1 && random.nextFloat() < config.chanceOfTallerSpike())
			{
				blockpos = blockpos.above(config.tallerSpikeAdditionalHeight().sample(random));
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

						if ((i1 == 0 && j1 == 0 || !(f1 * f1 + f2 * f2 > f * f)) && (i1 != -l && i1 != l && j1 != -l && j1 != l || !(random.nextFloat() > 0.75F)))
						{
							if (canReplace(worldgenlevel, blockpos.offset(i1, k, j1), config))
							{
								setBlock(worldgenlevel, random, blockpos.offset(i1, k, j1), config);
							}

							if (k != 0 && l > 1)
							{
								if (canReplace(worldgenlevel, blockpos.offset(i1, -k, j1), config))
								{
									setBlock(worldgenlevel, random, blockpos.offset(i1, -k, j1), config);
								}
							}
						}
					}
				}
			}

			int k1 = j + config.widthElementC();

			if (k1 < 0)
			{
				k1 = 0;
			}
			else if (k1 > config.widthElementD())
			{
				k1 = config.widthElementD();
			}

			final int j2 = config.checkSeaLevel() ? Math.max(ModUtils.getSeaLevel(worldgenlevel) - 31, 2) : 50;
			final int k2 = Math.max(1, k1);
			final boolean flag = k2 < 2;

			for (int l1 = -k1; l1 <= k1; l1++)
			{
				for (int i2 = -k1; i2 <= k1; i2++)
				{
					BlockPos blockpos1 = blockpos.offset(l1, -1, i2);
					int j3 = j2;

					if (flag)
					{
						if (Math.abs(l1) == k2 && Math.abs(i2) == k2)
						{
							j3 = random.nextInt(5);
						}
					}
					else if ((Math.abs(l1) == k2 && Math.abs(i2) >= k2 - 1) || (Math.abs(l1) >= k2 - 1 && Math.abs(i2) == k2))
					{
						j3 = random.nextInt(5);
					}

					while (blockpos1.getY() > j2)
					{
						if (!canReplace(worldgenlevel, blockpos1, config))
						{
							break;
						}

						if (flag || !(Math.abs(l1) == k2 && Math.abs(i2) == k2))
						{
							setBlock(worldgenlevel, random, blockpos1, config);
						}

						blockpos1 = blockpos1.below();

						if (--j3 <= 0)
						{
							blockpos1 = blockpos1.below(random.nextInt(5) + 1);
							j3 = random.nextInt(5);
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

	private static void setBlock(LevelAccessor level, RandomSource random, BlockPos pos, ModSpikeConfiguration config)
	{
		level.setBlock(pos, config.stateProvider().getState(random, pos), 2);
	}
}