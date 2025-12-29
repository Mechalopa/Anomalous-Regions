package com.github.mechalopa.regionesanomalae.world.level.block;

import com.github.mechalopa.regionesanomalae.util.ModUtils;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class UmbralLeavesBlock extends ModLeavesBlock
{
	public UmbralLeavesBlock(BlockBehaviour.Properties properties)
	{
		super(properties);
	}

	@Override
	protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random)
	{
		if (random.nextBoolean())
		{
			super.randomTick(state, level, pos, random);
		}
	}

	@Override
	protected boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos)
	{
		return false;
	}

	@Override
	protected int getLightBlock(BlockState state, BlockGetter level, BlockPos pos)
	{
		return level.getMaxLightLevel();
	}

//	@Override
//	public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random)
//	{
//		super.animateTick(state, level, pos, random);
//
//		if (random.nextInt(10) == 0)
//		{
//			BlockPos blockpos = pos.below();
//			BlockState blockstate = level.getBlockState(blockpos);
//
//			if (!isFaceFull(blockstate.getCollisionShape(level, blockpos), Direction.UP))
//			{
//				ParticleUtils.spawnParticleBelow(level, pos, random, ParticleTypes.CHERRY_LEAVES);
//			}
//		}
//	}

	@Override
	public int getFlammability(BlockState state, BlockGetter getter, BlockPos pos, Direction direction)
	{
		return 5;
	}

	@Override
	public int getFireSpreadSpeed(BlockState state, BlockGetter getter, BlockPos pos, Direction direction)
	{
		return 5;
	}

	public static Block create(MapColor mapColor, SoundType soundType)
	{
		return new UmbralLeavesBlock(BlockBehaviour.Properties.of().mapColor(mapColor).strength(0.8F, 2.5F).randomTicks().sound(soundType).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).isSuffocating(ModUtils::never).isViewBlocking(ModUtils::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(ModUtils::never));
	}
}