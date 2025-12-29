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
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class GlowcapAirParticle extends TextureSheetParticle
{
	protected GlowcapAirParticle(ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed)
	{
		super(level, x, y, z, xSpeed, ySpeed, zSpeed);
		this.setSize(0.02F, 0.02F);
		this.quadSize = this.quadSize * (this.random.nextFloat() * 0.6F + 0.5F);
		this.lifetime = (int)(16.0D / (Math.random() * 0.8D + 0.2D));
		this.hasPhysics = false;
		this.friction = 0.985F;
		this.gravity = 0.0F;
		this.setAlpha(0.75F);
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
		return 240;
	}

	@OnlyIn(Dist.CLIENT)
	public static class Provider implements ParticleProvider<BlockParticleOption>
	{
		private final SpriteSet sprite;

		public Provider(SpriteSet sprite)
		{
			this.sprite = sprite;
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
				GlowcapAirParticle particle = new GlowcapAirParticle(level, x, y, z, 0.0, -0.8F, 0.0);
				particle.pickSprite(this.sprite);
				particle.setColor(red, green, blue);
				return particle;
			}
		}
	}
}