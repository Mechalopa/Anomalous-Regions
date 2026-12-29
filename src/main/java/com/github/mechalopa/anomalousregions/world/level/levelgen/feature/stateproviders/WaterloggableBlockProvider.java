package com.github.mechalopa.anomalousregions.world.level.levelgen.feature.stateproviders;

import java.util.Optional;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.material.Fluids;

public record WaterloggableBlockProvider(Holder<BlockStateProvider> state, Optional<Direction> direction) implements BlockStateProvider
{
	public static final MapCodec<WaterloggableBlockProvider> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
			BlockStateProvider.CODEC.fieldOf("state").forGetter(WaterloggableBlockProvider::state),
			Direction.CODEC.optionalFieldOf("direction").forGetter(WaterloggableBlockProvider::direction)
			).apply(i, WaterloggableBlockProvider::new));

	public WaterloggableBlockProvider(BlockStateProvider state)
	{
		this(Holder.direct(state), Optional.empty());
	}

	@Override
	public MapCodec<WaterloggableBlockProvider> codec()
	{
		return CODEC;
	}

	@Override
	public BlockState getState(LevelAccessor level, RandomSource random, BlockPos pos)
	{
		BlockState newState = this.state().value().getState(level, random, pos);
		
		if (newState.hasProperty(BlockStateProperties.WATERLOGGED))
		{
			newState = newState.setValue(BlockStateProperties.WATERLOGGED, level.getBlockState(pos).getFluidState().isSourceOfType(Fluids.WATER));
		}

		if (newState.hasProperty(BlockStateProperties.AXIS) || newState.hasProperty(BlockStateProperties.FACING) || newState.hasProperty(BlockStateProperties.HORIZONTAL_FACING))
		{
			Direction direction = this.direction().orElseGet(() -> Direction.getRandom(random));
			newState = newState.trySetValue(BlockStateProperties.AXIS, direction.getAxis()).trySetValue(BlockStateProperties.FACING, direction);
			return direction.getAxis().isHorizontal() ? newState.trySetValue(BlockStateProperties.HORIZONTAL_FACING, direction) : newState;
		}
		else
		{
			return newState;
		}
	}
}