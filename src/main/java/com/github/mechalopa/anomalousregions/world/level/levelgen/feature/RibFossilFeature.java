package com.github.mechalopa.anomalousregions.world.level.levelgen.feature;

import com.github.mechalopa.anomalousregions.util.ModUtils;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.IntProviders;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.Feature;

public record RibFossilFeature(
		IntProvider length,
		IntProvider minHeight, IntProvider maxHeight,
		BlockPredicate canPlaceOn, BlockPredicate canReplace, BlockState state,
		float twistiness, float turnFactor) implements Feature
{
	public static final MapCodec<RibFossilFeature> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
			IntProviders.codec(2, 16).fieldOf("length").forGetter(RibFossilFeature::length),
			IntProviders.codec(1, 32).fieldOf("min_height").forGetter(RibFossilFeature::minHeight),
			IntProviders.codec(1, 32).fieldOf("max_height").forGetter(RibFossilFeature::maxHeight),
			BlockPredicate.CODEC.fieldOf("can_place_on").forGetter(RibFossilFeature::canPlaceOn),
			BlockPredicate.CODEC.fieldOf("can_replace").forGetter(RibFossilFeature::canReplace),
			BlockState.CODEC.fieldOf("state").forGetter(RibFossilFeature::state),
			ExtraCodecs.floatRange(0.0F, 16.0F).fieldOf("twistiness").forGetter(RibFossilFeature::twistiness),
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
		final int branchLength = this.length.sample(random) / 2;
//		boolean isPair = random.nextInt(2) == 0;
		Direction direction = Direction.Plane.HORIZONTAL.getRandomDirection(random);
		final float yaw = ((float)(Math.PI / 2) * direction.get2DDataValue()) + ((random.nextFloat() - 0.5F) * (float)(Math.PI * 2 / 5));
		final int maxHeight = this.maxHeight.sample(random);
		final int overhangType = random.nextInt(6);
		Long2ObjectOpenHashMap<RibFossilFeature.PosRecord> posRecordMap = new Long2ObjectOpenHashMap<>(50);

		for (int i = 0; i < 2; i++)
		{
			this.appendBranchColumns(posRecordMap, level, origin, branchLength, yaw + i * (float)Math.PI, random, maxHeight, this.minHeight.sample(random), i % 2 == 0);
		}

		if (random.nextBoolean())
		{
			direction = direction.getOpposite();
		}

		for (RibFossilFeature.PosRecord posRecord : posRecordMap.values().stream().sorted(RibFossilFeature.PosRecord::compareTo).toList())
		{
			this.placeRib(level, origin, posRecord.pos, posRecord.height, direction, overhangType, random);
		}

		return true;
	}

	private void appendBranchColumns(Long2ObjectOpenHashMap<RibFossilFeature.PosRecord> posRecordMap, WorldGenLevel level, BlockPos origin, int branchLength, float yaw, RandomSource random, int maxHeight, int minHeight, boolean isOpposite)
	{
		final int i = Math.max(0, maxHeight - minHeight);
		int heightBonus = 0;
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
			yawAcceleration = (yawAcceleration * 0.5F) + (turnDirection * turnMagnitude * this.twistiness);
			yaw += yawAcceleration * this.turnFactor;
			final int blockX = Mth.floor(cursorX);
			final int blockZ = Mth.floor(cursorZ);

			if ((step == 0 && !isOpposite) || Math.abs(blockX - px) > 1 || Math.abs(blockZ - pz) > 1)
			{
				BlockPos pos = new BlockPos(blockX, previousSurfaceY, blockZ);
				boolean flag = false;

				for (int j = 0; j <= 2; j = (j > 0) ? -j : -j + 1)
				{
					pos = new BlockPos(blockX, previousSurfaceY + j, blockZ);

					if (this.canReplace.test(level, pos) && this.canPlaceOn.test(level, pos.below()))
					{
						if (j < 0)
						{
							heightBonus += random.nextInt(-j + 1);
						}
						else if (j > 0)
						{
							heightBonus -= random.nextInt(j + 1);
						}

						flag = true;
						break;
					}
		        }

				if (flag)
				{
					final long columnIndex = ChunkPos.pack(blockX, blockZ);

					if (!posRecordMap.containsKey(columnIndex))
					{
						final float progress = (float)step / branchLength;
						final int height = Math.max(1, Math.max(minHeight, Mth.floor(i * (1.0F - progress * progress))) + heightBonus);
						posRecordMap.put(columnIndex, new PosRecord(pos, height));
					}

					px = blockX;
					pz = blockZ;
					previousSurfaceY = pos.getY();
				}
				else
				{
					return;
				}
			}
		}
	}

	private void placeRib(WorldGenLevel level, BlockPos origin, BlockPos pos, int height, Direction direction, int overhangType, RandomSource random)
	{
		BlockPos.MutableBlockPos mutablePos = pos.mutable();
		int i = height;
		int overhang = 0;

		switch (overhangType)
		{
		case 0:
		case 3:
			overhang = 1;
			break;
		case 2:
		case 4:
			overhang = 3;
			break;
		case 1:
		case 5:
		default:
			overhang = 2;
		}

		while (i > 0)
		{

			if (i == 1 && height >= 2 && overhang > 0)
			{
				int j = overhang;

				while (j > 0)
				{
					mutablePos.move(direction);

					if (!this.setBlock(level, origin, mutablePos, this.state(), direction.getAxis(), true))
					{
						return;
					}

					j--;
				}
			}
			else
			{
				if (overhangType >= 3 && i == 3 && ((height >= 8 && overhang > 1) || (height == 7 && (overhang == 1 || overhang > 2))) && this.setBlock(level, origin, mutablePos.immutable().relative(direction), this.state(), Axis.Y, true))
				{
					mutablePos.move(direction);
				}
				else if (!this.setBlock(level, origin, mutablePos, this.state(), Axis.Y, i == height - 1))
				{
					return;
				}
			}

			mutablePos.move(Direction.UP);
			i--;
		}
	}

	private boolean setBlock(WorldGenLevel level, BlockPos origin, BlockPos pos, BlockState state, Direction.Axis axis, boolean flag)
	{
		if (ModUtils.canPlace(origin, pos) && this.canReplace().test(level, pos))
		{
			if (flag)
			{
				for (Direction direction : Direction.values())
				{
					if (direction.getAxis() != axis && state.is(level.getBlockState(pos.relative(direction)).getBlock()))
					{
						return false;
					}
				}
			}

			this.setBlock(level, pos, state.trySetValue(BlockStateProperties.AXIS, axis));
			return true;
		}

		return false;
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