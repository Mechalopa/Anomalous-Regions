package com.github.mechalopa.regionesanomalae.world.level.block;

import com.github.mechalopa.regionesanomalae.registry.ModParticleTypes;
import com.github.mechalopa.regionesanomalae.util.ModUtils;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.util.Mth;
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
	private static final int PARTICLE_XZ_RADIUS = 10;
	private static final int PARTICLE_Y_MAX = 10;

	public GlowcapCapBlock(BlockBehaviour.Properties properties)
	{
		super(properties);
	}

	@Override
	public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random)
	{
		super.animateTick(state, level, pos, random);
		BlockPos pos1 = pos.below();

		if (!isFaceFull(level.getBlockState(pos1).getCollisionShape(level, pos1), Direction.UP))
		{
			BlockPos pos2 = new BlockPos(pos.getX() + Mth.nextInt(random, -PARTICLE_XZ_RADIUS, PARTICLE_XZ_RADIUS), pos.getY() - random.nextInt(PARTICLE_Y_MAX), pos.getZ() + Mth.nextInt(random, -PARTICLE_XZ_RADIUS, PARTICLE_XZ_RADIUS));

			if (!level.getBlockState(pos2).isCollisionShapeFullBlock(level, pos2))
			{
				level.addParticle(new BlockParticleOption(ModParticleTypes.GLOWCAP_AIR.get(), state), pos2.getX() + random.nextDouble(), pos2.getY() + random.nextDouble(), pos2.getZ() + random.nextDouble(), 0.0D, 0.0D, 0.0D);
			}
		}
	}

	public static Block create(MapColor mapColor)
	{
		return new GlowcapCapBlock(BlockBehaviour.Properties.of().mapColor(mapColor).noOcclusion().instrument(NoteBlockInstrument.BASS).strength(0.2F).sound(SoundType.WOOD).lightLevel(p -> 10).ignitedByLava().isRedstoneConductor(ModUtils::never));
	}
}