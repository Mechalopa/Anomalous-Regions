package com.github.mechalopa.regionesanomalae.world.level.block;

import com.github.mechalopa.regionesanomalae.registry.ModBlocks;
import com.github.mechalopa.regionesanomalae.util.ModTags;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.common.IShearable;

public class TallDeadBushBlock extends ModDoublePlantBlock implements IShearable
{
	public TallDeadBushBlock(BlockBehaviour.Properties properties)
	{
		super(properties);
	}

	@Override
	protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos)
	{
		return this == ModBlocks.SCARY_DEAD_BUSH.get() ? state.is(ModTags.BlockTags.SCARY_DEAD_BUSH_MAY_PLACE_ON) : (this == ModBlocks.TWISTING_DEAD_BUSH.get() ? state.is(ModTags.BlockTags.TWISTING_DEAD_BUSH_MAY_PLACE_ON) : state.is(BlockTags.DEAD_BUSH_MAY_PLACE_ON));
	}

	public static Block create()
	{
		return new TallDeadBushBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).replaceable().noCollission().instabreak().sound(SoundType.GRASS).ignitedByLava().pushReaction(PushReaction.DESTROY));
	}
}