package com.github.mechalopa.regionesanomalae.client.particle;

import java.awt.Color;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.core.particles.SimpleParticleType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class ColoredAirBubbleParticle extends TextureSheetParticle
{
	protected ColoredAirBubbleParticle(ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed)
	{
		super(level, x, y, z);
		this.gravity = -0.125F;
		this.friction = 0.85F;
		this.setSize(0.02F, 0.02F);
		this.quadSize = this.quadSize * (this.random.nextFloat() * 0.6F + 0.2F);
		this.xd = xSpeed * 0.2F + (Math.random() * 2.0D - 1.0D) * 0.02F;
		this.yd = ySpeed * 0.2F + (Math.random() * 2.0D - 1.0D) * 0.02F;
		this.zd = zSpeed * 0.2F + (Math.random() * 2.0D - 1.0D) * 0.02F;
		this.lifetime = (int)(120.0D / (Math.random() * 0.2D + 0.8D));
	}

	@Override
	public void tick()
	{
		super.tick();

		if (this.y == this.yo && !this.removed)
		{
			this.age = this.lifetime;
		}
	}

	@Override
	public ParticleRenderType getRenderType()
	{
		return ParticleRenderType.PARTICLE_SHEET_OPAQUE;
	}

	@OnlyIn(Dist.CLIENT)
	public static class RainbowAirBubbleParticleProvider implements ParticleProvider<SimpleParticleType>
	{
		private final SpriteSet sprites;

		public RainbowAirBubbleParticleProvider(SpriteSet sprites)
		{
			this.sprites = sprites;
		}

		@Override
		public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed)
		{
			ColoredAirBubbleParticle particle = new ColoredAirBubbleParticle(level, x, y, z, xSpeed, ySpeed, zSpeed);
			particle.pickSprite(this.sprites);
			int i = Color.getHSBColor(particle.random.nextFloat(), 0.625F, 0.99F).getRGB();
			float red = (i >> 16 & 0xFF) / 255.0F;
			float green = (i >> 8 & 0xFF) / 255.0F;
			float blue = (i & 0xFF) / 255.0F;
			particle.setColor(red, green, blue);
			return particle;
		}
	}
}