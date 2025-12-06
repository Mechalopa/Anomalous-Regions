package com.github.mechalopa.regionesanomalae.world.level.block;

import com.github.mechalopa.regionesanomalae.registry.ModParticleTypes;
import com.github.mechalopa.regionesanomalae.util.ModUtils;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HalfTransparentBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

public class GlowcapCapBlock extends HalfTransparentBlock
{
	public GlowcapCapBlock(BlockBehaviour.Properties properties)
	{
		super(properties);
	}

	@Override
	public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random)
	{
		super.animateTick(state, level, pos, random);

		if (random.nextInt(16) == 0)
		{
			BlockPos blockpos = pos.below();
			BlockState blockstate = level.getBlockState(blockpos);

			if (!isFaceFull(blockstate.getCollisionShape(level, blockpos), Direction.UP))
			{
				double d0 = pos.getX() + random.nextDouble();
				double d1 = pos.getY() - 0.1D;
				double d2 = pos.getZ() + random.nextDouble();
				level.addParticle(new BlockParticleOption(ModParticleTypes.FALLING_GLOWCAP_DRIP.get(), state), d0, d1, d2, 0.0D, 0.0D, 0.0D);
			}
		}
	}

	public static Block create(MapColor mapColor)
	{
		return new GlowcapCapBlock(BlockBehaviour.Properties.of().mapColor(mapColor).noOcclusion().instrument(NoteBlockInstrument.BASS).strength(0.2F).sound(SoundType.WOOD).lightLevel(p -> 10).ignitedByLava().isRedstoneConductor(ModUtils::never));
	}
}