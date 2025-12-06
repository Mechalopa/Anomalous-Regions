package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.megabloom;

import com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations.UnicolorMegabloomConfiguration;
import com.mojang.serialization.Codec;

public class TulipMegabloomFeature extends AbstractUnicolorMegabloomFeature
{
	public TulipMegabloomFeature(Codec<UnicolorMegabloomConfiguration> codec)
	{
		super(codec);
	}

	@Override
	public boolean isPetalPlaceable(int petalRadius, int stemHeight, int x, int y, int z)
	{
		final boolean flag = y == stemHeight && Math.abs(x) + Math.abs(z) <= 1;
		final boolean flag1 = y == stemHeight + 2 && Math.abs(x) + Math.abs(z) >= 2;
		return flag || y == stemHeight + 1 || flag1;
	}

	@Override
	public int getPetalHeight()
	{
		return 3;
	}

	@Override
	public int getPetalRadius()
	{
		return 1;
	}
}