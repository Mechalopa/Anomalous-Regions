package com.github.mechalopa.regionesanomalae.world.level.levelgen;

import java.util.Arrays;

import javax.annotation.Nullable;

import com.mojang.serialization.MapCodec;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.KeyDispatchDataCodec;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.SurfaceSystem;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

public class ModRuleSources
{
	public static enum EldritchBandlands implements SurfaceRules.RuleSource
	{
		INSTANCE;

		public static final KeyDispatchDataCodec<ModRuleSources.EldritchBandlands> CODEC = KeyDispatchDataCodec.of(MapCodec.unit(INSTANCE));
		@Nullable
		public BlockState[] eldritchClayBands = null;

		@Override
		public KeyDispatchDataCodec<ModRuleSources.EldritchBandlands> codec()
		{
			return CODEC;
		}

		@Override
		public SurfaceRules.SurfaceRule apply(SurfaceRules.Context context)
		{
			SurfaceSystem system = context.system;

			if (this.eldritchClayBands == null)
			{
				this.eldritchClayBands = generateEldritchBands(system.noiseRandom.fromHashOf(ResourceLocation.withDefaultNamespace("clay_bands")));
			}

			return (x, y, z) -> getEldritchBand(x, y, z, this.eldritchClayBands, system.clayBandsOffsetNoise);
		}

		public static BlockState getEldritchBand(int x, int y, int z, BlockState[] bands, NormalNoise noise)
		{
			int i = (int)Math.round(noise.getValue((double)x, 0.0D, (double)z) * 4.0D);
			return bands[(y + i + bands.length) % bands.length];
		}
	}

	private static final BlockState WHITE_TERRACOTTA = Blocks.WHITE_TERRACOTTA.defaultBlockState();
	private static final BlockState CYAN_TERRACOTTA = Blocks.CYAN_TERRACOTTA.defaultBlockState();
	private static final BlockState BLUE_TERRACOTTA = Blocks.BLUE_TERRACOTTA.defaultBlockState();
	private static final BlockState PINK_TERRACOTTA = Blocks.PINK_TERRACOTTA.defaultBlockState();
	private static final BlockState PURPLE_TERRACOTTA = Blocks.PURPLE_TERRACOTTA.defaultBlockState();
	private static final BlockState LIGHT_BLUE_TERRACOTTA = Blocks.LIGHT_BLUE_TERRACOTTA.defaultBlockState();
	private static final BlockState MAGENTA_TERRACOTTA = Blocks.MAGENTA_TERRACOTTA.defaultBlockState();

	public static BlockState[] generateEldritchBands(RandomSource random)
	{
		BlockState[] ablockstate = new BlockState[192];
		Arrays.fill(ablockstate, BLUE_TERRACOTTA);

		for (int k = 0; k < ablockstate.length; k++)
		{
			k += random.nextInt(5) + 1;

			if (k < ablockstate.length)
			{
				ablockstate[k] = CYAN_TERRACOTTA;
			}
		}

		makeEldritchBands(random, ablockstate, 1, PINK_TERRACOTTA);
		makeEldritchBands(random, ablockstate, 2, PURPLE_TERRACOTTA);
		makeEldritchBands(random, ablockstate, 1, MAGENTA_TERRACOTTA);
		int l = random.nextIntBetweenInclusive(9, 15);
		int i = 0;

		for (int j = 0; i < l && j < ablockstate.length; j += random.nextInt(16) + 4)
		{
			ablockstate[j] = WHITE_TERRACOTTA;

			if (j - 1 > 0 && random.nextBoolean())
			{
				ablockstate[j - 1] = LIGHT_BLUE_TERRACOTTA;
			}

			if (j + 1 < ablockstate.length && random.nextBoolean())
			{
				ablockstate[j + 1] = LIGHT_BLUE_TERRACOTTA;
			}

			i++;
		}

		return ablockstate;
	}

	public static void makeEldritchBands(RandomSource random, BlockState[] output, int minSize, BlockState state)
	{
		int i = random.nextIntBetweenInclusive(6, 15);

		for (int j = 0; j < i; j++)
		{
			int k = minSize + random.nextInt(3);
			int l = random.nextInt(output.length);

			for (int i1 = 0; l + i1 < output.length && i1 < k; i1++)
			{
				output[l + i1] = state;
			}
		}
	}
}