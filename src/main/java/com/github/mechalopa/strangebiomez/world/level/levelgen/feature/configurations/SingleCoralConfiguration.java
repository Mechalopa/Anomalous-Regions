package com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public class SingleCoralConfiguration implements FeatureConfiguration
{
	public static final Codec<SingleCoralConfiguration> CODEC = RecordCodecBuilder.create(p -> p.group(
			BlockPredicate.CODEC.fieldOf("allowed_placement").forGetter(p1 -> p1.allowedPlacement),
			Codec.floatRange(0.0F, 1.0F).fieldOf("probability").orElse(1.0F).forGetter(p1 -> p1.probability),
			Codec.floatRange(0.0F, 1.0F).fieldOf("probability_in_each_direction").orElse(1.0F).forGetter(p1 -> p1.probabilityInEachDirection)
			).apply(p, SingleCoralConfiguration::new));

	private final BlockPredicate allowedPlacement;
	private final float probability;
	private final float probabilityInEachDirection;

	public SingleCoralConfiguration(BlockPredicate allowedPlacement, float probability, float probabilityInEachDirection)
	{
		super();
		this.allowedPlacement = allowedPlacement;
		this.probability = probability;
		this.probabilityInEachDirection = probabilityInEachDirection;
	}

	public BlockPredicate allowedPlacement()
	{
		return this.allowedPlacement;
	}

	public float probability()
	{
		return this.probability;
	}

	public float probabilityInEachDirection()
	{
		return this.probabilityInEachDirection;
	}
}