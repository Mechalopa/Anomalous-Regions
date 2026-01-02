package com.github.mechalopa.regionesanomalae.world.level.levelgen;

import java.util.Arrays;
import java.util.List;

import javax.annotation.Nullable;

import com.google.common.collect.Lists;
import com.mojang.serialization.MapCodec;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.KeyDispatchDataCodec;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.SurfaceSystem;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

public class ModSurfaceRules
{
	public static enum EldritchBandlands implements SurfaceRules.RuleSource
	{
		INSTANCE;

		public static final KeyDispatchDataCodec<ModSurfaceRules.EldritchBandlands> CODEC = KeyDispatchDataCodec.of(MapCodec.unit(INSTANCE));
		@Nullable
		public BlockState[] eldritchClayBands = null;

		@Override
		public KeyDispatchDataCodec<ModSurfaceRules.EldritchBandlands> codec()
		{
			return CODEC;
		}

		@Override
		public SurfaceRules.SurfaceRule apply(SurfaceRules.Context context)
		{
			SurfaceSystem system = context.system;

			if (this.eldritchClayBands == null)
			{
				this.eldritchClayBands = generateEldritchBands(getClayBandsNoiseRandomSource(system));
			}

			return (x, y, z) -> getBand(x, y, z, this.eldritchClayBands, system.clayBandsOffsetNoise, 8.0D);
		}
	}

	public static enum RainbowBandlands implements SurfaceRules.RuleSource
	{
		INSTANCE;

		public static final KeyDispatchDataCodec<ModSurfaceRules.RainbowBandlands> CODEC = KeyDispatchDataCodec.of(MapCodec.unit(INSTANCE));
		@Nullable
		public BlockState[] rainbowClayBands = null;

		@Override
		public KeyDispatchDataCodec<ModSurfaceRules.RainbowBandlands> codec()
		{
			return CODEC;
		}

		@Override
		public SurfaceRules.SurfaceRule apply(SurfaceRules.Context context)
		{
			SurfaceSystem system = context.system;

			if (this.rainbowClayBands == null)
			{
				this.rainbowClayBands = generateRainbowBands(getClayBandsNoiseRandomSource(system));
			}

			return (x, y, z) -> getBand(x, y, z, this.rainbowClayBands, system.clayBandsOffsetNoise, 32.0D);
		}
	}

	private static RandomSource getClayBandsNoiseRandomSource(SurfaceSystem system)
	{
		return system.noiseRandom.fromHashOf(ResourceLocation.withDefaultNamespace("clay_bands"));
	}

	private static BlockState getBand(int x, int y, int z, BlockState[] bands, NormalNoise noise, double scale)
	{
		int i = (y + ((int)Math.round(noise.getValue(x, 0.0D, z) * scale)) + bands.length) % bands.length;

		if (i < 0)
		{
			i += bands.length;
		}

		return bands[i];
	}

	private static final BlockState TERRACOTTA = Blocks.TERRACOTTA.defaultBlockState();
	private static final BlockState WHITE_TERRACOTTA = Blocks.WHITE_TERRACOTTA.defaultBlockState();
	private static final BlockState RED_TERRACOTTA = Blocks.RED_TERRACOTTA.defaultBlockState();
	private static final BlockState ORANGE_TERRACOTTA = Blocks.ORANGE_TERRACOTTA.defaultBlockState();
	private static final BlockState YELLOW_TERRACOTTA = Blocks.YELLOW_TERRACOTTA.defaultBlockState();
	private static final BlockState LIME_TERRACOTTA = Blocks.LIME_TERRACOTTA.defaultBlockState();
	private static final BlockState GREEN_TERRACOTTA = Blocks.GREEN_TERRACOTTA.defaultBlockState();
	private static final BlockState CYAN_TERRACOTTA = Blocks.CYAN_TERRACOTTA.defaultBlockState();
	private static final BlockState LIGHT_BLUE_TERRACOTTA = Blocks.LIGHT_BLUE_TERRACOTTA.defaultBlockState();
	private static final BlockState BLUE_TERRACOTTA = Blocks.BLUE_TERRACOTTA.defaultBlockState();
	private static final BlockState PURPLE_TERRACOTTA = Blocks.PURPLE_TERRACOTTA.defaultBlockState();
	private static final BlockState MAGENTA_TERRACOTTA = Blocks.MAGENTA_TERRACOTTA.defaultBlockState();
	private static final BlockState PINK_TERRACOTTA = Blocks.PINK_TERRACOTTA.defaultBlockState();

	private static final BlockState[] RAINBOW_TERRACOTTA = new BlockState[]{RED_TERRACOTTA, ORANGE_TERRACOTTA, TERRACOTTA, YELLOW_TERRACOTTA, LIME_TERRACOTTA, GREEN_TERRACOTTA, CYAN_TERRACOTTA, LIGHT_BLUE_TERRACOTTA, BLUE_TERRACOTTA, PURPLE_TERRACOTTA, MAGENTA_TERRACOTTA};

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

	public static BlockState[] generateRainbowBands(RandomSource random)
	{
		List<BlockState> list = Lists.newArrayList();
		final boolean flag = random.nextBoolean();
		final int length = RAINBOW_TERRACOTTA.length;
		final int i = random.nextInt(length);

		for (int j = 0; j < 5; j++)
		{
			int k = 0;

			while (k < length)
			{
				if (k < length)
				{
					int l = k + i;

					if (l >= length)
					{
						l -= length;
					}

					for (int i1 = 2 - (random.nextInt(4) / 3); i1 > 0; i1--)
					{
						list.add(RAINBOW_TERRACOTTA[flag ? l : (length - l - 1)]);
					}
				}

				k++;
			}
		}

		return list.toArray(new BlockState[0]);
	}
}