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
		final boolean flag = y == stemHeight && Math.abs(x) <= 2 && Math.abs(z) <= 2;
		final boolean flag1 = this.isSecondaryPetalColor(petalRadius, stemHeight, x, y, z);
		return flag || flag1 || (Math.abs(x) == 1 && Math.abs(z) == 3) || (Math.abs(x) == 3 && Math.abs(z) == 1);
	}

	@Override
	public boolean isSecondaryPetalColor(int petalRadius, int stemHeight, int x, int y, int z)
	{
		return y == stemHeight + 1 && Math.abs(x) <= 1 && Math.abs(z) <= 1;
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