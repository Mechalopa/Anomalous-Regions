package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public class ModColumnsConfiguration implements FeatureConfiguration
{
	public static final Codec<ModColumnsConfiguration> CODEC = RecordCodecBuilder.create(p -> p.group(
			RegistryCodecs.homogeneousList(Registries.BLOCK).fieldOf("cannot_place_on").forGetter(p1 -> p1.cannotPlaceOn),
			Codec.floatRange(0.0F, 1.0F).fieldOf("clustering_chance").orElse(0.9F).forGetter(p1 -> p1.clusteringChance),
			IntProvider.codec(1, 10).fieldOf("height").forGetter(p1 -> p1.height),
			IntProvider.codec(0, 3).fieldOf("reach").forGetter(p1 -> p1.reach),
			BlockState.CODEC.fieldOf("state").forGetter(p1 -> p1.state)
			).apply(p, ModColumnsConfiguration::new));

	private final HolderSet<Block> cannotPlaceOn;
	private final float clusteringChance;
	private final IntProvider height;
	private final IntProvider reach;
	private final BlockState state;

	public ModColumnsConfiguration(HolderSet<Block> cannotPlaceOn, float clusteringChance, IntProvider height, IntProvider reach, BlockState state)
	{
		this.cannotPlaceOn = cannotPlaceOn;
		this.clusteringChance = clusteringChance;
		this.height = height;
		this.reach = reach;
		this.state = state;
	}

	public HolderSet<Block> cannotPlaceOn()
	{
		return this.cannotPlaceOn;
	}

	public float clusteringChance()
	{
		return this.clusteringChance;
	}

	public IntProvider height()
	{
		return this.height;
	}

	public IntProvider reach()
	{
		return this.reach;
	}

	public BlockState state()
	{
		return this.state;
	}
}