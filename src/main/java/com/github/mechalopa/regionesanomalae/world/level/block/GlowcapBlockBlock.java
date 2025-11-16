package com.github.mechalopa.regionesanomalae.world.level.block;

import net.minecraft.world.level.block.HalfTransparentBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class GlowcapBlockBlock extends HalfTransparentBlock
{
	public GlowcapBlockBlock(BlockBehaviour.Properties properties)
	{
		super(properties.noOcclusion().instrument(NoteBlockInstrument.BASS).strength(0.2F).sound(SoundType.WOOD).ignitedByLava().isRedstoneConductor((state, getter, pos) -> false));
	}
}