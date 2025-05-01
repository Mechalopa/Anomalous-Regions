package com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public class ModSpikeConfiguration implements FeatureConfiguration
{
	public static final Codec<ModSpikeConfiguration> CODEC = RecordCodecBuilder.create(p -> p.group(
			BlockPredicate.CODEC.fieldOf("allowed_placement").forGetter(p1 -> p1.allowedPlacement),
			Codec.floatRange(0.0F, 1.0F).fieldOf("chance_of_taller_spike").forGetter(p1 -> p1.chanceOfTallerSpike),
			BlockState.CODEC.fieldOf("state").forGetter(p1 -> p1.state),
			BlockPredicate.CODEC.fieldOf("target").forGetter(p1 -> p1.target)
			).apply(p, ModSpikeConfiguration::new));

	private final BlockPredicate allowedPlacement;
	private final float chanceOfTallerSpike;
	private final BlockState state;
	private final BlockPredicate target;

	public ModSpikeConfiguration(BlockPredicate allowedPlacement, float chanceOfTallerSpike, BlockState state, BlockPredicate target)
	{
		this.allowedPlacement = allowedPlacement;
		this.chanceOfTallerSpike = chanceOfTallerSpike;
		this.state = state;
		this.target = target;
	}

	public BlockPredicate allowedPlacement()
	{
		return this.allowedPlacement;
	}

	public float chanceOfTallerSpike()
	{
		return this.chanceOfTallerSpike;
	}

	public BlockState state()
	{
		return this.state;
	}

	public BlockPredicate target()
	{
		return this.target;
	}
}