package com.github.mechalopa.strangebiomez.world.level.block;

import javax.annotation.Nullable;

import com.github.mechalopa.strangebiomez.util.ModTags;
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
import net.minecraft.world.level.block.FaceAttachedHorizontalDirectionalBlock;
import net.minecraft.world.level.block.PowderSnowBlock;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class BuriedBoneBlock extends FaceAttachedHorizontalDirectionalBlock implements SimpleWaterloggedBlock
{
	public static final MapCodec<BuriedBoneBlock> CODEC = simpleCodec(BuriedBoneBlock::new);
	private static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
	protected static final VoxelShape CEILING_AABB_X = Block.box(5.0D, 2.0D, 5.0D, 11.0D, 16.0D, 11.0D);
	protected static final VoxelShape CEILING_AABB_Z = Block.box(5.0D, 2.0D, 5.0D, 11.0D, 16.0D, 11.0D);
	protected static final VoxelShape FLOOR_AABB_X = Block.box(5.0D, 0.0D, 5.0D, 11.0D, 14.0D, 11.0D);
	protected static final VoxelShape FLOOR_AABB_Z = Block.box(5.0D, 0.0D, 5.0D, 11.0D, 14.0D, 11.0D);
	protected static final VoxelShape NORTH_AABB = Block.box(5.0D, 5.0D, 2.0D, 11.0D, 11.0D, 16.0D);
	protected static final VoxelShape SOUTH_AABB = Block.box(5.0D, 5.0D, 0.0D, 11.0D, 11.0D, 14.0D);
	protected static final VoxelShape WEST_AABB = Block.box(2.0D, 5.0D, 5.0D, 16.0D, 11.0D, 11.0D);
	protected static final VoxelShape EAST_AABB = Block.box(0.0D, 5.0D, 5.0D, 14.0D, 11.0D, 11.0D);

	public BuriedBoneBlock(BlockBehaviour.Properties properties)
	{
		super(properties);
		this.registerDefaultState(this.stateDefinition.any().setValue(WATERLOGGED, Boolean.valueOf(false)).setValue(FACING, Direction.NORTH).setValue(FACE, AttachFace.WALL));
	}

	@Override
	public MapCodec<BuriedBoneBlock> codec()
	{
		return CODEC;
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context)
	{
		Direction direction = state.getValue(FACING);

		switch (state.getValue(FACE))
		{
		case FLOOR:
			if (direction.getAxis() == Direction.Axis.X)
			{
				return FLOOR_AABB_X;
			}

			return FLOOR_AABB_Z;
		case WALL:
			return switch (direction)
					{
					case EAST -> EAST_AABB;
					case WEST -> WEST_AABB;
					case SOUTH -> SOUTH_AABB;
					case NORTH, UP, DOWN -> NORTH_AABB;
					};
		case CEILING:
		default:
			if (direction.getAxis() == Direction.Axis.X)
			{
				return CEILING_AABB_X;
			}
			else
			{
				return CEILING_AABB_Z;
			}
		}
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
	{
		builder.add(WATERLOGGED, FACING, FACE);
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
		BlockState blockstate = super.getStateForPlacement(context);

		if (blockstate != null)
		{
			FluidState fluidstate = context.getLevel().getFluidState(context.getClickedPos());
			return blockstate.setValue(WATERLOGGED, Boolean.valueOf(fluidstate.is(Fluids.WATER)));
		}

		return blockstate;
	}

	@Override
	protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos)
	{
		return canAttach(level, pos, getConnectedDirection(state).getOpposite());
	}

	public static boolean canAttach(LevelReader level, BlockPos pos, Direction direction)
	{
		BlockPos blockpos = pos.relative(direction);
		BlockState state = level.getBlockState(blockpos);
		return state.is(ModTags.BlockTags.BURIED_BONE_MAY_PLACE_ON) && (state.getBlock() instanceof PowderSnowBlock || Block.canSupportCenter(level, blockpos, direction.getOpposite()));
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