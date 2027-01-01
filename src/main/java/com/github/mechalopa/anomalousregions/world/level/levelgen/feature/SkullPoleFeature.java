package com.github.mechalopa.anomalousregions.world.level.levelgen.feature;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.IntProviders;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.material.Fluids;

public record SkullPoleFeature(float chanceOfSkull, BlockState fence, IntProvider maxBranchDepth, int maxHorizontalSpread, BlockPredicate openSpacePredicate, Holder<PlacedFeature> skullFeature, Holder<PlacedFeature> torchFeature) implements Feature
{
	public static final MapCodec<SkullPoleFeature> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
			ExtraCodecs.floatRange(0.0F, 1.0F).fieldOf("chance_of_skull").forGetter(SkullPoleFeature::chanceOfSkull),
			BlockState.CODEC.fieldOf("fence").forGetter(SkullPoleFeature::fence),
			IntProviders.codec(1, 32).fieldOf("max_branch_depth").forGetter(SkullPoleFeature::maxBranchDepth),
			ExtraCodecs.NON_NEGATIVE_INT.fieldOf("max_horizontal_spread").forGetter(SkullPoleFeature::maxHorizontalSpread),
			BlockPredicate.CODEC.fieldOf("open_space_predicate").forGetter(SkullPoleFeature::openSpacePredicate),
			PlacedFeature.CODEC.fieldOf("skull_feature").forGetter(SkullPoleFeature::skullFeature),
			PlacedFeature.CODEC.fieldOf("torch_feature").forGetter(SkullPoleFeature::torchFeature)
			).apply(i, SkullPoleFeature::new));

	@Override
	public MapCodec<SkullPoleFeature> codec()
	{
		return CODEC;
	}

	@Override
	public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin)
	{
		final Block fenceBlock = this.fence().getBlock();

		if (fenceBlock != null && fenceBlock instanceof FenceBlock)
		{
			if (this.hasOpenSides(level, origin, null))
			{
				this.placeFence(level, origin, (FenceBlock)fenceBlock);
			}

			this.generatePoleRecursive(level, chunkGenerator, random, (FenceBlock)fenceBlock, origin, origin, this.maxBranchDepth().sample(random), 0);
			return true;
		}
		else
		{
			return false;
		}
	}

	private void generatePoleRecursive(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, @Nonnull FenceBlock fenceBlock, BlockPos current, BlockPos startPos, int maxBranchDepth, int depth)
	{
		int height = random.nextInt(2) + 1;

		if (depth == 0)
		{
			height += random.nextInt(2);
		}

		for (int yOffset = 1; yOffset <= height; yOffset++)
		{
			BlockPos polePos = current.above(yOffset);

			if (!this.hasOpenSides(level, polePos, null))
			{
				this.placeSkullOrTorch(level, chunkGenerator, random, polePos);
				return;
			}

			this.placeFence(level, polePos, fenceBlock);
			this.placeFence(level, polePos.below(), fenceBlock);
		}

		boolean placedBranch = false;

		if (depth < maxBranchDepth - 1)
		{
			int stems = random.nextInt(3) + 1;

			for (int i = 0; i < stems; i++)
			{
				Direction direction = Direction.Plane.HORIZONTAL.getRandomDirection(random);
				BlockPos branchPos = current.above(height).relative(direction);

				if (Math.abs(branchPos.getX() - startPos.getX()) < this.maxHorizontalSpread() && Math.abs(branchPos.getZ() - startPos.getZ()) < this.maxHorizontalSpread() && level.isEmptyBlock(branchPos) && level.isEmptyBlock(branchPos.below()) && this.hasOpenSides(level, branchPos, direction.getOpposite()))
				{
					placedBranch = true;
					this.placeFence(level, branchPos, fenceBlock);
					this.placeFence(level, branchPos.relative(direction.getOpposite()), fenceBlock);
					this.generatePoleRecursive(level, chunkGenerator, random, fenceBlock, branchPos, startPos, maxBranchDepth, depth + 1);
				}
			}

			if (placedBranch && random.nextInt(4) == 0)
			{
				this.placeSkullOrTorch(level, chunkGenerator, random, current.above(height + 1));
			}
		}

		if (!placedBranch)
		{
			BlockPos tipPos = current.above(height);

			if (random.nextInt(3) != 0 && this.hasOpenSides(level, tipPos, null))
			{
				this.placeFence(level, tipPos, fenceBlock);
				this.placeSkullOrTorch(level, chunkGenerator, random, tipPos.above());
			}
			else
			{
				this.placeSkullOrTorch(level, chunkGenerator, random, tipPos);
			}
		}
	}

	private boolean hasOpenSides(LevelAccessor level, BlockPos pos, @Nullable Direction excludingSide)
	{
		for (Direction direction : Direction.Plane.HORIZONTAL)
		{
			if (direction != excludingSide && !this.isOpenSpace(level, pos.relative(direction)))
			{
				return false;
			}
		}

		return true;
	}

	private boolean isOpenSpace(LevelAccessor level, BlockPos pos)
	{
		return this.openSpacePredicate().test(level, pos);
	}

	private void placeFence(WorldGenLevel level, BlockPos pos, @Nonnull FenceBlock fenceBlock)
	{
		BlockState fenceBlockState = this.fence();
		BlockPos north = pos.north();
		BlockPos east = pos.east();
		BlockPos south = pos.south();
		BlockPos west = pos.west();
		BlockState northState = level.getBlockState(north);
		BlockState eastState = level.getBlockState(east);
		BlockState southState = level.getBlockState(south);
		BlockState westState = level.getBlockState(west);
		fenceBlockState = fenceBlockState
				.setValue(BlockStateProperties.NORTH, Boolean.valueOf(fenceBlock.connectsTo(northState, northState.isFaceSturdy(level, north, Direction.SOUTH), Direction.SOUTH)))
				.setValue(BlockStateProperties.EAST, Boolean.valueOf(fenceBlock.connectsTo(eastState, eastState.isFaceSturdy(level, east, Direction.WEST), Direction.WEST)))
				.setValue(BlockStateProperties.SOUTH, Boolean.valueOf(fenceBlock.connectsTo(southState, southState.isFaceSturdy(level, south, Direction.NORTH), Direction.NORTH)))
				.setValue(BlockStateProperties.WEST, Boolean.valueOf(fenceBlock.connectsTo(westState, westState.isFaceSturdy(level, west, Direction.EAST), Direction.EAST)));

		if (fenceBlockState.hasProperty(BlockStateProperties.WATERLOGGED))
		{
			fenceBlockState = fenceBlockState.setValue(BlockStateProperties.WATERLOGGED, level.getBlockState(pos).getFluidState().isSourceOfType(Fluids.WATER));
		}

		level.setBlock(pos, fenceBlockState, 2);
	}

	private void placeSkullOrTorch(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos pos)
	{
		if (random.nextFloat() < this.chanceOfSkull())
		{
			if (!this.isOpenSpace(level, pos.below()))
			{
				this.skullFeature().value().place(level, chunkGenerator, random, pos);
			}
		}
		else
		{
			this.torchFeature().value().place(level, chunkGenerator, random, pos);
		}
	}
}