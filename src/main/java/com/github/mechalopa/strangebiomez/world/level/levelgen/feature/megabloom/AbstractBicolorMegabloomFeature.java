package com.github.mechalopa.strangebiomez.world.level.levelgen.feature.megabloom;

import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.BicolorMegabloomConfiguration;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelWriter;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public abstract class AbstractBicolorMegabloomFeature extends Feature<BicolorMegabloomConfiguration> implements IMegabloomFeature
{
	public AbstractBicolorMegabloomFeature(Codec<BicolorMegabloomConfiguration> codec)
	{
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<BicolorMegabloomConfiguration> context)
	{
		BicolorMegabloomConfiguration config = context.config();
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

	@Override
	public void setStemBlock(LevelWriter level, BlockPos pos, BlockState state)
	{
		this.setBlock(level, pos, state);
	}

	protected abstract void makePetals(LevelAccessor level, RandomSource random, BlockPos pos, int stemHeight, BlockPos.MutableBlockPos mutablePos, BicolorMegabloomConfiguration config);
}