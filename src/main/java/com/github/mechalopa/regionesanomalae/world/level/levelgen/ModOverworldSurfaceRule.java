package com.github.mechalopa.regionesanomalae.world.level.levelgen;

import com.github.mechalopa.regionesanomalae.registry.ModBiomes;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.placement.CaveSurface;

public class ModOverworldSurfaceRule
{
	private static final SurfaceRules.RuleSource WHITE_TERRACOTTA = makeStateRule(Blocks.WHITE_TERRACOTTA);
	private static final SurfaceRules.RuleSource BLUE_TERRACOTTA = makeStateRule(Blocks.BLUE_TERRACOTTA);
	private static final SurfaceRules.RuleSource CYAN_TERRACOTTA = makeStateRule(Blocks.CYAN_TERRACOTTA);
	private static final SurfaceRules.RuleSource LIGHT_BLUE_TERRACOTTA = makeStateRule(Blocks.LIGHT_BLUE_TERRACOTTA);
	private static final SurfaceRules.RuleSource LIGHT_GRAY_TERRACOTTA = makeStateRule(Blocks.LIGHT_GRAY_TERRACOTTA);
	private static final SurfaceRules.RuleSource MAGENTA_TERRACOTTA = makeStateRule(Blocks.MAGENTA_TERRACOTTA);
	private static final SurfaceRules.RuleSource GRAVEL = makeStateRule(Blocks.GRAVEL);
	private static final SurfaceRules.RuleSource SAND = makeStateRule(Blocks.SAND);
	private static final SurfaceRules.RuleSource SANDSTONE = makeStateRule(Blocks.SANDSTONE);
	private static final SurfaceRules.RuleSource STONE = makeStateRule(Blocks.STONE);
	private static final SurfaceRules.RuleSource PODZOL = makeStateRule(Blocks.PODZOL);
	private static final SurfaceRules.RuleSource COARSE_DIRT = makeStateRule(Blocks.COARSE_DIRT);
	private static final SurfaceRules.RuleSource PACKED_ICE = makeStateRule(Blocks.PACKED_ICE);
	private static final SurfaceRules.RuleSource BLUE_ICE = makeStateRule(Blocks.BLUE_ICE);
	private static final SurfaceRules.RuleSource POWDER_SNOW = makeStateRule(Blocks.POWDER_SNOW);
	private static final SurfaceRules.RuleSource ICE = makeStateRule(Blocks.ICE);
	private static final SurfaceRules.RuleSource SOUL_SAND = makeStateRule(Blocks.SOUL_SAND);
	private static final SurfaceRules.RuleSource SOUL_SOIL = makeStateRule(Blocks.SOUL_SOIL);
	private static final SurfaceRules.RuleSource BASALT = makeStateRule(Blocks.BASALT);
	private static final SurfaceRules.RuleSource SMOOTH_BASALT = makeStateRule(Blocks.SMOOTH_BASALT);
	private static final SurfaceRules.RuleSource BLACKSTONE = makeStateRule(Blocks.BLACKSTONE);

	private static SurfaceRules.RuleSource makeStateRule(Block block)
	{
		return SurfaceRules.state(block.defaultBlockState());
	}

	private static SurfaceRules.ConditionSource surfaceNoiseAbove(double value)
	{
		return SurfaceRules.noiseCondition(Noises.SURFACE, value / 8.25D, Double.MAX_VALUE);
	}

	public static SurfaceRules.RuleSource eldritchBandlands()
	{
		return ModRuleSources.EldritchBandlands.INSTANCE;
	}

