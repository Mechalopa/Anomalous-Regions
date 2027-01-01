package com.github.mechalopa.anomalousregions.world.level.levelgen.feature;

import java.util.Comparator;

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

public record RibFossilFeature(BlockPredicate canPlaceOn, BlockPredicate canReplace, float chanceOfPairGeneration, float chanceOfUpperBend, IntProvider length, IntProvider maxHeight, IntProvider minHeight, IntProvider overhangLength, IntProvider overhangTrim, BlockState state, float turnFactor, float yawSpread) implements Feature
{
	public static final MapCodec<RibFossilFeature> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
			BlockPredicate.CODEC.fieldOf("can_place_on").forGetter(RibFossilFeature::canPlaceOn),
			BlockPredicate.CODEC.fieldOf("can_replace").forGetter(RibFossilFeature::canReplace),
			ExtraCodecs.floatRange(0.0F, 1.0F).fieldOf("chance_of_pair_generation").forGetter(RibFossilFeature::chanceOfPairGeneration),
			ExtraCodecs.floatRange(0.0F, 1.0F).optionalFieldOf("chance_of_upper_bend", 0.5F).forGetter(RibFossilFeature::chanceOfUpperBend),
			IntProviders.codec(2, 16).fieldOf("length").forGetter(RibFossilFeature::length),
			IntProviders.codec(1, 64).fieldOf("max_height").forGetter(RibFossilFeature::maxHeight),
			IntProviders.codec(1, 64).fieldOf("min_height").forGetter(RibFossilFeature::minHeight),
			IntProviders.codec(0, 4).fieldOf("overhang_length").forGetter(RibFossilFeature::overhangLength),
			IntProviders.codec(0, 4).fieldOf("overhang_trim").forGetter(RibFossilFeature::overhangTrim),
			BlockState.CODEC.fieldOf("state").forGetter(RibFossilFeature::state),
			ExtraCodecs.floatRange(0.0F, 16.0F).fieldOf("turn_factor").forGetter(RibFossilFeature::turnFactor),
			ExtraCodecs.floatRange(0.0F, 180.0F).optionalFieldOf("yaw_spread", 90.0F).forGetter(RibFossilFeature::yawSpread)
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
		Direction direction = Direction.Plane.HORIZONTAL.getRandomDirection(random);
		final float yaw = ((float)(Math.PI / 2) * direction.get2DDataValue()) + ((random.nextFloat() - 0.5F) * (float)(this.yawSpread() * Math.PI / 180.0D));
		final int maxHeight = this.maxHeight().sample(random);
		final int maxOverhangLength = this.overhangLength().sample(random);
		final int overhangTrim = this.overhangTrim().sample(random);
		final boolean hasUpperBend = random.nextFloat() < this.chanceOfUpperBend();
		Long2ObjectOpenHashMap<RibFossilFeature.Rib> ribMap = new Long2ObjectOpenHashMap<>(32);

		if (random.nextFloat() < this.chanceOfPairGeneration())
		{
			for (int i = 0; i < 4; i++)
			{
				final Direction branchDirection = (i & 2) == 0 ? direction : direction.getOpposite();
				final double sideOffset = maxOverhangLength + 1.5D;
				final double originX = origin.getX() + (branchDirection.getStepX() * sideOffset);
				final double originZ = origin.getZ() + (branchDirection.getStepZ() * sideOffset);
				this.appendBranch(ribMap, level, random, originX, originZ, origin.getY(), branchLength, yaw + (i % 2) * (float)Math.PI, maxHeight, this.minHeight().sample(random), branchDirection.getOpposite(), i % 2 == 0);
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
				this.appendBranch(ribMap, level, random, origin.getX(), origin.getZ(), origin.getY(), branchLength, yaw + i * (float)Math.PI, maxHeight, this.minHeight().sample(random), direction, i % 2 == 0);
			}
		}

		final boolean sortByZ = random.nextBoolean();
		final boolean reversed = random.nextBoolean();

		for (RibFossilFeature.Rib rib : ribMap.values().stream().sorted(Rib.comparator(sortByZ, reversed)).toList())
		{
			this.placeRib(level, random, origin, rib.pos(), rib.height(), maxOverhangLength, rib.direction(), overhangTrim, hasUpperBend);
		}

		return true;
	}

	private void appendBranch(Long2ObjectOpenHashMap<RibFossilFeature.Rib> ribMap, WorldGenLevel level, RandomSource random, double originX, double originZ, int originY, int branchLength, float yaw, int maxHeight, int minHeight, Direction ribDirection, boolean isOpposite)
	{
		final int heightRange = Math.max(0, maxHeight - minHeight);
		int heightOffset = 0;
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
					BlockPos candidatePos = pos.above(yOffset);

					if (this.canReplace().test(level, candidatePos) && this.canPlaceOn().test(level, candidatePos.below()))
					{
						if (yOffset < 0)
						{
							heightOffset += random.nextInt(-yOffset + 1);
						}
						else if (yOffset > 0)
						{
							heightOffset -= random.nextInt(yOffset + 1);
						}

						pos = candidatePos;
						isPlaceable = true;
						break;
					}
		        }

				if (isPlaceable)
				{
					final long columnIndex = ChunkPos.pack(blockX, blockZ);

					if (!ribMap.containsKey(columnIndex))
					{
						final float progress = (float)step / branchLength;
						final int height = Math.min(minHeight + Mth.floor(heightRange * (1.0F - progress * progress)) + heightOffset, maxHeight);

						if (height < 1)
						{
							return;
						}

						ribMap.put(columnIndex, new Rib(pos, height, ribDirection));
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

	private boolean trySetBlock(WorldGenLevel level, BlockPos origin, BlockPos pos, Direction.Axis axis, Direction supportDirection)
	{
		if (ModUtils.canPlace(origin, pos) && this.canReplace().test(level, pos))
		{
			for (Direction direction : Direction.values())
			{
				if (direction != supportDirection && this.state().is(level.getBlockState(pos.relative(direction)).getBlock()))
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
		private static Comparator<Rib> comparator(boolean sortByZ, boolean reversed)
		{
			final Comparator<Rib> byX = Comparator.comparingInt(rib -> rib.pos().getX());
			final Comparator<Rib> byZ = Comparator.comparingInt(rib -> rib.pos().getZ());
			final Comparator<Rib> comparator = sortByZ ? byZ.thenComparing(byX) : byX.thenComparing(byZ);
			return reversed ? comparator.reversed() : comparator;
		}

		@Override
		public int compareTo(RibFossilFeature.Rib other)
		{
			return comparator(false, false).compare(this, other);
		}
	}
}