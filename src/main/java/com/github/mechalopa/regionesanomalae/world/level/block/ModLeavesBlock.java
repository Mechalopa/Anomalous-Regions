package com.github.mechalopa.regionesanomalae.world.level.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class ModLeavesBlock extends LeavesBlock
{
	public ModLeavesBlock()
	{
		this(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).sound(SoundType.GRASS));
	}

	public ModLeavesBlock(BlockBehaviour.Properties properties)
	{
		super(properties.strength(0.2F).randomTicks().noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).isSuffocating((state, getter, pos) -> false).isViewBlocking((state, getter, pos) -> false).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor((state, getter, pos) -> false));
	}

	@Override
	public boolean isFlammable(BlockState state, BlockGetter getter, BlockPos pos, Direction direction)
	{
		return true;
	}

	@Override
	public int getFlammability(BlockState state, BlockGetter getter, BlockPos pos, Direction direction)
	{
		return 60;
	}

	@Override
	public int getFireSpreadSpeed(BlockState state, BlockGetter getter, BlockPos pos, Direction direction)
	{
		return 30;
	}
}