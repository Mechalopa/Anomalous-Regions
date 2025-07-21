package com.github.mechalopa.strangebiomez.world.level.levelgen.feature;

import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

@Deprecated(forRemoval = true)
public class FloatingIslandFeature extends Feature<NoneFeatureConfiguration>
{
	public FloatingIslandFeature(Codec<NoneFeatureConfiguration> codec)
	{
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context)
	{
		WorldGenLevel worldgenlevel = context.level();
		RandomSource random = context.random();
		BlockPos blockpos = context.origin();
		float f = random.nextInt(3) + 4.0F;
		int y = random.nextInt(24) + 9;

		for (int i = 0; f > 0.5F; i--)
		{
			for (int j = Mth.floor(-f); j <= Mth.ceil(f); j++)
			{
				for (int k = Mth.floor(-f); k <= Mth.ceil(f); k++)
				{
					if (j * j + k * k <= (f + 1.0F) * (f + 1.0F))
					{
						BlockPos blockpos1 = blockpos.offset(j, i, k);
						BlockPos blockpos2 = blockpos1.above(y);
						BlockState blockstate = worldgenlevel.getBlockState(blockpos1);

						if (!worldgenlevel.isOutsideBuildHeight(blockpos2) && !blockstate.isAir())
						{
							this.setBlock(worldgenlevel, blockpos2, blockstate);

							if (!blockstate.getFluidState().isEmpty())
							{
								worldgenlevel.getChunk(blockpos2).markPosForPostprocessing(blockpos2);
							}
							else
							{
								this.setBlock(worldgenlevel, blockpos1, Blocks.AIR.defaultBlockState());
							}
						}
					}
				}
			}

			f -= random.nextInt(2) + 0.5F;
		}

		return true;
	}
}