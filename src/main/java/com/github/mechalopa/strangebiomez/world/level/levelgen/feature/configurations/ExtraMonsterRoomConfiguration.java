package com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

@Deprecated(forRemoval = true)
public class ExtraMonsterRoomConfiguration implements FeatureConfiguration
{
	public static final Codec<ExtraMonsterRoomConfiguration> CODEC = RecordCodecBuilder.create(p -> p.group(
			Codec.intRange(0, 8).fieldOf("chest_count").forGetter(p1 -> p1.chestCount),
			Codec.floatRange(0.0F, 1.0F).fieldOf("double_spawner_chance").forGetter(p1 -> p1.doubleSpawnerChance),
			BlockStateProvider.CODEC.fieldOf("floor_provider").forGetter(p1 -> p1.floorProvider),
			Codec.floatRange(0.0F, 1.0F).fieldOf("suspicious_gravel_chance").forGetter(p1 -> p1.suspiciousGravelChance),
			BlockStateProvider.CODEC.fieldOf("wall_provider").forGetter(p1 -> p1.wallProvider)
			).apply(p, ExtraMonsterRoomConfiguration::new));

	private final int chestCount;
	private final float doubleSpawnerChance;
	private final BlockStateProvider floorProvider;
	private final float suspiciousGravelChance;
	private final BlockStateProvider wallProvider;

	public ExtraMonsterRoomConfiguration(int chestCount, float doubleSpawnerChance, BlockStateProvider floorProvider, float suspiciousGravelChance, BlockStateProvider wallProvider)
	{
		this.chestCount = chestCount;
		this.doubleSpawnerChance = doubleSpawnerChance;
		this.floorProvider = floorProvider;
		this.suspiciousGravelChance = suspiciousGravelChance;
		this.wallProvider = wallProvider;
	}

	public int chestCount()
	{
		return this.chestCount;
	}

	public float doubleSpawnerChance()
	{
		return this.doubleSpawnerChance;
	}

	public BlockStateProvider floorProvider()
	{
		return this.floorProvider;
	}

	public float suspiciousGravelChance()
	{
		return this.suspiciousGravelChance;
	}

	public BlockStateProvider wallProvider()
	{
		return this.wallProvider;
	}
}