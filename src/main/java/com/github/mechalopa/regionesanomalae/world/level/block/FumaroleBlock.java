package com.github.mechalopa.regionesanomalae.world.level.block;

import javax.annotation.Nullable;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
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
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class FumaroleBlock extends Block implements SimpleWaterloggedBlock
{
	public static final MapCodec<FumaroleBlock> CODEC = simpleCodec(FumaroleBlock::new);
	private static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
	private static final BooleanProperty POWERED = BlockStateProperties.POWERED;
	private static final VoxelShape SHAPE = Shapes.or(Block.box(2.0D, 0.0D, 2.0D, 14.0D, 7.0D, 14.0D), Block.box(4.0D, 7.0D, 4.0D, 12.0D, 14.0D, 12.0D));

	public FumaroleBlock(BlockBehaviour.Properties properties)
	{
		super(properties);
		this.registerDefaultState(this.stateDefinition.any().setValue(WATERLOGGED, Boolean.valueOf(false)).setValue(POWERED, Boolean.valueOf(false)));
	}

	@Override
	public MapCodec<FumaroleBlock> codec()
	{
		return CODEC;
	}

	@Override
	protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos fromPos, boolean isMoving)
	{
		boolean flag = level.hasNeighborSignal(pos);

		if (flag != state.getValue(POWERED))
		{
			level.setBlock(pos, state.setValue(POWERED, Boolean.valueOf(flag)), 3);
		}
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
	{
		builder.add(WATERLOGGED, POWERED);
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
	protected FluidState getFluidState(BlockState state)
	{
		return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context)
	{
		FluidState fluidstate = context.getLevel().getFluidState(context.getClickedPos());
		return this.defaultBlockState().setValue(WATERLOGGED, Boolean.valueOf(fluidstate.is(Fluids.WATER))).setValue(POWERED, Boolean.valueOf(context.getLevel().hasNeighborSignal(context.getClickedPos())));
	}

	@Override
	protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos)
	{
		return Block.canSupportCenter(level, pos.below(), Direction.UP);
	}

	@Override
	protected boolean hasAnalogOutputSignal(BlockState state)
	{
		return true;
	}

	@Override
	protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos)
	{
		return isActive(state) ? (state.getValue(WATERLOGGED) ? 3 : 15) : 0;
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context)
	{
		return SHAPE;
	}

	@Override
	protected boolean isPathfindable(BlockState state, PathComputationType type)
	{
		return false;
	}

	@Nullable
	@Override
	public PathType getBlockPathType(BlockState state, BlockGetter level, BlockPos pos, @Nullable Mob mob)
	{
		return isActive(state) ? PathType.DAMAGE_FIRE : super.getBlockPathType(state, level, pos, mob);
	}

	@Nullable
	@Override
	public PathType getAdjacentBlockPathType(BlockState state, BlockGetter level, BlockPos pos, @Nullable Mob mob, PathType originalType)
	{
		return isActive(state) ? PathType.DANGER_FIRE : super.getAdjacentBlockPathType(state, level, pos, mob, originalType);
	}

	@Override
	public void stepOn(Level level, BlockPos pos, BlockState state, Entity entity)
	{
		if (isActive(state) && !entity.isSteppingCarefully() && entity instanceof LivingEntity && entity.getY() > pos.getY() + 0.8125D)
		{
			entity.hurt(level.damageSources().hotFloor(), 1.0F);
		}

		super.stepOn(level, pos, state, entity);
	}

	@Override
	public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random)
	{
		if (isActive(state) && !isBlocked(level, pos))
		{
			if (state.getValue(WATERLOGGED))
			{
				if (random.nextFloat() < 0.95F)
				{
					level.addAlwaysVisibleParticle(ParticleTypes.BUBBLE_COLUMN_UP, pos.getX() + 0.5D + (random.nextDouble() - 0.5D) * 0.25D, pos.getY() + 0.925D + random.nextGaussian() * 0.01D, pos.getZ() + 0.5D + (random.nextDouble() - 0.5D) * 0.25D, 0.0D, 0.04D, 0.0D);
				}

				for (int i = 0; i < random.nextInt(2) + 2; i++)
				{
					if (random.nextFloat() < 0.11F)
					{
						level.addParticle(ParticleTypes.WHITE_SMOKE, true, pos.getX() + 0.5D + (random.nextDouble() - 0.5D) * 0.375D, pos.getY() + 0.875D + random.nextDouble() * 0.05D, pos.getZ() + 0.5D + (random.nextDouble() - 0.5D) * 0.375D, 0.0D, 0.0D, 0.0D);
					}
				}
			}
			else
			{
				for (int i = 0; i < random.nextInt(2) + 2; i++)
				{
					if (random.nextFloat() < 0.45F)
					{
						level.addAlwaysVisibleParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, true, pos.getX() + 0.5D + (random.nextDouble() - 0.5D) * 0.25D, pos.getY() + 0.875D + random.nextDouble() * 0.05D, pos.getZ() + 0.5D + (random.nextDouble() - 0.5D) * 0.25D, 0.0D, 0.07D, 0.0D);
					}
				}

				if (random.nextInt(6) == 0)
				{
					level.addParticle(ParticleTypes.LAVA, pos.getX() + 0.5D, pos.getY() + 0.925D, pos.getZ() + 0.5D, random.nextFloat() / 2.0F, 5.0E-5D, random.nextFloat() / 2.0F);
				}
			}
		}
	}

	private static boolean isBlocked(LevelAccessor level, BlockPos pos)
	{
		BlockPos blockpos = pos.above();
		BlockState blockstate = level.getBlockState(blockpos);
		return Block.isFaceFull(blockstate.getCollisionShape(level, blockpos), Direction.DOWN);
	}

	public static boolean isActive(BlockState state)
	{
		return !state.getValue(POWERED);
	}
}