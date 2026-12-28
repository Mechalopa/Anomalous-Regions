package com.github.mechalopa.anomalousregions.world.level.levelgen.material.rule;

import java.util.Arrays;

import javax.annotation.Nonnull;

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
import net.minecraft.world.level.levelgen.PositionalRandomFactory;
import net.minecraft.world.level.levelgen.material.MaterialRuleContext;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.material.rule.RuleEvaluator;
import net.minecraft.world.level.levelgen.synth.Noise;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

public record EldritchBandsRule(BlockState base, BlockState element1, BlockState element2, BlockState element3, BlockState element4, BlockState element5, BlockState element6, ResourceKey<NormalNoise> noise, double scale) implements MaterialRule
{
	public static final MapCodec<EldritchBandsRule> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
			BlockState.CODEC.fieldOf("base").forGetter(EldritchBandsRule::base),
			BlockState.CODEC.fieldOf("element_1").forGetter(EldritchBandsRule::element1),
			BlockState.CODEC.fieldOf("element_2").forGetter(EldritchBandsRule::element2),
			BlockState.CODEC.fieldOf("element_3").forGetter(EldritchBandsRule::element3),
			BlockState.CODEC.fieldOf("element_4").forGetter(EldritchBandsRule::element4),
			BlockState.CODEC.fieldOf("element_5").forGetter(EldritchBandsRule::element5),
			BlockState.CODEC.fieldOf("element_6").forGetter(EldritchBandsRule::element6),
            ResourceKey.codec(Registries.NOISE).fieldOf("noise").forGetter(EldritchBandsRule::noise),
			Codec.doubleRange(-1000.0D, 1000.0D).fieldOf("scale").forGetter(EldritchBandsRule::scale)
			).apply(i, EldritchBandsRule::new));

	@Override
	public MapCodec<EldritchBandsRule> codec()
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
					BlockState[] bands = generateEldritchBands(getClayBandsNoiseRandomSource(systemAccessor.anomalousregions$noiseRandom()), this.base(), this.element1(), this.element2(), this.element3(), this.element4(), this.element5(), this.element6());
					Noise noise = contextAccessor.anomalousregions$randomState().getOrCreateNoise(this.noise());
					return (x, y, z) -> this.getBand(context, x, y, z, bands, noise, this.scale());
				}
			}
		}

		return this::getBand;
	}

	private static RandomSource getClayBandsNoiseRandomSource(@Nonnull PositionalRandomFactory noiseRandom)
	{
		return noiseRandom.fromHashOf(Identifier.withDefaultNamespace("clay_bands"));
	}

	private BlockState getBand(int x, int y, int z)
	{
		return this.base();
	}

	private BlockState getBand(MaterialRuleContext context, int x, int y, int z, BlockState[] bands, Noise noise, double scale)
	{
		int i = (y + ((int)Math.round(noise.get(x, 0.0D, z) * scale)) + bands.length) % bands.length;

		if (i < 0)
		{
			i += bands.length;
		}

		return bands[i];
	}

	private static BlockState[] generateEldritchBands(RandomSource random, BlockState base, BlockState element1, BlockState element2, BlockState element3, BlockState element4, BlockState element5, BlockState element6)
	{
		BlockState[] bands = new BlockState[192];
		Arrays.fill(bands, base);

		for (int k = 0; k < bands.length; k++)
		{
			k += random.nextInt(5) + 1;

			if (k < bands.length)
			{
				bands[k] = element1;
			}
		}

		makeEldritchBands(random, bands, 1, element2);
		makeEldritchBands(random, bands, 2, element3);
		makeEldritchBands(random, bands, 1, element4);
		int l = random.nextIntBetweenInclusive(9, 15);
		int i = 0;

		for (int j = 0; i < l && j < bands.length; j += random.nextInt(16) + 4)
		{
			bands[j] = element5;

			if (j - 1 > 0 && random.nextBoolean())
			{
				bands[j - 1] = element6;
			}

			if (j + 1 < bands.length && random.nextBoolean())
			{
				bands[j + 1] = element6;
			}

			i++;
		}

		return bands;
	}

	private static void makeEldritchBands(RandomSource random, BlockState[] output, int minSize, BlockState state)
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