package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public class ModHugeMushroomConfiguration implements FeatureConfiguration
{
	public static final Codec<ModHugeMushroomConfiguration> CODEC = RecordCodecBuilder.create(p -> p.group(
			BlockPredicate.CODEC.fieldOf("allowed_placement").forGetter(p1 -> p1.allowedPlacement),
			BlockStateProvider.CODEC.fieldOf("cap_provider").forGetter(p1 -> p1.capProvider),
			Codec.INT.fieldOf("foliage_radius").orElse(2).forGetter(p1 -> p1.foliageRadius),
			Codec.intRange(0, 32).fieldOf("stem_base_height").forGetter(p1 -> p1.stemBaseHeight),
			Codec.intRange(0, 24).fieldOf("stem_height_rand").forGetter(p1 -> p1.stemHeightRand),
			BlockStateProvider.CODEC.fieldOf("stem_provider").forGetter(p1 -> p1.stemProvider)
			).apply(p, ModHugeMushroomConfiguration::new));

	private final BlockPredicate allowedPlacement;
	private final BlockStateProvider capProvider;
	private final int foliageRadius;
	private final int stemBaseHeight;
	private final int stemHeightRand;
	private final BlockStateProvider stemProvider;

	public ModHugeMushroomConfiguration(BlockPredicate allowedPlacement, BlockStateProvider capProvider, int foliageRadius, int stemBaseHeight, int stemHeightRand, BlockStateProvider stemProvider)
	{
		this.allowedPlacement = allowedPlacement;
		this.capProvider = capProvider;
		this.foliageRadius = foliageRadius;
		this.stemBaseHeight = stemBaseHeight;
		this.stemHeightRand = stemHeightRand;
		this.stemProvider = stemProvider;
	}

	public BlockPredicate allowedPlacement()
	{
		return this.allowedPlacement;
	}

	public BlockStateProvider capProvider()
	{
		return this.capProvider;
	}

	public int foliageRadius()
	{
		return this.foliageRadius;
	}

	public int stemBaseHeight()
	{
		return this.stemBaseHeight;
	}

	public int stemHeightRand()
	{
		return this.stemHeightRand;
	}

	public BlockStateProvider stemProvider()
	{
		return this.stemProvider;
	}
}