package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public class AllowedPlacementConfiguration implements FeatureConfiguration
{
	public static final Codec<AllowedPlacementConfiguration> CODEC = RecordCodecBuilder.create(p -> p.group(
			BlockPredicate.CODEC.fieldOf("allowed_placement").forGetter(p1 -> p1.allowedPlacement),
			Codec.floatRange(0.0F, 1.0F).fieldOf("probability").orElse(1.0F).forGetter(p1 -> p1.probability)
			).apply(p, AllowedPlacementConfiguration::new));

	private final BlockPredicate allowedPlacement;
	private final float probability;

	public AllowedPlacementConfiguration(BlockPredicate allowedPlacement, float probability)
	{
		super();
		this.allowedPlacement = allowedPlacement;
		this.probability = probability;
	}

	public BlockPredicate allowedPlacement()
	{
		return this.allowedPlacement;
	}

	public float probability()
	{
		return this.probability;
	}
}