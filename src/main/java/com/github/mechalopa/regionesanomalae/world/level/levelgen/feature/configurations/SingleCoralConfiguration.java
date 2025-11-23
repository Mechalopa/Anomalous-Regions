package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public class SingleCoralConfiguration implements FeatureConfiguration
{
	public static final Codec<SingleCoralConfiguration> CODEC = RecordCodecBuilder.create(p -> p.group(
			BlockPredicate.CODEC.fieldOf("allowed_placement").forGetter(p1 -> p1.allowedPlacement),
			TagKey.hashedCodec(Registries.BLOCK).fieldOf("coral_tag").forGetter(p1 -> p1.coralTag),
			Codec.floatRange(0.0F, 1.0F).fieldOf("probability").orElse(1.0F).forGetter(p1 -> p1.probability),
			BlockPredicate.CODEC.fieldOf("target").forGetter(p1 -> p1.target),
			TagKey.hashedCodec(Registries.BLOCK).fieldOf("wall_coral_tag").forGetter(p1 -> p1.wallCoralTag)
			).apply(p, SingleCoralConfiguration::new));

	private final BlockPredicate allowedPlacement;
	private final TagKey<Block> coralTag;
	private final float probability;
	private final BlockPredicate target;
	private final TagKey<Block> wallCoralTag;

	public SingleCoralConfiguration(BlockPredicate allowedPlacement, TagKey<Block> coralTag, float probability, BlockPredicate target, TagKey<Block> wallCoralTag)
	{
		super();
		this.allowedPlacement = allowedPlacement;
		this.coralTag = coralTag;
		this.probability = probability;
		this.target = target;
		this.wallCoralTag = wallCoralTag;
	}

	public BlockPredicate allowedPlacement()
	{
		return this.allowedPlacement;
	}

	public TagKey<Block> coralTag()
	{
		return this.coralTag;
	}

	public float probability()
	{
		return this.probability;
	}

	public BlockPredicate target()
	{
		return this.target;
	}

	public TagKey<Block> wallCoralTag()
	{
		return this.wallCoralTag;
	}
}