package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public class ModRockConfiguration implements FeatureConfiguration
{
	public static final Codec<ModRockConfiguration> CODEC = RecordCodecBuilder.create(p -> p.group(
			BlockStateProvider.CODEC.fieldOf("state_provider").forGetter(p1 -> p1.stateProvider),
			BlockPredicate.CODEC.fieldOf("target").forGetter(p1 -> p1.target)
			).apply(p, ModRockConfiguration::new));

	private final BlockStateProvider stateProvider;
	private final BlockPredicate target;

	public ModRockConfiguration(BlockStateProvider stateProvider, BlockPredicate target)
	{
		this.stateProvider = stateProvider;
		this.target = target;
	}

	public BlockStateProvider stateProvider()
	{
		return this.stateProvider;
	}

	public BlockPredicate target()
	{
		return this.target;
	}
}