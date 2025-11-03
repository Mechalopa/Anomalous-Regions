package com.github.mechalopa.regionesanomalae.mixin;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import com.github.mechalopa.regionesanomalae.registry.ModBiomes;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.BlockColumn;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.SurfaceSystem;
import net.minecraft.world.level.levelgen.WorldGenerationContext;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

@Mixin(SurfaceSystem.class)
public abstract class SurfaceSystemMixin
{
	@Inject(method = "buildSurface", at = @At(value = "INVOKE", target="Lnet/minecraft/core/Holder;is(Lnet/minecraft/resources/ResourceKey;)Z", shift = At.Shift.AFTER), locals = LocalCapture.CAPTURE_FAILEXCEPTION)
	public void regionesanomalae_buildSurface(RandomState randomState, BiomeManager manager, Registry<Biome> biomes, boolean useLegacyRandomSource, WorldGenerationContext context, final ChunkAccess chunk, NoiseChunk noiseChunk, SurfaceRules.RuleSource ruleSource, CallbackInfo info, final BlockPos.MutableBlockPos mutablepos, final ChunkPos chunkpos, int i, int j, BlockColumn blockcolumn, SurfaceRules.Context surfacerulesContext, SurfaceRules.SurfaceRule surfaceRule, BlockPos.MutableBlockPos mutablepos1, int k, int l, int i1, int j1, int k1, Holder<Biome> holder)
	{
		if (holder.is(ModBiomes.ELDRITCH_VALLEY))
		{
			this.eldritchValleyExtension(blockcolumn, i1, j1, k1, chunk);
		}

		if (holder.is(ModBiomes.SPIKY_REEFS))
		{
			this.spikyReefsExtension(blockcolumn, i1, j1, k1, chunk);
		}
	}

	@Shadow
	@Final
	public BlockState defaultBlock;
	@Shadow
	@Final
	public int seaLevel;
	@Shadow
	@Final
	public NormalNoise badlandsPillarNoise;
	@Shadow
	@Final
	public NormalNoise badlandsPillarRoofNoise;
	@Shadow
	@Final
	public NormalNoise badlandsSurfaceNoise;
	@Shadow
	@Final
	public NormalNoise icebergPillarRoofNoise;

	private void eldritchValleyExtension(BlockColumn blockColumn, int x, int z, int height, LevelHeightAccessor level)
	{
		double d0 = this.badlandsSurfaceNoise.getValue(x, 0.0D, z) * 8.25D;
		double d1 = Math.min(Math.abs(d0), this.badlandsPillarNoise.getValue(x * 0.15D, 0.0D, z * 0.15D) * 15.0D);

		if (d1 > 0.0D)
		{
			double d2 = Math.abs(this.badlandsPillarRoofNoise.getValue(x * 0.75D, 0.0D, z * 0.75D) * 1.5D);
			double d3 = 64.0D + (d0 > 0.0D ? 8 : 0) + Math.min(d1 * d1 * 2.5D, Math.ceil(d2 * 50.0D) + 24.0D);
			int i = Mth.floor(d3);

			if (height >= this.seaLevel + 48)
			{
				i += Mth.clamp(height - (this.seaLevel + 48), 0, 64);
			}
			else if (height >= this.seaLevel + 16)
			{
				i += Mth.clamp(height - (this.seaLevel + 16), 0, 32);
			}

			if (height <= i)
			{
				for (int j = i; j >= level.getMinBuildHeight(); j--)
				{
					BlockState blockstate = blockColumn.getBlock(j);

					if (blockstate.is(this.defaultBlock.getBlock()))
					{
						break;
					}

					if (blockstate.is(Blocks.WATER))
					{
						return;
					}
				}

				for (int k = i; k >= level.getMinBuildHeight() && blockColumn.getBlock(k).isAir(); k--)
				{
					blockColumn.setBlock(k, this.defaultBlock);
				}
			}
		}
	}

	private void spikyReefsExtension(BlockColumn blockColumn, int x, int z, int height, LevelHeightAccessor level)
	{
		if (height <= this.seaLevel)
		{
			double d0 = Math.min(Math.abs(this.badlandsSurfaceNoise.getValue(x, 0.0D, z) * 8.25D), this.badlandsPillarNoise.getValue(x * 0.2D, 0.0D, z * 0.2D) * 15.0D);
			double d1 = Math.ceil(Math.abs(this.icebergPillarRoofNoise.getValue(x * 0.9D, 0.0D, z * 0.9D) * 1.5D) * 48.0D) + 12.0D;

			if (d0 > 0.0D)
			{
				d1 = Math.max(d1, Math.min(d0 * d0 * 1.5D, Math.ceil(Math.abs(this.badlandsPillarRoofNoise.getValue(x * 0.75D, 0.0D, z * 0.75D) * 1.5D) * 50.0D) + 16.0D));
			}

			int i = Mth.floor(d1 + 8.0D);

			if (height <= i)
			{
				for (int k = i; k >= level.getMinBuildHeight() && (blockColumn.getBlock(k).isAir() || blockColumn.getBlock(k).is(Blocks.WATER)); k--)
				{
					blockColumn.setBlock(k, this.defaultBlock);
				}
			}
		}
	}
}