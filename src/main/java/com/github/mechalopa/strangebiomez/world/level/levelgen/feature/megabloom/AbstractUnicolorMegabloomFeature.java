package com.github.mechalopa.strangebiomez.world.level.levelgen.feature.megabloom;

import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.UnicolorMegabloomConfiguration;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelWriter;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public abstract class AbstractUnicolorMegabloomFeature extends Feature<UnicolorMegabloomConfiguration> implements IMegabloomFeature
{
	public AbstractUnicolorMegabloomFeature(Codec<UnicolorMegabloomConfiguration> codec)
	{
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<UnicolorMegabloomConfiguration> context)
	{
		UnicolorMegabloomConfiguration config = context.config();
		BlockPos blockpos = context.origin();
		WorldGenLevel worldgenlevel = context.level();
		RandomSource random = context.random();
		int stemHeight = this.getStemHeight(random, config);
		BlockPos.MutableBlockPos mutableblockpos = new BlockPos.MutableBlockPos();

		if (!this.isValidPosition(worldgenlevel, blockpos, stemHeight, mutableblockpos, config))
		{
			return false;
		}
		else
		{
			this.makePetals(worldgenlevel, random, blockpos, stemHeight, mutableblockpos, config);
			this.placeTrunk(worldgenlevel, random, blockpos, config, stemHeight, mutableblockpos);
			return true;
		}
	}

	public void makePetals(LevelAccessor level, RandomSource random, BlockPos pos, int stemHeight, MutableBlockPos mutablePos, UnicolorMegabloomConfiguration config)
	{
		int i = this.getPetalRadius();

		for (int j = stemHeight; j < stemHeight + this.getPetalHeight(); j++)
		{
			for (int k = -i; k <= i; k++)
			{
				for (int l = -i; l <= i; l++)
				{
					if (this.isPetalPlaceable(i, stemHeight, k, j, l))
					{
						mutablePos.setWithOffset(pos, k, j, l);

						if (!level.getBlockState(mutablePos).isSolidRender(level, mutablePos))
						{
							BlockState blockstate = config.petalProvider().getState(random, pos);
							this.setBlock(level, mutablePos, blockstate);
						}
					}
				}
			}
		}
	}

	@Override
	public void setStemBlock(LevelWriter level, BlockPos pos, BlockState state)
	{
		this.setBlock(level, pos, state);
	}
}