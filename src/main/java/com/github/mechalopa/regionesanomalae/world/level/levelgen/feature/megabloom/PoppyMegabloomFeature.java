package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.megabloom;

import com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations.UnicolorMegabloomConfiguration;
import com.mojang.serialization.Codec;

public class PoppyMegabloomFeature extends AbstractUnicolorMegabloomFeature
{
	public PoppyMegabloomFeature(Codec<UnicolorMegabloomConfiguration> codec)
	{
		super(codec);
	}

	@Override
	public boolean isPetalPlaceable(int petalRadius, int stemHeight, int x, int y, int z)
	{
		final boolean flag = y == stemHeight && Math.abs(x) <= 1 && Math.abs(z) <= 1;
		final boolean flag1 = y == stemHeight + 1 && (((x == -petalRadius || x == petalRadius || z == -petalRadius || z == petalRadius) && x != z && x != -z) || (x == 0 && z == 0));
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
		return 2;
	}
}