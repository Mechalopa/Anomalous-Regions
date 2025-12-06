package com.github.mechalopa.regionesanomalae.world.level.block;

import com.github.mechalopa.regionesanomalae.util.ModUtils;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.ParticleUtils;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class MegabloomPetalBlock extends Block
{
	public MegabloomPetalBlock(BlockBehaviour.Properties properties)
	{
		super(properties);
	}

	@Override
	protected int getLightBlock(BlockState state, BlockGetter level, BlockPos pos)
	{
		return 1;
	}

	@Override
	public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random)
	{
		if (level.isRainingAt(pos.above()))
		{
			if (random.nextInt(15) == 1)
			{
				BlockPos blockpos = pos.below();
				BlockState blockstate = level.getBlockState(blockpos);

				if (!blockstate.canOcclude() || !blockstate.isFaceSturdy(level, blockpos, Direction.UP))
				{
					ParticleUtils.spawnParticleBelow(level, pos, random, ParticleTypes.DRIPPING_WATER);
				}
			}
		}
	}

	@Override
	public boolean isFlammable(BlockState state, BlockGetter getter, BlockPos pos, Direction direction)
	{
		return true;
	}

	@Override
	public int getFlammability(BlockState state, BlockGetter getter, BlockPos pos, Direction direction)
	{
		return 60;
	}

	@Override
	public int getFireSpreadSpeed(BlockState state, BlockGetter getter, BlockPos pos, Direction direction)
	{
		return 30;
	}

	public static Block create(MapColor mapColor)
	{
		return new MegabloomPetalBlock(BlockBehaviour.Properties.of().mapColor(mapColor).strength(0.2F).sound(SoundType.FLOWERING_AZALEA).noOcclusion().isValidSpawn(Blocks::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(ModUtils::never));
	}
}