package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature;

import com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations.AllowedPlacementConfiguration;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.BaseCoralWallFanBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public class SingleCoralFeature extends Feature<AllowedPlacementConfiguration>
{
	public SingleCoralFeature(Codec<AllowedPlacementConfiguration> codec)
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

		if (random.nextFloat() >= config.probability() || !worldgenlevel.getBlockState(blockpos).is(Blocks.WATER))
		{
			return false;
		}
		else
		{
			for (Direction direction : Direction.allShuffled(random))
			{
				if (direction != Direction.UP)
				{
					BlockPos blockpos1 = blockpos.relative(direction);

					if (config.allowedPlacement().test(worldgenlevel, blockpos1))
					{
						if (direction.getAxis().getPlane() == Direction.Plane.HORIZONTAL)
						{
							BuiltInRegistries.BLOCK.getRandomElementOf(BlockTags.WALL_CORALS, random).map(Holder::value).ifPresent(p -> {
								BlockState blockstate = p.defaultBlockState();

								if (blockstate.hasProperty(BaseCoralWallFanBlock.FACING))
								{
									blockstate = blockstate.setValue(BaseCoralWallFanBlock.FACING, direction.getOpposite());
								}

								worldgenlevel.setBlock(blockpos, blockstate, 2);
							});
						}
						else
						{
							BuiltInRegistries.BLOCK.getRandomElementOf(BlockTags.CORALS, random).map(Holder::value).ifPresent(p -> worldgenlevel.setBlock(blockpos, p.defaultBlockState(), 2));
						}

						return true;
					}
				}
			}

			return false;
		}
	}
}