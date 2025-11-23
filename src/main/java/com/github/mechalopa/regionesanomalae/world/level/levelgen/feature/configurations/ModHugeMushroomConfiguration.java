package com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.configurations;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.placement.CaveSurface;

public class ModHugeMushroomConfiguration implements FeatureConfiguration
{
	public static final Codec<ModHugeMushroomConfiguration> CODEC = RecordCodecBuilder.create(p -> p.group(
			BlockPredicate.CODEC.fieldOf("allowed_placement").forGetter(p1 -> p1.allowedPlacement),
			BlockStateProvider.CODEC.fieldOf("cap_provider").forGetter(p1 -> p1.capProvider),
			Codec.floatRange(0.0F, 1.0F).fieldOf("chance_of_taller_stem").orElse(1.0F / 12.0F).forGetter(p1 -> p1.chanceOfTallerStem),
			Codec.INT.fieldOf("foliage_radius").orElse(2).forGetter(p1 -> p1.foliageRadius),
			Codec.BOOL.fieldOf("planted").orElse(false).forGetter(p1 -> p1.planted),
			Codec.intRange(0, 32).fieldOf("stem_base_height").forGetter(p1 -> p1.stemBaseHeight),
			Codec.intRange(0, 24).fieldOf("stem_height_rand").forGetter(p1 -> p1.stemHeightRand),
			BlockStateProvider.CODEC.fieldOf("stem_provider").forGetter(p1 -> p1.stemProvider),
            CaveSurface.CODEC.fieldOf("surface").orElse(CaveSurface.FLOOR).forGetter(p1 -> p1.surface)
			).apply(p, ModHugeMushroomConfiguration::new));

	private final BlockPredicate allowedPlacement;
	private final BlockStateProvider capProvider;
	private final float chanceOfTallerStem;
	private final boolean planted;
	private final int foliageRadius;
	private final int stemBaseHeight;
	private final int stemHeightRand;
	private final BlockStateProvider stemProvider;
	private final CaveSurface surface;

	public ModHugeMushroomConfiguration(BlockPredicate allowedPlacement, BlockStateProvider capProvider, float chanceOfTallerStem, int foliageRadius, boolean planted, int stemBaseHeight, int stemHeightRand, BlockStateProvider stemProvider, CaveSurface surface)
	{
		this.allowedPlacement = allowedPlacement;
		this.capProvider = capProvider;
		this.chanceOfTallerStem = chanceOfTallerStem;
		this.foliageRadius = foliageRadius;
		this.planted = planted;
		this.stemBaseHeight = stemBaseHeight;
		this.stemHeightRand = stemHeightRand;
		this.stemProvider = stemProvider;
		this.surface = surface;
	}

	public BlockPredicate allowedPlacement()
	{
		return this.allowedPlacement;
	}

	public BlockStateProvider capProvider()
	{
		return this.capProvider;
	}

	public float chanceOfTallerStem()
	{
		return this.chanceOfTallerStem;
	}

	public int foliageRadius()
	{
		return this.foliageRadius;
	}

	public boolean planted()
	{
		return this.planted;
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

	public CaveSurface surface()
	{
		return this.surface;
	}
}