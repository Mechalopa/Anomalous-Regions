package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature;

import com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations.WeightedFeatureConfiguration;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.WeightedRandom;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public class WeightedSelectorFeature extends Feature<WeightedFeatureConfiguration>
{
	public WeightedSelectorFeature(Codec<WeightedFeatureConfiguration> codec)
	{
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<WeightedFeatureConfiguration> context)
	{
		WeightedFeatureConfiguration config = context.config();
		BlockPos blockpos = context.origin();
		ChunkGenerator chunkgenerator = context.chunkGenerator();
		WorldGenLevel worldgenlevel = context.level();
		RandomSource random = context.random();
		return WeightedRandom.getRandomItem(random, config.entries()).get().feature().value().place(worldgenlevel, chunkgenerator, random, blockpos);
	}
}