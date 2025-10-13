package com.github.mechalopa.strangebiomez.world.level.block;

import com.github.mechalopa.strangebiomez.util.ModTags;
import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FaceAttachedHorizontalDirectionalBlock;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.PowderSnowBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.pathfinder.PathComputationType;

public class BuriedBoneBlock extends FaceAttachedHorizontalDirectionalBlock
{
	public static final MapCodec<BuriedBoneBlock> CODEC = simpleCodec(BuriedBoneBlock::new);
//	private static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

	public BuriedBoneBlock(BlockBehaviour.Properties properties)
	{
		super(properties);
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(FACE, AttachFace.WALL));
	}

	@Override
	public MapCodec<BuriedBoneBlock> codec()
	{
		return CODEC;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
	{
		builder.add(FACING, FACE);
	}

	@Override
	protected BlockState updateShape(BlockState state, Direction facing, BlockState facingState, LevelAccessor level, BlockPos currentPos, BlockPos facingPos)
	{
		return !state.canSurvive(level, currentPos) ? Blocks.AIR.defaultBlockState() : super.updateShape(state, facing, facingState, level, currentPos, facingPos);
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
		return state.is(ModTags.BlockTags.BURIED_BONE_MAY_PLACE_ON) && (state.getBlock() instanceof PowderSnowBlock || state.getBlock() instanceof FarmBlock || Block.canSupportCenter(level, blockpos, direction.getOpposite()));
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