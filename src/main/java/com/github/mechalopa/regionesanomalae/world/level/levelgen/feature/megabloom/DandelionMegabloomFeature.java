package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.megabloom;

import com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations.UnicolorMegabloomConfiguration;
import com.mojang.serialization.Codec;

public class DandelionMegabloomFeature extends AbstractUnicolorMegabloomFeature
{
	public DandelionMegabloomFeature(Codec<UnicolorMegabloomConfiguration> codec)
	{
		super(codec);
	}

	@Override
	public boolean isPetalPlaceable(int petalRadius, int stemHeight, int x, int y, int z)
	{
		final boolean flag = y == stemHeight && Math.abs(x) + Math.abs(z) <= 1;
		final boolean flag1 = y == stemHeight + 1 && Math.abs(x) + Math.abs(z) <= 2;
		final boolean flag2 = y == stemHeight + 2 && x >= -1 && x <= 1 && z >= -1 && z <= 1 && Math.abs(x) == Math.abs(z);
		return flag || flag1 || flag2;
	}

	@Override
	public int getPetalHeight()
	{
		return 3;
	}

	@Override
	public int getPetalRadius()
	{
		return 2;
	}
}