package com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations;

import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public interface IMegabloomConfiguration
{
	public int stemBaseHeight();

	public int stemHeightRand();

	public BlockStateProvider stemProvider();
}