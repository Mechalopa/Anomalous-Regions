package com.github.mechalopa.regionesanomalae.world.level.block;

import com.github.mechalopa.regionesanomalae.registry.ModParticleTypes;
import com.github.mechalopa.regionesanomalae.util.ModTags;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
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
		double d0 = pos.getX() + vec3.x();
		double d1 = pos.getZ() + vec3.z();

		for (int i = random.nextInt(2); i < 3; i++)
		{
			double d2 = (random.nextDouble() - 0.5D) * 2.0D;
			double d3 = random.nextDouble() - 0.25D;
			double d4 = (random.nextDouble() - 0.5D) * 2.0D;
			level.addParticle(ModParticleTypes.ENCHANTMENT_PORTAL.get(), d0 + (random.nextDouble() - 0.5D) * 2.0D, pos.getY() - 0.25D + random.nextDouble() * 2.0D, d1 + (random.nextDouble() - 0.5D) * 2.0D, d2, d3, d4);
		}
	}

	@Override
	public float getEnchantPowerBonus(BlockState state, LevelReader level, BlockPos pos)
	{
		return 0.5F;
	}
}