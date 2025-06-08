package com.github.mechalopa.strangebiomez.world.level.block;

import com.github.mechalopa.strangebiomez.ModConfigs;
import com.github.mechalopa.strangebiomez.registry.ModBlocks;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.common.IShearable;

public class GlowcapBlock extends ModMushroomBlock implements BonemealableBlock, IShearable
{
	protected static final VoxelShape SHAPE = Block.box(4.0D, 0.0D, 4.0D, 12.0D, 9.0D, 12.0D);

	public GlowcapBlock(BlockBehaviour.Properties properties)
	{
		super(properties);
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context)
	{
		return SHAPE;
	}

	@Override
	public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state)
	{
		return true;
	}

	@Override
	public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state)
	{
		return true;
	}

	@Override
	public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state)
	{
		if (random.nextDouble() < ModConfigs.cachedServer.GLOWCAP_GROW_CHANCE)
		{
			TallMushroomBlock tallglowcapblock = (TallMushroomBlock)(state.is(ModBlocks.MAGICAL_GLOWCAP.get()) ? ModBlocks.TALL_MAGICAL_GLOWCAP.get() : state.is(ModBlocks.SPIRITUAL_GLOWCAP.get()) ? ModBlocks.TALL_SPIRITUAL_GLOWCAP.get() : ModBlocks.TALL_GLOWCAP.get());

			if (tallglowcapblock.defaultBlockState().canSurvive(level, pos) && level.isEmptyBlock(pos.above()))
			{
				TallMushroomBlock.placeAt(level, tallglowcapblock.defaultBlockState(), pos, 2);
			}
		}
	}
}