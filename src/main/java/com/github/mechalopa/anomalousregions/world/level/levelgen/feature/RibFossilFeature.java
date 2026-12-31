package com.github.mechalopa.anomalousregions.world.level.levelgen.feature;

import com.github.mechalopa.anomalousregions.util.ModUtils;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.IntProviders;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.Feature;

public record RibFossilFeature(
		int maxWidth, IntProvider length, BlockPredicate canPlaceOn, BlockPredicate canReplace, BlockState state,
		float twistiness,
		float tapering,
		float turnFactor) implements Feature
{
	public static final MapCodec<RibFossilFeature> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
			ExtraCodecs.intRange(2, 8).fieldOf("max_width").forGetter(RibFossilFeature::maxWidth),
			IntProviders.codec(4, 24).fieldOf("length").forGetter(RibFossilFeature::length),
			BlockPredicate.CODEC.fieldOf("can_place_on").forGetter(RibFossilFeature::canPlaceOn),
			BlockPredicate.CODEC.fieldOf("can_replace").forGetter(RibFossilFeature::canReplace),
			BlockState.CODEC.fieldOf("state").forGetter(RibFossilFeature::state),
			ExtraCodecs.floatRange(0.0F, 16.0F).fieldOf("twistiness").forGetter(RibFossilFeature::twistiness),
			ExtraCodecs.floatRange(0.0F, 1.0F).fieldOf("tapering").forGetter(RibFossilFeature::tapering),
			ExtraCodecs.floatRange(0.0F, 1.0F).fieldOf("turn_factor").forGetter(RibFossilFeature::turnFactor)
			).apply(i, RibFossilFeature::new));

	@Override
	public MapCodec<RibFossilFeature> codec()
	{
		return CODEC;
	}

	@Override
	public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin)
	{
		int branchLength = this.length.sample(random) / 2;
//		boolean isHarf = random.nextInt(2) == 0;
//		boolean isPair = random.nextInt(2) == 0;
		Direction direction = Direction.Plane.HORIZONTAL.getRandomDirection(random);
		Direction ribBoneDirection = random.nextBoolean() ? direction.getClockWise() : direction.getCounterClockWise();
		float yaw = ((float)((direction.get2DDataValue() - 1) * 2) + random.nextFloat() - 0.5F) * (float)(Math.PI / 4);

		Long2ObjectOpenHashMap<RibFossilFeature.PosRecord> posRecordMap = new Long2ObjectOpenHashMap<>(50);

		for (int i = 0; i < 2; i++)
		{
			this.appendBranchColumns(posRecordMap, level, origin, branchLength, yaw + i * (float)Math.PI, random, i % 2 == 0);
		}

		for (RibFossilFeature.PosRecord posRecord : posRecordMap.values().stream().sorted(RibFossilFeature.PosRecord::compareTo).toList())
		{
			this.placeRib(level, origin, posRecord.pos, posRecord.height, ribBoneDirection, random);
		}

		return true;
	}

	private void appendBranchColumns(Long2ObjectOpenHashMap<RibFossilFeature.PosRecord> posRecordMap, WorldGenLevel level, BlockPos origin, int branchLength, float yaw, RandomSource random, boolean isOpposite)
	{
		double cursorX = origin.getX();
		double cursorZ = origin.getZ();
		int previousSurfaceY = origin.getY();
		float yawAcceleration = 0.0F;
		int px = isOpposite ? Mth.floor(cursorX - Math.cos(yaw)) : origin.getX();
		int pz = isOpposite ? Mth.floor(cursorZ - Math.sin(yaw)) : origin.getZ();

		for (int step = 0; step < branchLength; step++)
		{
			cursorX += Math.cos(yaw);
			cursorZ += Math.sin(yaw);
			float turnDirection = (float)random.nextGaussian();
			float turnMagnitude = random.nextFloat();
			float var35 = yawAcceleration * 0.5F;
			yawAcceleration = var35 + turnDirection * turnMagnitude * this.twistiness;
			yaw += yawAcceleration * this.turnFactor;
			int blockX = Mth.floor(cursorX);
			int blockZ = Mth.floor(cursorZ);

			if ((step == 0 && !isOpposite) || Math.abs(blockX - px) > 1 || Math.abs(blockZ - pz) > 1)
			{
				float progress = (float)step / branchLength;
				long columnIndex = ChunkPos.pack(blockX, blockZ);
				
				if (!posRecordMap.containsKey(columnIndex))
				{
					posRecordMap.put(columnIndex, new PosRecord(new BlockPos(blockX, previousSurfaceY, blockZ), Math.max(2, Mth.floor(7.0F * (1.0F - progress * progress)))));
				}

				px = blockX;
				pz = blockZ;
			}
		}
	}

	private void placeRib(WorldGenLevel level, BlockPos origin, BlockPos pos, int height, Direction ribBoneDirection, RandomSource random)
	{
		BlockPos.MutableBlockPos mutablePos = pos.mutable();
		int i = height;

		while (i > 0)
		{
			mutablePos.move(Direction.UP);

			if (i <= 3 && random.nextInt(i + 1) == 0)
			{
				mutablePos.move(ribBoneDirection);
			}
			
			if (ModUtils.canPlace(origin, mutablePos))
			{
				if (this.canReplace().test(level, mutablePos))
				{
					this.setBlock(level, mutablePos, this.state());
				}
			}

			i--;
		}
	}

	private record PosRecord(BlockPos pos, int height) implements Comparable<RibFossilFeature.PosRecord>
	{
		@Override
		public int compareTo(RibFossilFeature.PosRecord other)
		{
			int xDiff = this.pos.getX() - other.pos.getX();
			return xDiff == 0 ? this.pos.getZ() - other.pos.getZ() : xDiff;
		}
	}
}