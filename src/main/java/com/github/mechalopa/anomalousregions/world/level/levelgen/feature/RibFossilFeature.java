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
			IntProviders.codec(1, 64).fieldOf("max_height").forGetter(RibFossilFeature::maxHeight),
			IntProviders.codec(1, 64).fieldOf("min_height").forGetter(RibFossilFeature::minHeight),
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
		final boolean isPair = true;//random.nextInt(2) == 0;
		final int branchLength = this.length().sample(random) / 2;
		Direction direction = Direction.Plane.HORIZONTAL.getRandomDirection(random);
		final float yaw = ((float)(Math.PI / 2) * direction.get2DDataValue()) + ((random.nextFloat() - 0.5F) * (float)(Math.PI * 5 / 9));
		final int maxHeight = this.maxHeight().sample(random);
		final int maxOverhangLength = this.overhangLength().sample(random);
		final boolean hasUpperBend = random.nextBoolean();
		final int overhangTrim = random.nextInt(3);
		Long2ObjectOpenHashMap<RibFossilFeature.Rib> ribMap = new Long2ObjectOpenHashMap<>(32);

		if (isPair)
		{
			final double d1 = (random.nextGaussian() + 0.5D) * 0.5D;
			final double d2 = (random.nextGaussian() + 0.5D) * 0.5D;

			for (int i = 0; i < 4; i++)
			{
				final Direction direction1 = (i & 2) == 0 ? direction : direction.getOpposite();
				final double d0 = maxOverhangLength + 1.5D;
				final double originX = origin.getX() + (direction1.getStepX() * d0) + d1;
				final double originZ = origin.getZ() + (direction1.getStepZ() * d0) + d2;
				this.appendBranch(ribMap, level, random, originX, originZ, origin.getY(), branchLength, yaw + (i % 2) * (float)Math.PI, maxHeight, this.minHeight().sample(random), direction1.getOpposite(), i % 2 == 0);
			}
		}
		else
		{
			if (random.nextBoolean())
			{
				direction = direction.getOpposite();
			}

			for (int i = 0; i < 2; i++)
			{
				this.appendBranch(ribMap, level, random, origin, branchLength, yaw + i * (float)Math.PI, maxHeight, this.minHeight().sample(random), direction, i % 2 == 0);
			}
		}

		for (RibFossilFeature.Rib rib : ribMap.values().stream().sorted(RibFossilFeature.Rib::compareTo).toList())
		{
			this.placeRib(level, random, origin, rib.pos(), rib.height(), maxOverhangLength, rib.direction(), overhangTrim, hasUpperBend);
		}

		return true;
	}

	private void appendBranch(Long2ObjectOpenHashMap<RibFossilFeature.Rib> posRecordMap, WorldGenLevel level, RandomSource random, BlockPos origin, int branchLength, float yaw, int maxHeight, int minHeight, Direction ribDirection, boolean isOpposite)
	{
		this.appendBranch(posRecordMap, level, random, origin.getX(), origin.getZ(), origin.getY(), branchLength, yaw, maxHeight, minHeight, ribDirection, isOpposite);
	}

	private void appendBranch(Long2ObjectOpenHashMap<RibFossilFeature.Rib> posRecordMap, WorldGenLevel level, RandomSource random, double originX, double originZ, int originY, int branchLength, float yaw, int maxHeight, int minHeight, Direction ribDirection, boolean isOpposite)
	{
		final int heightRange = Math.max(0, maxHeight - minHeight);
		int heightBonus = 0;
		double cursorX = originX;
		double cursorZ = originZ;
		int previousSurfaceY = originY;
		float yawVelocity = 0.0F;
		int lastX = isOpposite ? Mth.floor(cursorX - Math.cos(yaw)) : Mth.floor(cursorX);
		int lastZ = isOpposite ? Mth.floor(cursorZ - Math.sin(yaw)) : Mth.floor(cursorZ);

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
					BlockPos pos1 = pos.above(yOffset);

					if (this.canReplace().test(level, pos1) && this.canPlaceOn().test(level, pos1.below()))
					{
						if (yOffset < 0)
						{
							heightBonus += random.nextInt(-yOffset + 1);
						}
						else if (yOffset > 0)
						{
							heightBonus -= random.nextInt(yOffset + 1);
						}

						pos = pos1;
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
						final int height = Math.min(minHeight + Mth.floor(heightRange * (1.0F - progress * progress)) + heightBonus, maxHeight);

						if (height < 1)
						{
							return;
						}

						posRecordMap.put(columnIndex, new Rib(pos, height, ribDirection));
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

	private void placeRib(WorldGenLevel level, RandomSource random, BlockPos origin, BlockPos pos, int height, int overhang, Direction overhangDirection, int overhangTrim, boolean hasUpperBend)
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
					mutablePos.move(overhangDirection);

					if (!this.trySetBlock(level, origin, mutablePos, overhangDirection.getAxis(), overhangDirection.getOpposite()))
					{
						return;
					}

					remainingOverhang--;
				}
			}
			else
			{
				if (hasUpperBend && remainingHeight == 3 && ((height >= 8 && overhang > 1) || (height == 7 && (overhang == 1 || overhang > 2))) && this.trySetBlock(level, origin, mutablePos.relative(overhangDirection)))
				{
					mutablePos.move(overhangDirection);
				}
				else if (!this.trySetBlock(level, origin, mutablePos))
				{
					return;
				}
			}

			mutablePos.move(Direction.UP);
			remainingHeight--;
		}
	}

	private boolean trySetBlock(WorldGenLevel level, BlockPos origin, BlockPos pos)
	{
		return this.trySetBlock(level, origin, pos, Axis.Y, Direction.DOWN);
	}

	private boolean trySetBlock(WorldGenLevel level, BlockPos origin, BlockPos pos, Direction.Axis axis, Direction growthDirection)
	{
		if (ModUtils.canPlace(origin, pos) && this.canReplace().test(level, pos))
		{
			for (Direction direction : Direction.values())
			{
				if (direction != growthDirection && this.state().is(level.getBlockState(pos.relative(direction)).getBlock()))
				{
					return false;
				}
			}

			this.setBlock(level, pos, this.state().trySetValue(BlockStateProperties.AXIS, axis));
			return true;
		}

		return false;
	}

	private record Rib(BlockPos pos, int height, Direction direction) implements Comparable<RibFossilFeature.Rib>
	{
		@Override
		public int compareTo(RibFossilFeature.Rib other)
		{
			int xDiff = this.pos().getX() - other.pos().getX();
			return xDiff == 0 ? this.pos().getZ() - other.pos().getZ() : xDiff;
		}
	}
}