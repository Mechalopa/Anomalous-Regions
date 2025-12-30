package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public class BuriedBoneConfiguration implements FeatureConfiguration
{
	public static final Codec<BuriedBoneConfiguration> CODEC = RecordCodecBuilder.create(p -> p.group(BlockPredicate.CODEC.fieldOf("target").forGetter(p1 -> p1.target)).apply(p, BuriedBoneConfiguration::new));

	private final BlockPredicate target;

	public BuriedBoneConfiguration(BlockPredicate target)
	{
		super();
		this.target = target;
	}

	public BlockPredicate target()
	{
		return this.target;
	}
}