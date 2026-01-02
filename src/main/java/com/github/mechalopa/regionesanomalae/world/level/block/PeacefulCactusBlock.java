package com.github.mechalopa.regionesanomalae.world.level.block;

import com.github.mechalopa.regionesanomalae.util.ModTags;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CactusBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.neoforged.neoforge.common.util.TriState;

public class PeacefulCactusBlock extends CactusBlock
{
	public PeacefulCactusBlock(BlockBehaviour.Properties properties)
	{
		super(properties);
	}

	@SuppressWarnings("deprecation")
	@Override
	protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos)
	{
		for (Direction direction : Direction.Plane.HORIZONTAL)
		{
			BlockState blockstate = level.getBlockState(pos.relative(direction));

			if (blockstate.isSolid() || level.getFluidState(pos.relative(direction)).is(FluidTags.LAVA))
			{
				return false;
			}
		}

		BlockState blockstate1 = level.getBlockState(pos.below());

		TriState soilDecision = blockstate1.canSustainPlant(level, pos.below(), Direction.UP, state);

		if (!soilDecision.isDefault())
		{
			return soilDecision.isTrue();
		}

		return (blockstate1.is(ModTags.BlockTags.PEACEFUL_CACTUS_PLANTABLE_ON)) && !level.getBlockState(pos.above()).liquid();
	}

	@Override
	protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity){}

	@Override
	protected boolean isPathfindable(BlockState state, PathComputationType pathComputationType)
	{
		switch (pathComputationType)
		{
		case LAND:
		case AIR:
			return true;
		case WATER:
		default:
			return false;
		}
	}

	public static Block create()
	{
		return new PeacefulCactusBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).randomTicks().strength(0.4F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY));
	}
}