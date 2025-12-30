package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.foliageplacers;

import com.github.mechalopa.regionesanomalae.registry.ModFoliagePlacerTypes;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;

public class UmbralTreeFoliagePlacer extends FoliagePlacer
{
	public static final MapCodec<UmbralTreeFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec(p -> foliagePlacerParts(p).apply(p, UmbralTreeFoliagePlacer::new));

	public UmbralTreeFoliagePlacer(IntProvider radius, IntProvider offset)
	{
		super(radius, offset);
	}

	@Override
	protected FoliagePlacerType<?> type()
	{
		return ModFoliagePlacerTypes.UMBRAL_TREE_FOLIAGE_PLACER.get();
	}

	@Override
	protected void createFoliage(LevelSimulatedReader level, FoliagePlacer.FoliageSetter blockSetter, RandomSource random, TreeConfiguration config, int maxFreeTreeHeight, FoliagePlacer.FoliageAttachment attachment, int foliageHeight, int foliageRadius, int offset)
	{
		BlockPos blockpos = attachment.pos().above(offset);
		boolean flag = attachment.doubleTrunk();

		if (flag)
		{
			this.placeLeavesRow(level, blockSetter, random, config, blockpos, foliageRadius + 4, -1, flag);
			this.placeLeavesRow(level, blockSetter, random, config, blockpos, foliageRadius + 3, 0, flag);
			this.placeLeavesRow(level, blockSetter, random, config, blockpos, foliageRadius + 2, 1, flag);

			if (random.nextBoolean())
			{
				this.placeLeavesRow(level, blockSetter, random, config, blockpos, foliageRadius + 1, 2, flag);
			}
		}
		else
		{
			this.placeLeavesRow(level, blockSetter, random, config, blockpos, foliageRadius + 3, -2, flag);
			this.placeLeavesRow(level, blockSetter, random, config, blockpos, foliageRadius + 3, -1, flag);
			this.placeLeavesRow(level, blockSetter, random, config, blockpos, foliageRadius + 2, 0, flag);
		}
	}

	@Override
	public int foliageHeight(RandomSource random, int height, TreeConfiguration config)
	{
		return 5;
	}

	@Override
	protected boolean shouldSkipLocation(RandomSource random, int localX, int localY, int localZ, int range, boolean large)
	{
		if (localY == -2)
		{
			return localX + localZ > range * 2 - 3 || random.nextInt(4) != 0;
		}
		else if (localY == -1 && large)
		{
			return localX + localZ > range * 2 - 3 && (localX != range - 1 || localZ != range - 1 || random.nextBoolean());
		}
		else if (localY == 2 && large)
		{
			return (localX == range || localZ == range) && (localX == localZ || random.nextBoolean());
		}
		else if (localY == 0 && !large)
		{
			return localX == range && localZ == range;
		}
		else
		{
			return ((localY == 0 && large) || localY == 1 || (localY == -1 && !large)) ? localX + localZ > range * 2 - 2 : false;
		}
	}
}