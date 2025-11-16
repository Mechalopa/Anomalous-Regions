package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations;

import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public interface IMegabloomConfiguration extends FeatureConfiguration
{
	public BlockPredicate allowedPlacement();

	public float beehiveProbability();

	public BlockStateProvider petalProvider(boolean flag);

	public int stemBaseHeight();

	public int stemHeightRand();

	public BlockStateProvider stemProvider();
}