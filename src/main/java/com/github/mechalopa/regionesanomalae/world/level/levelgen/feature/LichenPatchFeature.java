package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature;

import com.github.mechalopa.regionesanomalae.util.ModUtils;
import com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations.LichenPatchConfiguration;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.MultifaceBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.material.Fluids;

@Deprecated(forRemoval = true)
public class LichenPatchFeature extends Feature<LichenPatchConfiguration>
{
	public LichenPatchFeature(Codec<LichenPatchConfiguration> codec)
	{
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<LichenPatchConfiguration> context)
	{
		LichenPatchConfiguration config = context.config();
		BlockPos blockpos = context.origin();
		WorldGenLevel worldgenlevel = context.level();
		RandomSource random = context.random();
		BlockState lichenblockstate = config.state();

		if (lichenblockstate.getBlock() == null || !(lichenblockstate.getBlock() instanceof MultifaceBlock) || !ModUtils.isEmptyOrWater(worldgenlevel, blockpos))
		{
			return false;
		}
		else
		{
			boolean flag = false;
			int i = config.xzSpread().sample(random);
			int i1 = config.ySpread().sample(random);

			for (int j = -i; j <= i; j++)
			{
				for (int k = -i; k <= i; k++)
				{
					for (int l = -i1; l <= i1; l++)
					{
						if (random.nextFloat() < config.probability() && placeGrowth(worldgenlevel, blockpos.offset(j, l, k), lichenblockstate, config, random))
						{
							flag = true;
						}
					}
				}
			}

			return flag;
		}
	}

	public static boolean placeGrowth(WorldGenLevel level, BlockPos pos, BlockState lichenblockstate, LichenPatchConfiguration config, RandomSource random)
	{
		if (!ModUtils.isEmptyOrWater(level, pos))
		{
			return false;
		}

		int i = 0;

		for (Direction direction : Direction.values())
		{
			BlockState blockstate = level.getBlockState(pos.relative(direction));

			if (blockstate.is(config.canBePlacedOn()) && random.nextFloat() < config.probabilityInEachDirection())
			{
				lichenblockstate = lichenblockstate.setValue(MultifaceBlock.getFaceProperty(direction), true);
				++i;
			}
		}

		if (i > 0 && i < 6)
		{
			if (level.getFluidState(pos).getType() == Fluids.WATER)
			{
				lichenblockstate = lichenblockstate.setValue(BlockStateProperties.WATERLOGGED, Boolean.valueOf(true));
			}

			level.setBlock(pos, lichenblockstate, 3);
			level.getChunk(pos).markPosForPostprocessing(pos);

			return true;
		}
		else
		{
			return false;
		}
	}
}