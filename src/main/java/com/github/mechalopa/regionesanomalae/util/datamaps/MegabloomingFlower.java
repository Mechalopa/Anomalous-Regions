package com.github.mechalopa.regionesanomalae.util.datamaps;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

public record MegabloomingFlower(float chance, ResourceKey<ConfiguredFeature<?, ?>> megabloomFeature)
{
	public static final Codec<MegabloomingFlower> CODEC = RecordCodecBuilder.create(p -> p.group(
			Codec.floatRange(0.0F, 1.0F).fieldOf("chance").forGetter(MegabloomingFlower::chance),
			ResourceKey.codec(Registries.CONFIGURED_FEATURE).fieldOf("megabloom_feature").forGetter(MegabloomingFlower::megabloomFeature)
			).apply(p, MegabloomingFlower::new));
}