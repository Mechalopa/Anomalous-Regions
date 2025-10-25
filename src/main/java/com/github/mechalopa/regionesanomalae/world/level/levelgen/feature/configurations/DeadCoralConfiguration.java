package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public class DeadCoralConfiguration implements FeatureConfiguration
{
	public static final Codec<DeadCoralConfiguration> CODEC = RecordCodecBuilder.create(p -> p.group(
			Codec.floatRange(0.0F, 1.0F).fieldOf("chance_of_dead_coral_on_disk").forGetter(p1 -> p1.chanceOfDeadCoralOnDisk),
			Codec.floatRange(0.0F, 1.0F).fieldOf("chance_of_dead_coral_on_tree").forGetter(p1 -> p1.chanceOfDeadCoralOnTree),
			Codec.floatRange(0.0F, 1.0F).fieldOf("chance_of_dead_wall_coral_on_tree").forGetter(p1 -> p1.chanceOfDeadWallCoralOnTree),
			Codec.floatRange(0.0F, 1.0F).fieldOf("chance_of_place_dead_coral_block").forGetter(p1 -> p1.chanceOfPlaceDeadCoralBlock),
			Codec.intRange(0, 4).fieldOf("disk_half_height").forGetter(p1 -> p1.diskHalfHeight),
			IntProvider.codec(0, 8).fieldOf("disk_radius").forGetter(p1 -> p1.diskRadius),
			BlockPredicate.CODEC.fieldOf("disk_target").forGetter(p1 -> p1.diskTarget),
			Codec.floatRange(0.0F, 1.0F).fieldOf("tree_chance").forGetter(p1 -> p1.treeChance)
			).apply(p, DeadCoralConfiguration::new));

	private final float chanceOfDeadCoralOnDisk;
	private final float chanceOfDeadCoralOnTree;
	private final float chanceOfDeadWallCoralOnTree;
	private final float chanceOfPlaceDeadCoralBlock;
	private final int diskHalfHeight;
	private final IntProvider diskRadius;
	private final BlockPredicate diskTarget;
	private final float treeChance;

	public DeadCoralConfiguration(float chanceOfDeadCoralOnDisk, float chanceOfDeadCoralOnTree, float chanceOfDeadWallCoralOnTree, float chanceOfPlaceDeadCoralBlock, int diskHalfHeight, IntProvider diskRadius, BlockPredicate diskTarget, float treeChance)
	{
		this.chanceOfDeadCoralOnDisk = chanceOfDeadCoralOnDisk;
		this.chanceOfDeadCoralOnTree = chanceOfDeadCoralOnTree;
		this.chanceOfDeadWallCoralOnTree = chanceOfDeadWallCoralOnTree;
		this.chanceOfPlaceDeadCoralBlock = chanceOfPlaceDeadCoralBlock;
		this.diskHalfHeight = diskHalfHeight;
		this.diskRadius = diskRadius;
		this.diskTarget = diskTarget;
		this.treeChance = treeChance;
	}

	public float chanceOfDeadCoralOnDisk()
	{
		return this.chanceOfDeadCoralOnDisk;
	}

	public float chanceOfDeadCoralOnTree()
	{
		return this.chanceOfDeadCoralOnTree;
	}

	public float chanceOfDeadWallCoralOnTree()
	{
		return this.chanceOfDeadWallCoralOnTree;
	}

	public float chanceOfPlaceDeadCoralBlock()
	{
		return this.chanceOfPlaceDeadCoralBlock;
	}

	public int diskHalfHeight()
	{
		return this.diskHalfHeight;
	}

	public IntProvider diskRadius()
	{
		return this.diskRadius;
	}

	public BlockPredicate diskTarget()
	{
		return this.diskTarget;
	}

	public float treeChance()
	{
		return this.treeChance;
	}
}