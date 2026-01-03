package com.github.mechalopa.regionesanomalae.client.particle;

import java.util.Optional;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleGroup;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class AirParticle extends TextureSheetParticle
{
	protected boolean isGlowing;

	protected AirParticle(ClientLevel level, SpriteSet sprites, float quadSizeFactor, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed)
	{
		super(level, x, y, z, xSpeed, ySpeed, zSpeed);
		this.setSize(0.01F, 0.01F);
		this.pickSprite(sprites);
		this.quadSize = this.quadSize * (this.random.nextFloat() * 0.6F + quadSizeFactor);
		this.lifetime = Mth.randomBetweenInclusive(level.random, 500, 1000);
		this.hasPhysics = false;
		this.gravity = 0.01F;
	}

	@Override
	public Optional<ParticleGroup> getParticleGroup()
	{
		return Optional.of(ParticleGroup.SPORE_BLOSSOM);
	}

	@Override
	public ParticleRenderType getRenderType()
	{
		return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
	}

	@Override
	public int getLightColor(float partialTick)
	{
		return this.isGlowing ? 240 : super.getLightColor(partialTick);
	}

	@OnlyIn(Dist.CLIENT)
	public static class GlowcapAirParticleProvider implements ParticleProvider<BlockParticleOption>
	{
		private final SpriteSet sprites;

		public GlowcapAirParticleProvider(SpriteSet sprites)
		{
			this.sprites = sprites;
		}

		@Override
		public Particle createParticle(BlockParticleOption type, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed)
		{
			BlockState blockstate = type.getState();

			if (!blockstate.isAir() && blockstate.getRenderShape() == RenderShape.INVISIBLE)
			{
				return null;
			}
			else
			{
				BlockPos blockpos = BlockPos.containing(x, y, z);
				int i = Minecraft.getInstance().getBlockColors().getColor(blockstate, level, blockpos);

				if (blockstate.getBlock() instanceof FallingBlock)
				{
					i = ((FallingBlock)blockstate.getBlock()).getDustColor(blockstate, level, blockpos);
				}

				float red = (i >> 16 & 0xFF) / 255.0F;
				float green = (i >> 8 & 0xFF) / 255.0F;
				float blue = (i & 0xFF) / 255.0F;
				AirParticle particle = new AirParticle(level, this.sprites, 0.5F, x, y, z, 0.0D, -0.8D, 0.0D);
				particle.setSize(0.02F, 0.02F);
				particle.setColor(red, green, blue);
				particle.setAlpha(0.75F);
				particle.isGlowing = true;
				particle.friction = 0.985F;
				return particle;
			}
		}
	}

	@OnlyIn(Dist.CLIENT)
	public static class UmbrafflesiaAirParticleProvider implements ParticleProvider<SimpleParticleType>
	{
		private final SpriteSet sprites;

		public UmbrafflesiaAirParticleProvider(SpriteSet sprites)
		{
			this.sprites = sprites;
		}

		@Override
		public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed)
		{
			AirParticle particle = new AirParticle(level, this.sprites, 0.2F, x, y - 0.125D, z, 0.0D, -0.8D, 0.0D);
			float f = particle.random.nextFloat() * 0.1F + 0.2F;
			particle.setColor(f, f, f);
			particle.setAlpha(0.95F);
			particle.friction = 0.99F;
			return particle;
		}
	}
}