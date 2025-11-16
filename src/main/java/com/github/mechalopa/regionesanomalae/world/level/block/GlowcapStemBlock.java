package com.github.mechalopa.regionesanomalae.world.level.block;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class GlowcapStemBlock extends RotatedPillarBlock
{
	public GlowcapStemBlock(BlockBehaviour.Properties properties)
	{
		super(properties.noOcclusion().instrument(NoteBlockInstrument.BASS).strength(0.2F).sound(SoundType.WOOD).ignitedByLava().isRedstoneConductor((state, getter, pos) -> false));
	}

	@Override
	protected boolean skipRendering(BlockState state, BlockState adjacentBlockState, Direction side)
	{
		return adjacentBlockState.is(this) ? true : super.skipRendering(state, adjacentBlockState, side);
	}
}