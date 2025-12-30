package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature;

import com.github.mechalopa.regionesanomalae.util.ModUtils;
import com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations.SingleCoralConfiguration;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.BaseCoralWallFanBlock;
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

		if (random.nextFloat() >= config.probability() || !config.allowedPlacement().test(worldgenlevel, blockpos))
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

					if (config.target().test(worldgenlevel, blockpos1))
					{
						if (direction.getAxis().getPlane() == Direction.Plane.HORIZONTAL)
						{
							BuiltInRegistries.BLOCK.getRandomElementOf(config.wallCoralTag(), random).map(Holder::value).ifPresent(p -> {
								BlockState blockstate = ModUtils.tryWaterlogged(worldgenlevel, blockpos, p.defaultBlockState());

								if (blockstate.hasProperty(BaseCoralWallFanBlock.FACING))
								{
									blockstate = blockstate.setValue(BaseCoralWallFanBlock.FACING, direction.getOpposite());
								}

								worldgenlevel.setBlock(blockpos, blockstate, 2);
							});
						}
						else
						{
							BuiltInRegistries.BLOCK.getRandomElementOf(config.coralTag(), random).map(Holder::value).ifPresent(p -> worldgenlevel.setBlock(blockpos, ModUtils.tryWaterlogged(worldgenlevel, blockpos, p.defaultBlockState()), 2));
						}

						return true;
					}
				}
			}

			return false;
		}
	}
}