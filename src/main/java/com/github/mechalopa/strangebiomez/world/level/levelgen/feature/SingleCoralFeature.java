package com.github.mechalopa.strangebiomez.world.level.levelgen.feature;

import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.SingleCoralConfiguration;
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

public class SingleCoralFeature extends Feature<SingleCoralConfiguration>
{
	public SingleCoralFeature(Codec<SingleCoralConfiguration> codec)
	{
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<SingleCoralConfiguration> context)
	{
		SingleCoralConfiguration config = context.config();
		BlockPos blockpos = context.origin();
		WorldGenLevel worldgenlevel = context.level();
		RandomSource random = context.random();
        BlockState blockstate = worldgenlevel.getBlockState(blockpos);

		if (random.nextFloat() >= config.probability() || !blockstate.is(Blocks.WATER))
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

					if (random.nextFloat() < config.probabilityInEachDirection() && config.allowedPlacement().test(worldgenlevel, blockpos1))
					{
						if (direction.getAxis().getPlane() == Direction.Plane.HORIZONTAL)
						{
							BuiltInRegistries.BLOCK.getRandomElementOf(BlockTags.WALL_CORALS, random).map(Holder::value).ifPresent(p -> {
								BlockState blockstate1 = p.defaultBlockState();

								if (blockstate1.hasProperty(BaseCoralWallFanBlock.FACING))
								{
									blockstate1 = blockstate1.setValue(BaseCoralWallFanBlock.FACING, direction.getOpposite());
								}

								worldgenlevel.setBlock(blockpos, blockstate1, 2);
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