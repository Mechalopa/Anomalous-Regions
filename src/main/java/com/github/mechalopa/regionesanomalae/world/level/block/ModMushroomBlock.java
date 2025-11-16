package com.github.mechalopa.regionesanomalae.world.level.block;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;

public class ModMushroomBlock extends BushBlock
{
	public static final MapCodec<ModMushroomBlock> CODEC = simpleCodec(ModMushroomBlock::new);

	@Override
	protected MapCodec<ModMushroomBlock> codec()
	{
		return CODEC;
	}

	public ModMushroomBlock(BlockBehaviour.Properties properties)
	{
		super(properties.noCollission().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY));
	}

	@Override
	protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos)
	{
		return state.isSolidRender(level, pos) || super.mayPlaceOn(state, level, pos);
	}
}