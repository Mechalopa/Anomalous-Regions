package com.github.mechalopa.strangebiomez.world.level.block;

import com.github.mechalopa.strangebiomez.util.ModTags;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;

public class GrimIrisBlock extends ModTallFlowerBlock
{
	public GrimIrisBlock()
	{
		super();
	}

	@Override
	protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos)
	{
		return state.is(ModTags.BlockTags.GRIM_IRIS_PLANTABLE_ON);
	}
}