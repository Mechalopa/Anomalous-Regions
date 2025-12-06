package com.github.mechalopa.regionesanomalae.world.level.block;

import javax.annotation.Nullable;

import com.github.mechalopa.regionesanomalae.util.ModTags;
import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.DirtPathBlock;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.PowderSnowBlock;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class BuriedBoneBlock extends DirectionalBlock implements SimpleWaterloggedBlock
{
	public static final MapCodec<BuriedBoneBlock> CODEC = simpleCodec(BuriedBoneBlock::new);
	private static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
	protected static final VoxelShape DOWN_AABB = Block.box(5.0D, 2.0D, 5.0D, 11.0D, 16.0D, 11.0D);
	protected static final VoxelShape UP_AABB = Block.box(5.0D, 0.0D, 5.0D, 11.0D, 14.0D, 11.0D);
	protected static final VoxelShape NORTH_AABB = Block.box(5.0D, 5.0D, 2.0D, 11.0D, 11.0D, 16.0D);
	protected static final VoxelShape SOUTH_AABB = Block.box(5.0D, 5.0D, 0.0D, 11.0D, 11.0D, 14.0D);
	protected static final VoxelShape WEST_AABB = Block.box(2.0D, 5.0D, 5.0D, 16.0D, 11.0D, 11.0D);
	protected static final VoxelShape EAST_AABB = Block.box(0.0D, 5.0D, 5.0D, 14.0D, 11.0D, 11.0D);

	public BuriedBoneBlock(BlockBehaviour.Properties properties)
	{
		super(properties);
		this.registerDefaultState(this.stateDefinition.any().setValue(WATERLOGGED, Boolean.valueOf(false)).setValue(FACING, Direction.UP));
	}

	@Override
	public MapCodec<BuriedBoneBlock> codec()
	{
		return CODEC;
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context)
	{
		switch (state.getValue(FACING))
		{
		case DOWN:
			return DOWN_AABB;
		case UP:
		default:
			return UP_AABB;
		case NORTH:
			return NORTH_AABB;
		case SOUTH:
			return SOUTH_AABB;
		case WEST:
			return WEST_AABB;
		case EAST:
			return EAST_AABB;
		}
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
	{
		builder.add(WATERLOGGED, FACING);
	}

	@Override
	protected BlockState updateShape(BlockState state, Direction facing, BlockState facingState, LevelAccessor level, BlockPos currentPos, BlockPos facingPos)
	{
		if (!this.canSurvive(state, level, currentPos))
		{
			return Blocks.AIR.defaultBlockState();
		}
		else
		{
			if (state.getValue(WATERLOGGED))
			{
				level.scheduleTick(currentPos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
			}

			return super.updateShape(state, facing, facingState, level, currentPos, facingPos);
		}
	}

	@Nullable
	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context)
	{
		FluidState fluidstate = context.getLevel().getFluidState(context.getClickedPos());

		for (Direction direction : context.getNearestLookingDirections())
		{
			BlockState blockstate = this.defaultBlockState().setValue(FACING, direction.getOpposite());

			if (blockstate.canSurvive(context.getLevel(), context.getClickedPos()))
			{
				return blockstate.setValue(WATERLOGGED, Boolean.valueOf(fluidstate.is(Fluids.WATER)));
			}
		}

		return null;
	}

	@Override
	protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos)
	{
		return canAttach(level, pos, state.getValue(FACING).getOpposite());
	}

	public static boolean canAttach(LevelReader level, BlockPos pos, Direction direction)
	{
		BlockPos blockpos = pos.relative(direction);
		BlockState state = level.getBlockState(blockpos);
		return state.getBlock() instanceof PowderSnowBlock || (direction.getAxis().isHorizontal() && (state.is(ModTags.BlockTags.FARMLANDS) || state.getBlock() instanceof FarmBlock || state.getBlock() instanceof DirtPathBlock) && Block.canSupportCenter(level, blockpos, direction.getOpposite())) || state.isFaceSturdy(level, blockpos, direction.getOpposite());
	}

	@Override
	protected FluidState getFluidState(BlockState state)
	{
		return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
	}

	@Override
	protected boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos)
	{
		return state.getFluidState().isEmpty();
	}

	@Override
	protected BlockState rotate(BlockState state, Rotation rotation)
	{
		return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
	}

	@Override
	protected BlockState mirror(BlockState state, Mirror mirror)
	{
		return state.setValue(FACING, mirror.mirror(state.getValue(FACING)));
	}

	@Override
	protected boolean isPathfindable(BlockState state, PathComputationType pathComputationType)
	{
		return pathComputationType == PathComputationType.AIR && !this.hasCollision ? true : super.isPathfindable(state, pathComputationType);
	}

	@Override
	public Item asItem()
	{
		return Items.BONE;
	}
}