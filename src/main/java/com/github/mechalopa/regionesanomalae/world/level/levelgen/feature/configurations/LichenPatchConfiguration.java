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

@Deprecated(forRemoval = true)
public class LichenPatchConfiguration implements FeatureConfiguration
{
	public static final Codec<LichenPatchConfiguration> CODEC = RecordCodecBuilder.create(p -> p.group(
			RegistryCodecs.homogeneousList(Registries.BLOCK).fieldOf("can_be_placed_on").forGetter(p1 -> p1.canBePlacedOn),
			Codec.floatRange(0.0F, 1.0F).fieldOf("probability").orElse(1.0F).forGetter(p1 -> p1.probability),
			Codec.floatRange(0.0F, 1.0F).fieldOf("probability_in_each_direction").orElse(0.5F).forGetter(p1 -> p1.probabilityInEachDirection),
			BlockState.CODEC.fieldOf("state").forGetter(p1 -> p1.state),
			IntProvider.codec(0, 32).fieldOf("xz_spread").forGetter(p1 -> p1.xzSpread),
			IntProvider.codec(0, 32).fieldOf("y_spread").forGetter(p1 -> p1.ySpread)
			).apply(p, LichenPatchConfiguration::new));

	private final HolderSet<Block> canBePlacedOn;
	private final float probability;
	private final float probabilityInEachDirection;
	private final BlockState state;
	private final IntProvider xzSpread;
	private final IntProvider ySpread;

	public LichenPatchConfiguration(HolderSet<Block> canBePlacedOn, float probability, float probabilityInEachDirection, BlockState state, IntProvider xzSpread, IntProvider ySpread)
	{
		super();
		this.canBePlacedOn = canBePlacedOn;
		this.probability = probability;
		this.probabilityInEachDirection = probabilityInEachDirection;
		this.state = state;
		this.xzSpread = xzSpread;
		this.ySpread = ySpread;
	}

	public HolderSet<Block> canBePlacedOn()
	{
		return this.canBePlacedOn;
	}

	public float probability()
	{
		return this.probability;
	}

	public float probabilityInEachDirection()
	{
		return this.probabilityInEachDirection;
	}

	public BlockState state()
	{
		return this.state;
	}

	public IntProvider xzSpread()
	{
		return this.xzSpread;
	}

	public IntProvider ySpread()
	{
		return this.ySpread;
	}
}