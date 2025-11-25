package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations;

import java.util.List;
import java.util.stream.Stream;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.Holder;
import net.minecraft.util.random.Weight;
import net.minecraft.util.random.WeightedEntry;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public record WeightedFeatureConfiguration(List<WeightedFeatureConfiguration.FeatureEntry> entries) implements FeatureConfiguration
{
	public static final Codec<WeightedFeatureConfiguration> CODEC = RecordCodecBuilder.create(p -> p.group(WeightedFeatureConfiguration.FeatureEntry.CODEC.listOf().fieldOf("entries").forGetter(WeightedFeatureConfiguration::entries)).apply(p, WeightedFeatureConfiguration::new));

	@Override
	public Stream<ConfiguredFeature<?, ?>> getFeatures()
	{
		return entries.stream().flatMap(p -> p.feature().value().getFeatures());
	}

	public static class FeatureEntry extends WeightedEntry.IntrusiveBase
	{
		public static final Codec<WeightedFeatureConfiguration.FeatureEntry> CODEC = RecordCodecBuilder.<WeightedFeatureConfiguration.FeatureEntry>create(p -> p.group(
				PlacedFeature.CODEC.fieldOf("feature").forGetter(p1 -> p1.feature),
				Weight.CODEC.fieldOf("weight").forGetter(WeightedEntry.IntrusiveBase::getWeight)
				).apply(p, WeightedFeatureConfiguration.FeatureEntry::new));

		private final Holder<PlacedFeature> feature;

		public FeatureEntry(Holder<PlacedFeature> feature, int weight)
		{
			this(feature, Weight.of(weight));
		}

		public FeatureEntry(Holder<PlacedFeature> feature, Weight weight)
		{
			super(weight);
			this.feature = feature;
		}

		public Holder<PlacedFeature> feature()
		{
			return this.feature;
		}
	}
}