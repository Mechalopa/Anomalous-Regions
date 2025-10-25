package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public class SkullPoleConfiguration implements FeatureConfiguration
{
	public static final Codec<SkullPoleConfiguration> CODEC = RecordCodecBuilder.create(p -> p.group(
			Codec.floatRange(0.0F, 1.0F).fieldOf("chance_of_skull").forGetter(p1 -> p1.chanceOfSkull),
			BlockState.CODEC.fieldOf("fence").forGetter(p1 -> p1.fence),
			IntProvider.codec(1, 32).fieldOf("iteration_count").forGetter(p1 -> p1.iterationCount),
			ExtraCodecs.NON_NEGATIVE_INT.fieldOf("max_horizontal_distance").forGetter(p1 -> p1.maxHorizontalDistance),
			BlockState.CODEC.fieldOf("skull").forGetter(p1 -> p1.skull),
			BlockState.CODEC.fieldOf("torch").forGetter(p1 -> p1.torch)
			).apply(p, SkullPoleConfiguration::new));

	private final float chanceOfSkull;
	private final BlockState fence;
	private final IntProvider iterationCount;
	private final int maxHorizontalDistance;
	private final BlockState skull;
	private final BlockState torch;

	public SkullPoleConfiguration(float chanceOfSkull, BlockState fence, IntProvider iterationCount, int maxHorizontalDistance, BlockState skull, BlockState torch)
	{
		this.chanceOfSkull = chanceOfSkull;
		this.fence = fence;
		this.iterationCount = iterationCount;
		this.maxHorizontalDistance = maxHorizontalDistance;
		this.skull = skull;
		this.torch = torch;
	}

	public float chanceOfSkull()
	{
		return this.chanceOfSkull;
	}

	public BlockState fence()
	{
		return this.fence;
	}

	public IntProvider iterationCount()
	{
		return this.iterationCount;
	}

	public int maxHorizontalDistance()
	{
		return this.maxHorizontalDistance;
	}

	public BlockState skull()
	{
		return this.skull;
	}

	public BlockState torch()
	{
		return this.torch;
	}
}