package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature;

import java.util.List;
import java.util.Optional;

import com.github.mechalopa.regionesanomalae.util.ModTags;
import com.github.mechalopa.regionesanomalae.util.ModUtils;
import com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations.DeadCoralConfiguration;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.BaseCoralWallFanBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public class DeadCoralFeature extends Feature<DeadCoralConfiguration>
{
	public DeadCoralFeature(Codec<DeadCoralConfiguration> codec)
	{
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<DeadCoralConfiguration> context)
	{
		DeadCoralConfiguration config = context.config();
		BlockPos blockpos = context.origin();
		WorldGenLevel worldgenlevel = context.level();
		RandomSource random = context.random();
		int i = blockpos.getY();
		int j = i + config.diskHalfHeight();
		int k = i - config.diskHalfHeight() - 1;
		int l = config.diskRadius().sample(random);
		Optional<Block> optional = this.getRandomDeadCoralBlock(random);

		if(!optional.isEmpty())
		{
			BlockState blockstate = optional.get().defaultBlockState();
			boolean flag = false;
			BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();

			for (BlockPos blockpos1 : BlockPos.betweenClosed(blockpos.offset(-l, 0, -l), blockpos.offset(l, 0, l)))
			{
				int i1 = blockpos1.getX() - blockpos.getX();
				int j1 = blockpos1.getZ() - blockpos.getZ();

				if (i1 * i1 + j1 * j1 <= l * l)
				{
					flag |= this.placeColumn(config, worldgenlevel, random, j, k, blockpos$mutableblockpos.set(blockpos1), blockstate);
				}
			}

			boolean flag1 = false;

			if (random.nextFloat() < config.treeChance())
			{
				Optional<Block> optional1 = this.getRandomDeadCoralBlock(random);
				flag1 = optional1.isEmpty() ? false : this.placeTree(config, worldgenlevel, random, blockpos, optional1.get().defaultBlockState());
			}

			return flag || flag1;
		}
		else
		{
			return false;
		}
	}

	private boolean placeColumn(DeadCoralConfiguration config, WorldGenLevel level, RandomSource random, int maxY, int minY, BlockPos.MutableBlockPos pos, BlockState state)
	{
		boolean flag = false;

		for (int i = maxY; i > minY; i--)
		{
			pos.setY(i);

			if (random.nextFloat() < config.chanceOfPlaceDeadCoralBlock() && config.diskTarget().test(level, pos))
			{
				boolean flag1 = level.setBlock(pos, state, 2);
				this.markAboveForPostProcessing(level, pos);
				flag = true;
				BlockPos blockpos = pos.above();

				if (flag1 && ModUtils.isEmptyOrWater(level, blockpos) && random.nextFloat() < config.chanceOfDeadCoralOnDisk())
				{
					this.placeRandomDeadCoral(level, random, blockpos);
				}
			}
		}

		return flag;
	}

	private boolean placeTree(DeadCoralConfiguration config, LevelAccessor level, RandomSource random, BlockPos pos, BlockState state)
	{
		BlockPos.MutableBlockPos blockpos$mutableblockpos = pos.mutable();
		int i = random.nextInt(3) + 1;

		for (int j = 0; j < i; j++)
		{
			if (!this.placeCoralBlock(config, level, random, blockpos$mutableblockpos, state))
			{
				return true;
			}

			blockpos$mutableblockpos.move(Direction.UP);
		}

		BlockPos blockpos = blockpos$mutableblockpos.immutable();
		int k = random.nextInt(3) + 2;
		List<Direction> list = Direction.Plane.HORIZONTAL.shuffledCopy(random);

		for (Direction direction : list.subList(0, k))
		{
			blockpos$mutableblockpos.set(blockpos);
			blockpos$mutableblockpos.move(direction);
			int l = random.nextInt(5) + 2;
			int i1 = 0;

			for (int j1 = 0; j1 < l && this.placeCoralBlock(config, level, random, blockpos$mutableblockpos, state); j1++)
			{
				i1++;
				blockpos$mutableblockpos.move(Direction.UP);

				if (j1 == 0 || i1 >= 2 && random.nextFloat() < 0.25F)
				{
					blockpos$mutableblockpos.move(direction);
					i1 = 0;
				}
			}
		}

		return true;
	}

	private boolean placeCoralBlock(DeadCoralConfiguration config, LevelAccessor level, RandomSource random, BlockPos pos, BlockState state)
	{
		BlockPos blockpos = pos.above();
		BlockState blockstate = level.getBlockState(pos);

		if ((ModUtils.isEmptyOrWater(level, pos) || blockstate.is(ModTags.BlockTags.GENERATABLE_DEAD_CORALS)) && ModUtils.isEmptyOrWater(level, blockpos))
		{
			level.setBlock(pos, state, 3);

			if (random.nextFloat() < config.chanceOfDeadCoralOnTree())
			{
				this.placeRandomDeadCoral(level, random, blockpos);
			}

			for (Direction direction : Direction.Plane.HORIZONTAL)
			{
				if (random.nextFloat() < config.chanceOfDeadWallCoralOnTree())
				{
					BlockPos blockpos1 = pos.relative(direction);

					if (ModUtils.isEmptyOrWater(level, blockpos1))
					{
						this.placeRandomDeadWallCoral(level, random, blockpos1, direction);
					}
				}
			}

			return true;
		}
		else
		{
			return false;
		}
	}

	private Optional<Block> getRandomDeadCoralBlock(RandomSource random)
	{
		return BuiltInRegistries.BLOCK.getRandomElementOf(ModTags.BlockTags.GENERATABLE_DEAD_CORAL_BLOCKS, random).map(Holder::value);
	}

	private void placeRandomDeadCoral(LevelAccessor level, RandomSource random, BlockPos pos)
	{
		BuiltInRegistries.BLOCK.getRandomElementOf(ModTags.BlockTags.GENERATABLE_DEAD_CORALS, random).map(Holder::value).ifPresent(p -> {
			BlockState blockstate = p.defaultBlockState();

			if (blockstate.hasProperty(BlockStateProperties.WATERLOGGED) && !level.getBlockState(pos).is(Blocks.WATER))
			{
				blockstate = blockstate.setValue(BlockStateProperties.WATERLOGGED, Boolean.valueOf(false));
			}

			level.setBlock(pos, blockstate, 2);
		});
	}

	private void placeRandomDeadWallCoral(LevelAccessor level, RandomSource random, BlockPos pos, Direction direction)
	{
		BuiltInRegistries.BLOCK.getRandomElementOf(ModTags.BlockTags.GENERATABLE_DEAD_WALL_CORALS, random).map(Holder::value).ifPresent(p -> {
			BlockState blockstate = p.defaultBlockState();

			if (blockstate.hasProperty(BlockStateProperties.WATERLOGGED) && !level.getBlockState(pos).is(Blocks.WATER))
			{
				blockstate = blockstate.setValue(BlockStateProperties.WATERLOGGED, Boolean.valueOf(false));
			}

			if (blockstate.hasProperty(BaseCoralWallFanBlock.FACING))
			{
				blockstate = blockstate.setValue(BaseCoralWallFanBlock.FACING, direction);
			}

			level.setBlock(pos, blockstate, 2);
		});
	}
}