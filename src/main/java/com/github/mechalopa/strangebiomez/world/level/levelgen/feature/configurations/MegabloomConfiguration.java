package com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public class MegabloomConfiguration implements FeatureConfiguration
{
	public static final Codec<MegabloomConfiguration> CODEC = RecordCodecBuilder.create(p -> p.group(
			BlockStateProvider.CODEC.fieldOf("petal_provider").forGetter(p1 -> p1.petalProvider),
            Codec.intRange(0, 32).fieldOf("stem_base_height").forGetter(p1 -> p1.stemBaseHeight),
            Codec.intRange(0, 24).fieldOf("stem_height_rand").forGetter(p1 -> p1.stemHeightRand),
			BlockStateProvider.CODEC.fieldOf("stem_provider").forGetter(p1 -> p1.stemProvider)
			).apply(p, MegabloomConfiguration::new));

	private final BlockStateProvider petalProvider;
	private final int stemBaseHeight;
	private final int stemHeightRand;
	private final BlockStateProvider stemProvider;

	public MegabloomConfiguration(BlockStateProvider petalProvider, int stemBaseHeight, int stemHeightRand, BlockStateProvider stemProvider)
	{
		this.petalProvider = petalProvider;
		this.stemBaseHeight = stemBaseHeight;
		this.stemHeightRand = stemHeightRand;
		this.stemProvider = stemProvider;
	}

	public BlockStateProvider petalProvider()
	{
		return this.petalProvider;
	}

	public int stemBaseHeight()
	{
		return this.stemBaseHeight;
	}

	public int stemHeightRand()
	{
		return this.stemHeightRand;
	}

	public BlockStateProvider stemProvider()
	{
		return this.stemProvider;
	}
}