package com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public class MegabloomConfiguration implements FeatureConfiguration
{
	public static final Codec<MegabloomConfiguration> CODEC = RecordCodecBuilder.create(p -> p.group(
			Codec.INT.fieldOf("foliage_radius").orElse(2).forGetter(p1 -> p1.foliageRadius),
			BlockStateProvider.CODEC.fieldOf("petal_provider").forGetter(p1 -> p1.petalProvider),
			BlockStateProvider.CODEC.fieldOf("stem_provider").forGetter(p1 -> p1.stemProvider)
			).apply(p, MegabloomConfiguration::new));

	private final int foliageRadius;
	private final BlockStateProvider petalProvider;
	private final BlockStateProvider stemProvider;

	public MegabloomConfiguration(int foliageRadius, BlockStateProvider petalProvider, BlockStateProvider stemProvider)
	{
		this.foliageRadius = foliageRadius;
		this.petalProvider = petalProvider;
		this.stemProvider = stemProvider;
	}

	public int foliageRadius()
	{
		return this.foliageRadius;
	}

	public BlockStateProvider petalProvider()
	{
		return this.petalProvider;
	}

	public BlockStateProvider stemProvider()
	{
		return this.stemProvider;
	}
}