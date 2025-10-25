package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public class ModSpikeConfiguration implements FeatureConfiguration
{
	public static final Codec<ModSpikeConfiguration> CODEC = RecordCodecBuilder.create(p -> p.group(
			BlockPredicate.CODEC.fieldOf("allowed_placement").forGetter(p1 -> p1.allowedPlacement),
            Codec.BOOL.fieldOf("allowed_underwater").orElse(false).forGetter(p1 -> p1.allowedUnderwater),
			Codec.floatRange(0.0F, 1.0F).fieldOf("chance_of_taller_spike").orElse(0.0F).forGetter(p1 -> p1.chanceOfTallerSpike),
            Codec.BOOL.fieldOf("check_sea_level").orElse(false).forGetter(p1 -> p1.checkSeaLevel),
			IntProvider.codec(0, 32).fieldOf("height").forGetter(p1 -> p1.height),
			Codec.intRange(0, 32).fieldOf("max_width").orElse(32).forGetter(p1 -> p1.maxWidth),
			BlockStateProvider.CODEC.fieldOf("state_provider").forGetter(p1 -> p1.stateProvider),
			IntProvider.codec(1, 64).fieldOf("taller_spike_additional_height").orElse(UniformInt.of(1, 1)).forGetter(p1 -> p1.tallerSpikeAdditionalHeight),
			BlockPredicate.CODEC.fieldOf("target").forGetter(p1 -> p1.target),
			IntProvider.codec(0, 32).fieldOf("width_element_a").forGetter(p1 -> p1.widthElementA),
			IntProvider.codec(0, 32).fieldOf("width_element_b").forGetter(p1 -> p1.widthElementB),
			Codec.intRange(-16, 16).fieldOf("width_element_c").orElse(-1).forGetter(p1 -> p1.widthElementC),
			ExtraCodecs.NON_NEGATIVE_INT.fieldOf("width_element_d").orElse(1).forGetter(p1 -> p1.widthElementD)
			).apply(p, ModSpikeConfiguration::new));

	private final BlockPredicate allowedPlacement;
	private final boolean allowedUnderwater;
	private final float chanceOfTallerSpike;
	private final boolean checkSeaLevel;
	private final IntProvider height;
	private final int maxWidth;
	private final BlockStateProvider stateProvider;
	private final IntProvider tallerSpikeAdditionalHeight;
	private final BlockPredicate target;
	private final IntProvider widthElementA;
	private final IntProvider widthElementB;
	private final int widthElementC;
	private final int widthElementD;

	public ModSpikeConfiguration(BlockPredicate allowedPlacement, boolean allowedUnderwater, float chanceOfTallerSpike, boolean checkSeaLevel, IntProvider height, int maxWidth, BlockStateProvider stateProvider, IntProvider tallerSpikeAdditionalHeight, BlockPredicate target, IntProvider widthElementA, IntProvider widthElementB, int widthElementC, int widthElementD)
	{
		this.allowedPlacement = allowedPlacement;
		this.allowedUnderwater = allowedUnderwater;
		this.chanceOfTallerSpike = chanceOfTallerSpike;
		this.checkSeaLevel = checkSeaLevel;
		this.height = height;
		this.maxWidth = maxWidth;
		this.stateProvider = stateProvider;
		this.tallerSpikeAdditionalHeight = tallerSpikeAdditionalHeight;
		this.target = target;
		this.widthElementA = widthElementA;
		this.widthElementB = widthElementB;
		this.widthElementC = widthElementC;
		this.widthElementD = widthElementD;
	}

	public BlockPredicate allowedPlacement()
	{
		return this.allowedPlacement;
	}

	public boolean allowedUnderwater()
	{
		return this.allowedUnderwater;
	}

	public float chanceOfTallerSpike()
	{
		return this.chanceOfTallerSpike;
	}

	public boolean checkSeaLevel()
	{
		return this.checkSeaLevel;
	}

	public IntProvider height()
	{
		return this.height;
	}

	public int maxWidth()
	{
		return this.maxWidth;
	}

	public BlockStateProvider stateProvider()
	{
		return this.stateProvider;
	}

	public IntProvider tallerSpikeAdditionalHeight()
	{
		return this.tallerSpikeAdditionalHeight;
	}

	public BlockPredicate target()
	{
		return this.target;
	}

	public IntProvider widthElementA()
	{
		return this.widthElementA;
	}

	public IntProvider widthElementB()
	{
		return this.widthElementB;
	}

	public int widthElementC()
	{
		return this.widthElementC;
	}

	public int widthElementD()
	{
		return this.widthElementD;
	}
}