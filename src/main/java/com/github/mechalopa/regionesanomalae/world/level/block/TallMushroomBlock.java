package com.github.mechalopa.regionesanomalae.world.level.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;

public class TallMushroomBlock extends DoublePlantBlock
{
	public TallMushroomBlock(BlockBehaviour.Properties properties)
	{
		super(properties.noCollission().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY));
	}

	@Override
	protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos)
	{
		return state.isSolidRender(level, pos) || super.mayPlaceOn(state, level, pos);
	}
}