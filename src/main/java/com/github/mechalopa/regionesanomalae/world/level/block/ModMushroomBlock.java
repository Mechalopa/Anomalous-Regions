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

//	@Override
//	protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos)
//	{
//		BlockPos blockpos = pos.below();
//		BlockState blockstate = level.getBlockState(blockpos);
//		TriState soilDecision = blockstate.canSustainPlant(level, blockpos, Direction.UP, state);
//		return blockstate.is(BlockTags.MUSHROOM_GROW_BLOCK) ? true : soilDecision.isDefault() ? (level.getRawBrightness(pos, 0) < 13 && this.mayPlaceOn(blockstate, level, blockpos)) : soilDecision.isTrue();
//	}
}