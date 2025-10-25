package com.github.mechalopa.regionesanomalae.world.level.block;

import com.github.mechalopa.regionesanomalae.registry.ModBlocks;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;

public class CurlyGrassBlock extends ModTallGrassBlock
{
	public CurlyGrassBlock()
	{
		super();
	}

	@Override
	public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state)
	{
		DoublePlantBlock doubleplantblock = (DoublePlantBlock)ModBlocks.TALL_CURLY_GRASS.get();

		if (doubleplantblock.defaultBlockState().canSurvive(level, pos) && level.isEmptyBlock(pos.above()))
		{
			DoublePlantBlock.placeAt(level, doubleplantblock.defaultBlockState(), pos, 2);
		}
	}
}