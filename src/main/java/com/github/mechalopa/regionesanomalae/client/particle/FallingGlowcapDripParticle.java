package com.github.mechalopa.regionesanomalae.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.DripParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class FallingGlowcapDripParticle extends DripParticle
{
	protected FallingGlowcapDripParticle(ClientLevel level, double x, double y, double z, int lifetime, float red, float green, float blue)
	{
		super(level, x, y, z, Fluids.EMPTY);
		this.lifetime = lifetime;
		this.rCol = red;
		this.gCol = green;
		this.bCol = blue;
	}

	@Override
	public ParticleRenderType getRenderType()
	{
		return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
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
				int j = (int)(64.0D / (Math.random() * 0.8D + 0.2D));
				FallingGlowcapDripParticle particle = new FallingGlowcapDripParticle(level, x, y, z, j, red, green, blue);
				particle.pickSprite(this.sprite);
				particle.gravity = 0.01F;
				particle.isGlowing = true;
				particle.setAlpha(0.55F);
				return particle;
			}
		}
	}
}