package com.github.mechalopa.regionesanomalae.world.level.block;

import com.github.mechalopa.regionesanomalae.registry.ModParticleTypes;
import com.github.mechalopa.regionesanomalae.util.ModTags;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.util.Mth;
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

public class BubblebudBlock extends ModFlowerBlock
{
	private static final int PARTICLE_XZ_RADIUS = 10;
	private static final int PARTICLE_Y_MAX = 8;

	public BubblebudBlock(Holder<MobEffect> effect, float seconds)
	{
		super(effect, seconds, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).lightLevel(p -> 3).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY));
	}

	@Override
	protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos)
	{
		return state.is(ModTags.BlockTags.BUBBLEBUD_PLANTABLE_ON);
	}

	@Override
	public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random)
	{
		int i = pos.getX();
		int j = pos.getY();
		int k = pos.getZ();

		if (random.nextInt(3) == 0)
		{
			Vec3 vec3 = this.getShape(state, level, pos, CollisionContext.empty()).bounds().getCenter();
			level.addParticle(ModParticleTypes.RAINBOW_AIR_BUBBLE.get(), i + (vec3.x() + (random.nextDouble() - 0.5D) * 0.5D), j + 0.625D + random.nextDouble() * 0.25D, k + (vec3.z() + (random.nextDouble() - 0.5D) * 0.5D), 0.0D, 0.04D, 0.0D);
		}

		BlockPos.MutableBlockPos mutablepos = new BlockPos.MutableBlockPos();

		for (int l = 0; l < 2; l++)
		{
			mutablepos.set(i + Mth.nextInt(random, -PARTICLE_XZ_RADIUS, PARTICLE_XZ_RADIUS), j + random.nextInt(PARTICLE_Y_MAX), k + Mth.nextInt(random, -PARTICLE_XZ_RADIUS, PARTICLE_XZ_RADIUS));

			if (!level.getBlockState(mutablepos).isCollisionShapeFullBlock(level, mutablepos))
			{
				level.addParticle(ModParticleTypes.RAINBOW_AIR_BUBBLE.get(), mutablepos.getX() + random.nextDouble(), mutablepos.getY() + random.nextDouble(), mutablepos.getZ() + random.nextDouble(), 0.0D, 0.04D, 0.0D);
			}
		}
	}
}