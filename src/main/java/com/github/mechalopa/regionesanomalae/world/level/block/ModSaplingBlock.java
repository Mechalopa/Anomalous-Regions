package com.github.mechalopa.regionesanomalae.world.level.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class ModSaplingBlock extends SaplingBlock
{
	public ModSaplingBlock(TreeGrower treeGrower, BlockBehaviour.Properties properties)
	{
		super(treeGrower, properties);
	}

	public static Block create(TreeGrower treeGrower)
	{
		return new ModSaplingBlock(treeGrower, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY));
	}
}