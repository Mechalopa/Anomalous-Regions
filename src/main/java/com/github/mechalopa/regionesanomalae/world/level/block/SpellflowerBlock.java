package com.github.mechalopa.regionesanomalae.world.level.block;

import com.github.mechalopa.regionesanomalae.util.ModTags;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class SpellflowerBlock extends ModFlowerBlock
{
	public SpellflowerBlock(Holder<MobEffect> effect, float seconds)
	{
		super(effect, seconds, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).lightLevel(p -> 2).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY));
	}

	@Override
	protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos)
	{
		return state.is(ModTags.BlockTags.SPELLFLOWER_PLANTABLE_ON);
	}

	@Override
	public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random)
	{
		VoxelShape voxelshape = this.getShape(state, level, pos, CollisionContext.empty());
		Vec3 vec3 = voxelshape.bounds().getCenter();
		double d0 = vec3.x();
		double d1 = vec3.z();

		for (int i = 0; i < 5; i++)
		{
			if (random.nextInt(8) == 0)
			{
				double d2 = random.nextDouble() * Math.PI * 2.0D;
				float f = 1.0F + random.nextFloat() * 1.5F;
				level.addParticle(ParticleTypes.ENCHANT, pos.getX() + d0, pos.getY() + 2.0D, pos.getZ() + d1, (float)Math.cos(d2) * f, -random.nextFloat() - random.nextFloat(), (float)Math.sin(d2) * f);
			}
		}
	}

	@Override
	public float getEnchantPowerBonus(BlockState state, LevelReader level, BlockPos pos)
	{
		return 0.5F;
	}
}