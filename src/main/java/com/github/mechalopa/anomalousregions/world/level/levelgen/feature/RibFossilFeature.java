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

public record RibFossilFeature(BlockPredicate canPlaceOn, BlockPredicate canReplace, IntProvider length, IntProvider maxHeight, IntProvider minHeight, IntProvider overhangLength, BlockState state, float turnFactor) implements Feature
{
	public static final MapCodec<RibFossilFeature> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
			BlockPredicate.CODEC.fieldOf("can_place_on").forGetter(RibFossilFeature::canPlaceOn),
			BlockPredicate.CODEC.fieldOf("can_replace").forGetter(RibFossilFeature::canReplace),
			IntProviders.codec(2, 16).fieldOf("length").forGetter(RibFossilFeature::length),
			IntProviders.codec(1, 32).fieldOf("max_height").forGetter(RibFossilFeature::maxHeight),
			IntProviders.codec(1, 32).fieldOf("min_height").forGetter(RibFossilFeature::minHeight),
			IntProviders.codec(0, 4).fieldOf("overhang_length").forGetter(RibFossilFeature::overhangLength),
			BlockState.CODEC.fieldOf("state").forGetter(RibFossilFeature::state),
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
		final int branchLength = this.length().sample(random) / 2;
//		boolean isPair = random.nextInt(2) == 0;
		Direction direction = Direction.Plane.HORIZONTAL.getRandomDirection(random);
		final float yaw = ((float)(Math.PI / 2) * direction.get2DDataValue()) + ((random.nextFloat() - 0.5F) * (float)(Math.PI * 2 / 5));
		final int maxHeight = this.maxHeight().sample(random);
		final int overhang = this.overhangLength().sample(random);
		final boolean hasUpperBend = random.nextBoolean();
		final int overhangTrim = random.nextInt(3);
		Long2ObjectOpenHashMap<RibFossilFeature.PosRecord> posRecordMap = new Long2ObjectOpenHashMap<>(16);

		for (int i = 0; i < 2; i++)
		{
			this.appendBranch(posRecordMap, level, origin, branchLength, yaw + i * (float)Math.PI, random, maxHeight, this.minHeight().sample(random), i % 2 == 0);
		}

		if (random.nextBoolean())
		{
			direction = direction.getOpposite();
		}

		for (RibFossilFeature.PosRecord posRecord : posRecordMap.values().stream().sorted(RibFossilFeature.PosRecord::compareTo).toList())
		{
			this.placeRib(level, origin, posRecord.pos(), posRecord.height(), direction, overhang, random, hasUpperBend, overhangTrim);
		}

		return true;
	}

	private void appendBranch(Long2ObjectOpenHashMap<RibFossilFeature.PosRecord> posRecordMap, WorldGenLevel level, BlockPos origin, int branchLength, float yaw, RandomSource random, int maxHeight, int minHeight, boolean isOpposite)
	{
		final int heightRange = Math.max(0, maxHeight - minHeight);
		int heightBonus = 0;
		double cursorX = origin.getX();
		double cursorZ = origin.getZ();
		int previousSurfaceY = origin.getY();
		float yawVelocity = 0.0F;
		int lastX = isOpposite ? Mth.floor(cursorX - Math.cos(yaw)) : origin.getX();
		int lastZ = isOpposite ? Mth.floor(cursorZ - Math.sin(yaw)) : origin.getZ();

		for (int step = 0; step < branchLength; step++)
		{
			cursorX += Math.cos(yaw);
			cursorZ += Math.sin(yaw);
			yawVelocity = yawVelocity * 0.5F + (float)random.nextGaussian() * random.nextFloat() * this.turnFactor();
			yaw += yawVelocity;
			final int blockX = Mth.floor(cursorX);
			final int blockZ = Mth.floor(cursorZ);

			if ((step == 0 && !isOpposite) || Math.abs(blockX - lastX) > 1 || Math.abs(blockZ - lastZ) > 1)
			{
				BlockPos pos = new BlockPos(blockX, previousSurfaceY, blockZ);
				boolean isPlaceable = false;

				for (int yOffset = 0; yOffset <= 2; yOffset = (yOffset > 0) ? -yOffset : -yOffset + 1)
				{
					pos = pos.above(yOffset);

					if (this.canReplace().test(level, pos) && this.canPlaceOn().test(level, pos.below()))
					{
						if (yOffset < 0)
						{
							heightBonus += random.nextInt(-yOffset + 1);
						}
						else if (yOffset > 0)
						{
							heightBonus -= random.nextInt(yOffset + 1);
						}

						isPlaceable = true;
						break;
					}
		        }

				if (isPlaceable)
				{
					final long columnIndex = ChunkPos.pack(blockX, blockZ);

					if (!posRecordMap.containsKey(columnIndex))
					{
						final float progress = (float)step / branchLength;
						final int height = minHeight + Mth.floor(heightRange * (1.0F - progress * progress)) + heightBonus;

						if (height < 1)
						{
							return;
						}

						posRecordMap.put(columnIndex, new PosRecord(pos, height));
					}

					lastX = blockX;
					lastZ = blockZ;
					previousSurfaceY = pos.getY();
				}
				else
				{
					return;
				}
			}
		}
	}

	private void placeRib(WorldGenLevel level, BlockPos origin, BlockPos pos, int height, Direction direction, int overhang, RandomSource random, boolean hasUpperBend, int overhangTrim)
	{
		BlockPos.MutableBlockPos mutablePos = pos.mutable();
		int remainingHeight = height;

		if (height <= 1)
		{
			overhang = 0;
		}
		else if (overhangTrim > 0)
		{
			overhang = Math.min(overhang, Math.max(1, height - overhangTrim));
		}

		while (remainingHeight > 0)
		{
			if (remainingHeight == 1 && overhang > 0)
			{
				int remainingOverhang = overhang;

				while (remainingOverhang > 0)
				{
					mutablePos.move(direction);

					if (!this.trySetBlock(level, origin, mutablePos, direction.getAxis()))
					{
						return;
					}

					remainingOverhang--;
				}
			}
			else
			{
				if (hasUpperBend && remainingHeight == 3 && ((height >= 8 && overhang > 1) || (height == 7 && (overhang == 1 || overhang > 2))) && this.trySetBlock(level, origin, mutablePos.relative(direction), Axis.Y))
				{
					mutablePos.move(direction);
				}
				else if (!this.trySetBlock(level, origin, mutablePos, Axis.Y))
				{
					return;
				}
			}

			mutablePos.move(Direction.UP);
			remainingHeight--;
		}
	}

	private boolean trySetBlock(WorldGenLevel level, BlockPos origin, BlockPos pos, Direction.Axis axis)
	{
		if (ModUtils.canPlace(origin, pos) && this.canReplace().test(level, pos))
		{
			for (Direction direction : Direction.values())
			{
				if (direction.getAxis() != axis && this.state().is(level.getBlockState(pos.relative(direction)).getBlock()))
				{
					return false;
				}
			}

			this.setBlock(level, pos, this.state().trySetValue(BlockStateProperties.AXIS, axis));
			return true;
		}

		return false;
	}

	private record PosRecord(BlockPos pos, int height) implements Comparable<RibFossilFeature.PosRecord>
	{
		@Override
		public int compareTo(RibFossilFeature.PosRecord other)
		{
			int xDiff = this.pos().getX() - other.pos().getX();
			return xDiff == 0 ? this.pos().getZ() - other.pos().getZ() : xDiff;
		}
	}
}