package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature;

import com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations.ModRockConfiguration;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public class ModRockFeature extends Feature<ModRockConfiguration>
{
	public ModRockFeature(Codec<ModRockConfiguration> codec)
	{
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<ModRockConfiguration> context)
	{
		ModRockConfiguration config;
		BlockPos blockpos = context.origin();
		WorldGenLevel worldgenlevel = context.level();
		RandomSource random = context.random();

		for (config = context.config(); blockpos.getY() > worldgenlevel.getMinBuildHeight() + 3; blockpos = blockpos.below())
		{
			if (config.target().test(worldgenlevel, blockpos.below()))
			{
				break;
			}
		}

		if (blockpos.getY() <= worldgenlevel.getMinBuildHeight() + 3)
		{
			return false;
		}
		else
		{
			for (int l = 0; l < 3; l++)
			{
				int i = random.nextInt(2);
				int j = random.nextInt(2);
				int k = random.nextInt(2);
				float f = (i + j + k) * 0.333F + 0.5F;

				for (BlockPos blockpos1 : BlockPos.betweenClosed(blockpos.offset(-i, -j, -k), blockpos.offset(i, j, k)))
				{
					if (blockpos1.distSqr(blockpos) <= f * f)
					{
						worldgenlevel.setBlock(blockpos1, config.stateProvider().getState(random, blockpos1), 3);
					}
				}

				blockpos = blockpos.offset(-1 + random.nextInt(2), -random.nextInt(2), -1 + random.nextInt(2));
			}

			return true;
		}
	}
}