	public static SurfaceRules.RuleSource rules()
	{
		SurfaceRules.ConditionSource conditionsource = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(256), 0);
		SurfaceRules.ConditionSource conditionsource1 = SurfaceRules.yStartCheck(VerticalAnchor.absolute(63), -1);
		SurfaceRules.ConditionSource conditionsource2 = SurfaceRules.yStartCheck(VerticalAnchor.absolute(74), 1);
		SurfaceRules.ConditionSource conditionsource3 = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(63), 0);
		SurfaceRules.ConditionSource conditionsource4 = SurfaceRules.waterBlockCheck(-1, 0);
		SurfaceRules.ConditionSource conditionsource5 = SurfaceRules.waterStartCheck(-6, -1);
		SurfaceRules.ConditionSource conditionsource6 = SurfaceRules.noiseCondition(Noises.SURFACE, -0.909D, -0.5454D);
		SurfaceRules.ConditionSource conditionsource7 = SurfaceRules.noiseCondition(Noises.SURFACE, -0.1818D, 0.1818D);
		SurfaceRules.ConditionSource conditionsource8 = SurfaceRules.noiseCondition(Noises.SURFACE, 0.5454D, 0.909D);
		SurfaceRules.ConditionSource conditionsource9 = SurfaceRules.waterBlockCheck(0, 0);
		SurfaceRules.ConditionSource conditionsource10 = SurfaceRules.steep();
		SurfaceRules.RuleSource rulesource = SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, GRAVEL);
		SurfaceRules.RuleSource rulesource1 = SurfaceRules.sequence(SurfaceRules.ifTrue(SurfaceRules.ON_CEILING, SANDSTONE), SAND);
		SurfaceRules.RuleSource rulesource2 = SurfaceRules.sequence(SurfaceRules.ifTrue(SurfaceRules.ON_CEILING, STONE), GRAVEL);
		SurfaceRules.RuleSource rulesource3 = SurfaceRules.sequence(
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.VOLCANIC_PEAKS),
			SurfaceRules.sequence(
				SurfaceRules.ifTrue(conditionsource6, BLACKSTONE),
				SurfaceRules.ifTrue(conditionsource7, BASALT),
				SurfaceRules.ifTrue(conditionsource8, BASALT),
				SMOOTH_BASALT
			)),
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.SPIKY_REEFS), STONE)
		);
		SurfaceRules.RuleSource rulesource5 = SurfaceRules.sequence(
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.INSANE_PEAKS),
				SurfaceRules.sequence(
					SurfaceRules.ifTrue(conditionsource10, PACKED_ICE),
					SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.POWDER_SNOW, 0.48D, 0.52D), SurfaceRules.ifTrue(conditionsource9, POWDER_SNOW)),
					SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, -0.0625D, 0.025D), ICE),
					SurfaceRules.ifTrue(conditionsource9, PACKED_ICE)
				)
			),
			rulesource3,
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.BONEYARD),
				SurfaceRules.sequence(
					SurfaceRules.ifTrue(conditionsource6, rulesource2),
					SurfaceRules.ifTrue(conditionsource7, rulesource1),
					SurfaceRules.ifTrue(conditionsource8, rulesource2),
					SANDSTONE
				)
			),
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.HAUNTED_WOODS),
				SurfaceRules.sequence(
					SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, -0.3125D, -0.125D), SurfaceRules.ifTrue(conditionsource9, rulesource2)),
					SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, -0.0625D, 0.0125D), SurfaceRules.ifTrue(conditionsource9, SOUL_SOIL))
				)
			)
		);
		SurfaceRules.RuleSource rulesource6 = SurfaceRules.sequence(
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.INSANE_PEAKS),
				SurfaceRules.sequence(
					SurfaceRules.ifTrue(conditionsource10, PACKED_ICE),
					SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.POWDER_SNOW, 0.45D, 0.56D), SurfaceRules.ifTrue(conditionsource9, POWDER_SNOW)),
					SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, 0.0D, 0.025D), ICE),
					SurfaceRules.ifTrue(conditionsource9, PACKED_ICE)
				)
			),
			rulesource3,
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.BONEYARD),
				SurfaceRules.sequence(
					SurfaceRules.ifTrue(conditionsource6, rulesource2),
					SurfaceRules.ifTrue(conditionsource7, rulesource1),
					SurfaceRules.ifTrue(conditionsource8, rulesource2),
					SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, 0.0D, 0.0025D), rulesource1),
					SANDSTONE
				)
			),
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.HAUNTED_WOODS),
				SurfaceRules.sequence(
					SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, -0.325D, -0.25D), SurfaceRules.ifTrue(conditionsource9, rulesource)),
					SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, -0.1D, -0.0175D), SurfaceRules.ifTrue(conditionsource9, SOUL_SOIL)),
					SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, -0.0175D, 0.0125D), SurfaceRules.ifTrue(conditionsource9, SOUL_SAND)),
					SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, 0.0125D, 0.025D), SurfaceRules.ifTrue(conditionsource9, SOUL_SOIL)),
					SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, 0.25D, 0.375D), SurfaceRules.ifTrue(conditionsource9, PODZOL)),
					COARSE_DIRT
				)
			),
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.PUMPKIN_FIELDS), SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, -0.0125D, 0.0025D), COARSE_DIRT))
		);
		SurfaceRules.RuleSource rulesource7 = SurfaceRules.sequence(
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.ELDRITCH_VALLEY),
				SurfaceRules.sequence(
					SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR,
						SurfaceRules.sequence(
							SurfaceRules.ifTrue(conditionsource, BLUE_TERRACOTTA),
							SurfaceRules.ifTrue(conditionsource2,
								SurfaceRules.sequence(
									SurfaceRules.ifTrue(conditionsource6, CYAN_TERRACOTTA),
									SurfaceRules.ifTrue(conditionsource7, CYAN_TERRACOTTA),
									SurfaceRules.ifTrue(conditionsource8, CYAN_TERRACOTTA),
									eldritchBandlands()
								)
							),
							SurfaceRules.ifTrue(conditionsource4,
								SurfaceRules.sequence(
									SurfaceRules.ifTrue(SurfaceRules.ON_CEILING, SANDSTONE),
									SurfaceRules.ifTrue(surfaceNoiseAbove(1.75D), LIGHT_GRAY_TERRACOTTA),
									SurfaceRules.ifTrue(surfaceNoiseAbove(-0.5D), MAGENTA_TERRACOTTA),
									LIGHT_BLUE_TERRACOTTA
								)
							),
							SurfaceRules.ifTrue(SurfaceRules.not(SurfaceRules.hole()), BLUE_TERRACOTTA),
							SurfaceRules.ifTrue(conditionsource5, WHITE_TERRACOTTA),
							rulesource2
						)
					),
					SurfaceRules.ifTrue(conditionsource1,
						SurfaceRules.sequence(
							SurfaceRules.ifTrue(conditionsource3, SurfaceRules.ifTrue(SurfaceRules.not(conditionsource2), BLUE_TERRACOTTA)),
							eldritchBandlands()
						)
					),
					SurfaceRules.ifTrue(SurfaceRules.UNDER_FLOOR, SurfaceRules.ifTrue(conditionsource5, WHITE_TERRACOTTA))
				)
			),
			SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, SurfaceRules.ifTrue(conditionsource4, rulesource6)),
			SurfaceRules.ifTrue(conditionsource5,
				SurfaceRules.sequence(
					SurfaceRules.ifTrue(SurfaceRules.UNDER_FLOOR, rulesource5),
					SurfaceRules.ifTrue(SurfaceRules.VERY_DEEP_UNDER_FLOOR,
						SurfaceRules.sequence(
							rulesource3,
							SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.BONEYARD),
								SurfaceRules.sequence(
									SurfaceRules.ifTrue(conditionsource6, STONE),
									SurfaceRules.ifTrue(conditionsource8, STONE),
									SANDSTONE
								)
							)
						)
					)
				)
			),
			SurfaceRules.ifTrue(SurfaceRules.stoneDepthCheck(0, true, 12, CaveSurface.FLOOR), SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.INSANE_PEAKS), SurfaceRules.ifTrue(conditionsource5, BLUE_ICE))),
			SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.INSANE_PEAKS), STONE))
		);
		SurfaceRules.RuleSource rulesource8 = SurfaceRules.ifTrue(SurfaceRules.abovePreliminarySurface(), rulesource7);
		return SurfaceRules.sequence(rulesource8);
	}
}