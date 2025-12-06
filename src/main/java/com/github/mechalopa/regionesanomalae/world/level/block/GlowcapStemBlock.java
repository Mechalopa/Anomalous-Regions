package com.github.mechalopa.regionesanomalae.world.level.block;

import com.github.mechalopa.regionesanomalae.util.ModUtils;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

public class GlowcapStemBlock extends RotatedPillarBlock
{
	public GlowcapStemBlock(BlockBehaviour.Properties properties)
	{
		super(properties);
	}

	@Override
	protected boolean skipRendering(BlockState state, BlockState adjacentBlockState, Direction side)
	{
		return adjacentBlockState.is(this) ? true : super.skipRendering(state, adjacentBlockState, side);
	}

	public static Block create(MapColor mapColor)
	{
		return new GlowcapStemBlock(BlockBehaviour.Properties.of().mapColor(mapColor).noOcclusion().instrument(NoteBlockInstrument.BASS).strength(0.2F).sound(SoundType.WOOD).lightLevel(p -> 10).ignitedByLava().isRedstoneConductor(ModUtils::never));
	}
}