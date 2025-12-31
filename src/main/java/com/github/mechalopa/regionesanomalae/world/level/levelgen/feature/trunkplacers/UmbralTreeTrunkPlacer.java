package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.trunkplacers;

import java.util.List;
import java.util.function.BiConsumer;

import com.github.mechalopa.regionesanomalae.registry.ModTrunkPlacerTypes;
import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

public class UmbralTreeTrunkPlacer extends TrunkPlacer
{
	public static final MapCodec<UmbralTreeTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec(p -> trunkPlacerParts(p).and(Codec.BOOL.fieldOf("ignore_dirt").orElse(false).forGetter(p1 -> p1.ignoreDirt)).apply(p, UmbralTreeTrunkPlacer::new));

	private final boolean ignoreDirt;

	public UmbralTreeTrunkPlacer(int baseHeight, int heightRandA, int heightRandB, boolean ignoreDirt)
	{
		super(baseHeight, heightRandA, heightRandB);
		this.ignoreDirt = ignoreDirt;
	}

	@Override
	protected TrunkPlacerType<?> type()
	{
		return ModTrunkPlacerTypes.UMBRAL_TREE_TRUNK_PLACER.get();
	}

	@Override
	public List<FoliagePlacer.FoliageAttachment> placeTrunk(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter, RandomSource random, int freeTreeHeight, BlockPos pos, TreeConfiguration config)
	{
		List<FoliagePlacer.FoliageAttachment> list = Lists.newArrayList();
		BlockPos blockpos = pos.below();
		setDirtAt(level, blockSetter, random, blockpos, config);
		setDirtAt(level, blockSetter, random, blockpos.east(), config);
		setDirtAt(level, blockSetter, random, blockpos.south(), config);
		setDirtAt(level, blockSetter, random, blockpos.south().east(), config);

		Direction direction = Direction.Plane.HORIZONTAL.getRandomDirection(random);
		int i = freeTreeHeight - random.nextInt(4);
		int j = 2 - random.nextInt(3);
		int k = pos.getX();
		int l = pos.getY();
		int i1 = pos.getZ();
		int j1 = k;
		int k1 = i1;
		int l1 = l + freeTreeHeight - 1;

		for (int i2 = 0; i2 < freeTreeHeight; i2++)
		{
			if (i2 >= i && j > 0)
			{
				j1 += direction.getStepX();
				k1 += direction.getStepZ();
				j--;
			}

			BlockPos blockpos1 = new BlockPos(j1, l + i2, k1);

			if (TreeFeature.isAirOrLeaves(level, blockpos1))
			{
				this.placeLog(level, blockSetter, random, blockpos1, config);
				this.placeLog(level, blockSetter, random, blockpos1.east(), config);
				this.placeLog(level, blockSetter, random, blockpos1.south(), config);
				this.placeLog(level, blockSetter, random, blockpos1.east().south(), config);
			}
		}

		list.add(new FoliagePlacer.FoliageAttachment(new BlockPos(j1, l1, k1), 0, true));

		for (int j2 = -2; j2 <= 3; j2++)
		{
			for (int k2 = -2; k2 <= 3; k2++)
			{
				if ((j2 < 0 || j2 > 1 || k2 < 0 || k2 > 1))
				{
					boolean flag = false;
					int l2 = 0;
					int i3 = 0;
					int j3 = k + j2;
					int k3 = i1 + k2;

					if ((j2 == -1 || j2 == 2) && (k2 == -1 || k2 == 2))
					{
						flag = random.nextInt(3) == 0;
						l2 = random.nextInt(2) + 2;
					}
					else if (j2 >= -1 && j2 <= 2 && k2 >= -1 && k2 <= 2)
					{
						if (random.nextInt(3) == 0)
						{
							flag = true;
							l2 = random.nextInt(3) + 2;
						}
					}
					else if (j2 >= -2 && j2 <= 3 && k2 >= -2 && k2 <= 3)
					{
						boolean flag1 = (j2 == -2 || j2 == 3) && (k2 == -2 || k2 == 3);

						if (random.nextInt(3) <= (flag1 ? 1 : 0))
						{
							i3 = random.nextInt(2);
							l2 = random.nextInt(2) + 1 + i3;

							if (flag1 && random.nextInt(3) <= 1)
							{
								BlockPos blockpos2 = new BlockPos(j3 + random.nextInt(2) * 2 - 1, l1 + i3 + random.nextInt(2), k3 + random.nextInt(2) * 2 - 1);
								this.placeLog(level, blockSetter, random, blockpos2.below(), config);
								list.add(new FoliagePlacer.FoliageAttachment(blockpos2.offset(calculateUtil(j2), 0, calculateUtil(k2)), 0, false));
							}
							else
							{
								flag = true;
							}
						}
					}

					for (int l3 = 0; l3 < l2; l3++)
					{
						this.placeLog(level, blockSetter, random, new BlockPos(j3, l1 - l3 - 1 + i3, k3), config);
					}

					if (flag)
					{
						list.add(new FoliagePlacer.FoliageAttachment(new BlockPos(j3 + calculateUtil(j2), l1 + i3, k3 + calculateUtil(k2)), 0, false));
					}
				}
			}
		}

		return list;
	}

	private static int calculateUtil(int value)
	{
		return value < -1 ? -1 : (value > 2 ? 1 : 0);
	}

	@Override
	public boolean isFree(LevelSimulatedReader level, BlockPos pos)
	{
		return super.isFree(level, pos) || (this.ignoreDirt && level.isStateAtPosition(pos, Feature::isDirt) && TreeFeature.isAirOrLeaves(level, pos.above()));
	}
}