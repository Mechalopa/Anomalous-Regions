package com.github.mechalopa.strangebiomez.world.level.block;

import javax.annotation.Nullable;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class PileBlock extends Block implements SimpleWaterloggedBlock
{
	public static final MapCodec<PileBlock> CODEC = simpleCodec(PileBlock::new);
	private static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
	public static final IntegerProperty LAYERS = BlockStateProperties.LAYERS;
	protected static final VoxelShape[] SHAPE_BY_LAYER = new VoxelShape[]
	{
			Shapes.empty(),
			Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D),
			Block.box(0.0D, 0.0D, 0.0D, 16.0D, 4.0D, 16.0D),
			Block.box(0.0D, 0.0D, 0.0D, 16.0D, 6.0D, 16.0D),
			Block.box(0.0D, 0.0D, 0.0D, 16.0D, 8.0D, 16.0D),
			Block.box(0.0D, 0.0D, 0.0D, 16.0D, 10.0D, 16.0D),
			Block.box(0.0D, 0.0D, 0.0D, 16.0D, 12.0D, 16.0D),
			Block.box(0.0D, 0.0D, 0.0D, 16.0D, 14.0D, 16.0D),
			Block.box(0.0D, 0.0D, 0.0D, 16.0D, 16.0D, 16.0D)
	};

	public PileBlock(BlockBehaviour.Properties properties)
	{
		super(properties);
		this.registerDefaultState(this.stateDefinition.any().setValue(WATERLOGGED, Boolean.valueOf(false)).setValue(LAYERS, Integer.valueOf(1)));
	}

	@Override
	public MapCodec<PileBlock> codec()
	{
		return CODEC;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
	{
		builder.add(WATERLOGGED, LAYERS);
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context)
	{
		return SHAPE_BY_LAYER[state.getValue(LAYERS)];
	}

	@Override
	protected boolean useShapeForLightOcclusion(BlockState state)
	{
		return state.getValue(LAYERS) != 8;
	}

	@Override
	protected float getShadeBrightness(BlockState state, BlockGetter level, BlockPos pos)
	{
		return state.getValue(LAYERS) == 8 ? 0.2F : 1.0F;
	}

	@Override
	protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos)
	{
		BlockState blockstate = level.getBlockState(pos.below());
		return Block.canSupportCenter(level, pos.below(), Direction.UP) || Block.isFaceFull(blockstate.getCollisionShape(level, pos.below()), Direction.UP) || (blockstate.is(this) && blockstate.getValue(LAYERS) == 8);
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

	@Override
	protected boolean canBeReplaced(BlockState state, BlockPlaceContext useContext)
	{
		int i = state.getValue(LAYERS);

		if (!useContext.getItemInHand().is(this.asItem()) || i >= 8)
		{
			return false;
		}
		else
		{
			return useContext.replacingClickedOnBlock() ? useContext.getClickedFace() == Direction.UP : true;
		}
	}

	@Override
	protected FluidState getFluidState(BlockState state)
	{
		return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
	}

	@Override
	public boolean placeLiquid(LevelAccessor level, BlockPos pos, BlockState state, FluidState fluidState)
	{
		return state.getValue(LAYERS) != 8 ? SimpleWaterloggedBlock.super.placeLiquid(level, pos, state, fluidState) : false;
	}

	@Override
	public boolean canPlaceLiquid(@Nullable Player player, BlockGetter level, BlockPos pos, BlockState state, Fluid fluid)
	{
		return state.getValue(LAYERS) != 8 ? SimpleWaterloggedBlock.super.canPlaceLiquid(player, level, pos, state, fluid) : false;
	}

	@Nullable
	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context)
	{
		BlockState blockstate = context.getLevel().getBlockState(context.getClickedPos());
		FluidState fluidstate = context.getLevel().getFluidState(context.getClickedPos());

		if (blockstate.is(this))
		{
			int i = blockstate.getValue(LAYERS);
			return blockstate.setValue(WATERLOGGED, Boolean.valueOf(fluidstate.is(Fluids.WATER)) && i < 7).setValue(LAYERS, Integer.valueOf(Math.min(8, i + 1)));
		}
		else
		{
			return this.defaultBlockState().setValue(WATERLOGGED, Boolean.valueOf(fluidstate.is(Fluids.WATER)));
		}
	}

	@Override
	protected boolean isPathfindable(BlockState state, PathComputationType pathComputationType)
	{
		switch (pathComputationType)
		{
		case LAND:
			return state.getValue(LAYERS) < 5;
		case WATER:
			return state.getFluidState().is(FluidTags.WATER);
		case AIR:
			return false;
		default:
			return false;
		}
	}
}