package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public class BuriedBoneConfiguration implements FeatureConfiguration
{
	public static final Codec<BuriedBoneConfiguration> CODEC = RecordCodecBuilder.create(p -> p.group(
			BlockPredicate.CODEC.fieldOf("allowed_placement").forGetter(p1 -> p1.allowedPlacement),
			Codec.floatRange(0.0F, 1.0F).fieldOf("chance_of_bone_block").orElse(0.0F).forGetter(p1 -> p1.chanceOfBoneBlock)
			).apply(p, BuriedBoneConfiguration::new));

	private final BlockPredicate allowedPlacement;
	private final float chanceOfBoneBlock;

	public BuriedBoneConfiguration(BlockPredicate allowedPlacement, float chanceOfBoneBlock)
	{
		super();
		this.allowedPlacement = allowedPlacement;
		this.chanceOfBoneBlock = chanceOfBoneBlock;
	}

	public BlockPredicate allowedPlacement()
	{
		return this.allowedPlacement;
	}

	public float chanceOfBoneBlock()
	{
		return this.chanceOfBoneBlock;
	}
}