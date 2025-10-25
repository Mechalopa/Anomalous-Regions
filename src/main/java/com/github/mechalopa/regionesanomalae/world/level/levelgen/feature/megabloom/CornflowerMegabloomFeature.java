package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.megabloom;

import com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations.UnicolorMegabloomConfiguration;
import com.mojang.serialization.Codec;

public class CornflowerMegabloomFeature extends AbstractUnicolorMegabloomFeature
{
	public CornflowerMegabloomFeature(Codec<UnicolorMegabloomConfiguration> codec)
	{
		super(codec);
	}

	@Override
	public boolean isPetalPlaceable(int petalRadius, int stemHeight, int x, int y, int z)
	{
		final boolean flag = y == stemHeight && ((x >= -2 && x <= 2 && z >= -2 && z <= 2) || Math.abs(x) == 1 || Math.abs(z) == 1);
		final boolean flag1 = y == stemHeight + 1 && x >= -2 && x <= 2 && z >= -2 && z <= 2 && (Math.abs(x) + Math.abs(z) == 2 || Math.abs(x) + Math.abs(z) == 4);
		return flag || flag1;
	}

	@Override
	public int getPetalHeight()
	{
		return 2;
	}

	@Override
	public int getPetalRadius()
	{
		return 3;
	}
}