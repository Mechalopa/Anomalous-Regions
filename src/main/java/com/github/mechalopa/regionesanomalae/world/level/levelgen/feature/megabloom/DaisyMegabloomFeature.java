package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.megabloom;

import com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations.BicolorMegabloomConfiguration;
import com.mojang.serialization.Codec;

public class DaisyMegabloomFeature extends AbstractBicolorMegabloomFeature
{
	public DaisyMegabloomFeature(Codec<BicolorMegabloomConfiguration> codec)
	{
		super(codec);
	}

	@Override
	public boolean isPetalPlaceable(int petalRadius, int stemHeight, int x, int y, int z)
	{
		final boolean flag = y == stemHeight && Math.abs(x) + Math.abs(z) <= 4;
		final boolean flag1 = this.isSecondaryPetalColor(petalRadius, stemHeight, x, y, z);
		return flag || flag1;
	}

	@Override
	public boolean isSecondaryPetalColor(int petalRadius, int stemHeight, int x, int y, int z)
	{
		return y == stemHeight + 1 && x >= -1 && x <= 1 && z >= -1 && z <= 1;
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