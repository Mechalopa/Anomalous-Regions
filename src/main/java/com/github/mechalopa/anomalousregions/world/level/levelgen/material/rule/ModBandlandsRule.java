package com.github.mechalopa.anomalousregions.world.level.levelgen.material.rule;

import java.util.Arrays;

import com.github.mechalopa.anomalousregions.mixin.MaterialRuleContextAccessor;
import com.github.mechalopa.anomalousregions.mixin.MaterialSystemAccessor;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.material.MaterialRuleContext;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.material.rule.RuleEvaluator;
import net.minecraft.world.level.levelgen.synth.Noise;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

public record ModBandlandsRule(double amplitude, BlockState base, BlockState element1, BlockState element2, BlockState element3, BlockState element4, BlockState element5, BlockState element6, ResourceKey<NormalNoise> noise) implements MaterialRule
{
	public static final MapCodec<ModBandlandsRule> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
			Codec.doubleRange(0.0D, 1000.0D).fieldOf("amplitude").forGetter(ModBandlandsRule::amplitude),
			BlockState.CODEC.fieldOf("base").forGetter(ModBandlandsRule::base),
			BlockState.CODEC.fieldOf("element_1").forGetter(ModBandlandsRule::element1),
			BlockState.CODEC.fieldOf("element_2").forGetter(ModBandlandsRule::element2),
			BlockState.CODEC.fieldOf("element_3").forGetter(ModBandlandsRule::element3),
			BlockState.CODEC.fieldOf("element_4").forGetter(ModBandlandsRule::element4),
			BlockState.CODEC.fieldOf("element_5").forGetter(ModBandlandsRule::element5),
			BlockState.CODEC.fieldOf("element_6").forGetter(ModBandlandsRule::element6),
			ResourceKey.codec(Registries.NOISE).fieldOf("noise").forGetter(ModBandlandsRule::noise)
			).apply(i, ModBandlandsRule::new));

	@Override
	public MapCodec<ModBandlandsRule> codec()
	{
		return CODEC;
	}

	@Override
	public RuleEvaluator compile(MaterialRuleContext context)
	{
		if (context != null)
		{
			MaterialRuleContextAccessor contextAccessor = ((MaterialRuleContextAccessor)(Object)context);

			if (contextAccessor.anomalousregions$system() != null && contextAccessor.anomalousregions$randomState() != null)
			{
				MaterialSystemAccessor systemAccessor = ((MaterialSystemAccessor)(Object)contextAccessor.anomalousregions$system());
				
				if (systemAccessor.anomalousregions$noiseRandom() != null)
				{
					BlockState[] bands = generateBands(systemAccessor.anomalousregions$noiseRandom().fromHashOf(Identifier.withDefaultNamespace("clay_bands")), this.base(), this.element1(), this.element2(), this.element3(), this.element4(), this.element5(), this.element6());
					Noise noise = contextAccessor.anomalousregions$randomState().getOrCreateNoise(this.noise());
					return (x, y, z) -> this.getBand(context, x, y, z, bands, noise, this.amplitude());
				}
			}
		}

		return this::getBand;
	}

	private BlockState getBand(int worldX, int y, int worldZ)
	{
		return this.base();
	}

	private BlockState getBand(MaterialRuleContext context, int worldX, int y, int worldZ, BlockState[] bands, Noise noise, double scale)
	{
		int i = (y + ((int)Math.round(noise.get(worldX, 0.0D, worldZ) * scale)) + bands.length) % bands.length;

		if (i < 0)
		{
			i += bands.length;
		}

		return bands[i];
	}

	private static BlockState[] generateBands(RandomSource random, BlockState base, BlockState element1, BlockState element2, BlockState element3, BlockState element4, BlockState element5, BlockState element6)
	{
		BlockState[] bands = new BlockState[192];
		Arrays.fill(bands, base);

		for (int i = 0; i < bands.length; i++)
		{
			i += random.nextInt(5) + 1;

			if (i < bands.length)
			{
				bands[i] = element1;
			}
		}

		makeBands(random, bands, 1, element2);
		makeBands(random, bands, 2, element3);
		makeBands(random, bands, 1, element4);
		final int bandCount = random.nextIntBetweenInclusive(9, 15);
		int j = 0;

		for (int start = 0; j < bandCount && start < bands.length; start += random.nextInt(16) + 4)
		{
			bands[start] = element5;

			if (start - 1 > 0 && random.nextBoolean())
			{
				bands[start - 1] = element6;
			}

			if (start + 1 < bands.length && random.nextBoolean())
			{
				bands[start + 1] = element6;
			}

			j++;
		}

		return bands;
	}

	private static void makeBands(RandomSource random, BlockState[] bands, int baseWidth, BlockState state)
	{
		final int bandCount = random.nextIntBetweenInclusive(6, 15);

		for (int j = 0; j < bandCount; j++)
		{
			final int width = baseWidth + random.nextInt(3);
			final int start = random.nextInt(bands.length);

			for (int p = 0; start + p < bands.length && p < width; p++)
			{
				bands[start + p] = state;
			}
		}
	}
}