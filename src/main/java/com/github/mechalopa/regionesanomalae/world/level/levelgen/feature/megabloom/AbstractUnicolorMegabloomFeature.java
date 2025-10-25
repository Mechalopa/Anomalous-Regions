package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.megabloom;

import com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations.UnicolorMegabloomConfiguration;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelWriter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public abstract class AbstractUnicolorMegabloomFeature extends Feature<UnicolorMegabloomConfiguration> implements IMegabloomFeature
{
	public AbstractUnicolorMegabloomFeature(Codec<UnicolorMegabloomConfiguration> codec)
	{
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<UnicolorMegabloomConfiguration> context)
	{
		return this.place(context.origin(), context.level(), context.random(), context.config());
	}

	@Override
	public void setBlock(LevelWriter level, BlockPos pos, BlockState state)
	{
		super.setBlock(level, pos, state);
	}
}