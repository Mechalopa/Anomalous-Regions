package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public class BicolorMegabloomConfiguration implements IMegabloomConfiguration
{
	public static final Codec<BicolorMegabloomConfiguration> CODEC = RecordCodecBuilder.create(p -> p.group(
			BlockPredicate.CODEC.fieldOf("allowed_placement").forGetter(p1 -> p1.allowedPlacement),
			Codec.floatRange(0.0F, 1.0F).fieldOf("beehive_probability").orElse(0.0F).forGetter(p1 -> p1.beehiveProbability),
			BlockStateProvider.CODEC.fieldOf("petal_provider_a").forGetter(p1 -> p1.petalProviderA),
			BlockStateProvider.CODEC.fieldOf("petal_provider_b").forGetter(p1 -> p1.petalProviderB),
			Codec.intRange(0, 32).fieldOf("stem_base_height").forGetter(p1 -> p1.stemBaseHeight),
			Codec.intRange(0, 24).fieldOf("stem_height_rand").forGetter(p1 -> p1.stemHeightRand),
			BlockStateProvider.CODEC.fieldOf("stem_provider").forGetter(p1 -> p1.stemProvider)
			).apply(p, BicolorMegabloomConfiguration::new));

	private final BlockPredicate allowedPlacement;
	private final float beehiveProbability;
	private final BlockStateProvider petalProviderA;
	private final BlockStateProvider petalProviderB;
	private final int stemBaseHeight;
	private final int stemHeightRand;
	private final BlockStateProvider stemProvider;

	public BicolorMegabloomConfiguration(BlockPredicate allowedPlacement, float beehiveProbability, BlockStateProvider petalProviderA, BlockStateProvider petalProviderB, int stemBaseHeight, int stemHeightRand, BlockStateProvider stemProvider)
	{
		this.allowedPlacement = allowedPlacement;
		this.beehiveProbability = beehiveProbability;
		this.petalProviderA = petalProviderA;
		this.petalProviderB = petalProviderB;
		this.stemBaseHeight = stemBaseHeight;
		this.stemHeightRand = stemHeightRand;
		this.stemProvider = stemProvider;
	}

	@Override
	public BlockPredicate allowedPlacement()
	{
		return this.allowedPlacement;
	}

	@Override
	public float beehiveProbability()
	{
		return this.beehiveProbability;
	}

	@Override
	public BlockStateProvider petalProvider(boolean flag)
	{
		return flag ? this.petalProviderB() : this.petalProviderA();
	}

	public BlockStateProvider petalProviderA()
	{
		return this.petalProviderA;
	}

	public BlockStateProvider petalProviderB()
	{
		return this.petalProviderB;
	}

	@Override
	public int stemBaseHeight()
	{
		return this.stemBaseHeight;
	}

	@Override
	public int stemHeightRand()
	{
		return this.stemHeightRand;
	}

	@Override
	public BlockStateProvider stemProvider()
	{
		return this.stemProvider;
	}
}