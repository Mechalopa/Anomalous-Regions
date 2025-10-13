package com.github.mechalopa.strangebiomez.world.level.levelgen.feature;

import com.github.mechalopa.strangebiomez.registry.ModBlocks;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.AllowedPlacementConfiguration;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;

public class BuriedBoneFeature extends Feature<AllowedPlacementConfiguration>
{
	public BuriedBoneFeature(Codec<AllowedPlacementConfiguration> codec)
	{
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<AllowedPlacementConfiguration> context)
	{
		AllowedPlacementConfiguration config = context.config();
		BlockPos blockpos = context.origin();
		WorldGenLevel worldgenlevel = context.level();
		RandomSource random = context.random();

		if (random.nextFloat() >= config.probability())
		{
			return false;
		}
		else
		{
			FluidState fluidstate = worldgenlevel.getFluidState(blockpos);

			for (Direction direction : Direction.allShuffled(random))
			{
				BlockPos blockpos1 = blockpos.relative(direction);

				if (config.allowedPlacement().test(worldgenlevel, blockpos1))
				{
			        BlockState blockstate = ModBlocks.BURIED_BONE.get().defaultBlockState().setValue(BlockStateProperties.WATERLOGGED, Boolean.valueOf(fluidstate.is(Fluids.WATER))).setValue(BlockStateProperties.FACING, direction.getOpposite());

					if (blockstate.canSurvive(worldgenlevel, blockpos))
					{
						worldgenlevel.setBlock(blockpos, blockstate, 2);
			            return true;
			        }
				}
			}
		}

		return false;
	}
}