package com.github.mechalopa.regionesanomalae.world.level.block;

import com.github.mechalopa.regionesanomalae.util.ModTags;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class SoulLycorisBlock extends ModFlowerBlock
{
	public SoulLycorisBlock(Holder<MobEffect> effect, float seconds)
	{
		super(effect, seconds, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).lightLevel(p -> 7).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY));
	}

	@Override
	protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos)
	{
		return state.is(ModTags.BlockTags.SOUL_LYCORIS_PLANTABLE_ON);
	}

	@Override
	public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random)
	{
		VoxelShape voxelshape = this.getShape(state, level, pos, CollisionContext.empty());
		Vec3 vec3 = voxelshape.bounds().getCenter();
		double d0 = pos.getX() + vec3.x();
		double d1 = pos.getZ() + vec3.z();

		for (int i = 0; i < 3; i++)
		{
			if (random.nextInt(10) == 0)
			{
				level.addParticle(ParticleTypes.SOUL, d0 + (random.nextDouble() - 0.5D) * 0.625D, pos.getY() + 0.75D + (random.nextDouble() - 0.5D) * 0.5D, d1 + (random.nextDouble() - 0.5D) * 0.625D, 0.0D, random.nextDouble() * 0.02D + 0.005D, 0.0D);
			}
		}
	}

	@Override
	public boolean isReallyFlammable(BlockState state, BlockGetter getter, BlockPos pos, Direction direction)
	{
		return false;
	}
}