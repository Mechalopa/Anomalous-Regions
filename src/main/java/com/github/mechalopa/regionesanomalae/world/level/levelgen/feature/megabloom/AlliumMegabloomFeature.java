package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.megabloom;

import com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations.UnicolorMegabloomConfiguration;
import com.mojang.serialization.Codec;

public class AlliumMegabloomFeature extends AbstractUnicolorMegabloomFeature
{
	public AlliumMegabloomFeature(Codec<UnicolorMegabloomConfiguration> codec)
	{
		super(codec);
	}

	@Override
	public boolean isPetalPlaceable(int petalRadius, int stemHeight, int x, int y, int z)
	{
		final boolean flag = (y == stemHeight || y == stemHeight + 3) && x >= -1 && x <= 1 && z >= -1 && z <= 1;
		final boolean flag1 = (y == stemHeight + 1 || y == stemHeight + 2) && Math.abs(x) + Math.abs(z) <= 3;
		return flag || flag1;
	}

	@Override
	public int getPetalHeight()
	{
		return 4;
	}

	@Override
	public int getPetalRadius()
	{
		return 2;
	}
}