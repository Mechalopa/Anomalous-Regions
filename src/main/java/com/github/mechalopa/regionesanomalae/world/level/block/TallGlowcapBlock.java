package com.github.mechalopa.regionesanomalae.world.level.block;

import com.github.mechalopa.regionesanomalae.ModConfigs;
import com.github.mechalopa.regionesanomalae.registry.ModBlocks;
import com.github.mechalopa.regionesanomalae.util.ModUtils;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.neoforged.neoforge.common.IShearable;

public class TallGlowcapBlock extends TallMushroomBlock implements BonemealableBlock, IShearable
{
	public TallGlowcapBlock(BlockBehaviour.Properties properties)
	{
		super(properties);
	}

	@Override
	public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state)
	{
		return ModConfigs.cachedServer.TALL_GLOWCAP_SPREAD_CHANCE > 0.0D && ModUtils.hasSpreadableNeighbourPos(level, state.getValue(HALF) == DoubleBlockHalf.UPPER ? pos.below() : pos, this.getGlowcap(state).defaultBlockState());
	}

	@Override
	public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state)
	{
		return level.getRandom().nextFloat() < ModConfigs.cachedServer.TALL_GLOWCAP_SPREAD_CHANCE;
	}

	@Override
	public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state)
	{
		Block glowcapblock = this.getGlowcap(state);
		ModUtils.findSpreadableNeighbourPos(level, random, state.getValue(HALF) == DoubleBlockHalf.UPPER ? pos.below() : pos, glowcapblock.defaultBlockState()).ifPresent(pos1 -> level.setBlockAndUpdate(pos1, glowcapblock.defaultBlockState()));
	}

	protected Block getGlowcap(BlockState state)
	{
		return state.is(ModBlocks.TALL_PINK_GLOWCAP.get()) ? ModBlocks.PINK_GLOWCAP.get() : state.is(ModBlocks.TALL_SKYBLUE_GLOWCAP.get()) ? ModBlocks.SKYBLUE_GLOWCAP.get() : ModBlocks.LIME_GLOWCAP.get();
	}
}