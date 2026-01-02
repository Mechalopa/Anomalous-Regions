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
	private static final SurfaceRules.RuleSource LIGHT_GRAY_TERRACOTTA = makeStateRule(Blocks.LIGHT_GRAY_TERRACOTTA);
	private static final SurfaceRules.RuleSource CYAN_TERRACOTTA = makeStateRule(Blocks.CYAN_TERRACOTTA);
	private static final SurfaceRules.RuleSource LIGHT_BLUE_TERRACOTTA = makeStateRule(Blocks.LIGHT_BLUE_TERRACOTTA);
	private static final SurfaceRules.RuleSource BLUE_TERRACOTTA = makeStateRule(Blocks.BLUE_TERRACOTTA);
	private static final SurfaceRules.RuleSource MAGENTA_TERRACOTTA = makeStateRule(Blocks.MAGENTA_TERRACOTTA);
	private static final SurfaceRules.RuleSource GRASS_BLOCK = makeStateRule(Blocks.GRASS_BLOCK);
	private static final SurfaceRules.RuleSource GRAVEL = makeStateRule(Blocks.GRAVEL);
	private static final SurfaceRules.RuleSource SAND = makeStateRule(Blocks.SAND);
	private static final SurfaceRules.RuleSource SANDSTONE = makeStateRule(Blocks.SANDSTONE);
	private static final SurfaceRules.RuleSource STONE = makeStateRule(Blocks.STONE);
	private static final SurfaceRules.RuleSource DIRT = makeStateRule(Blocks.DIRT);
	private static final SurfaceRules.RuleSource PODZOL = makeStateRule(Blocks.PODZOL);
	private static final SurfaceRules.RuleSource COARSE_DIRT = makeStateRule(Blocks.COARSE_DIRT);
	private static final SurfaceRules.RuleSource PACKED_MUD = makeStateRule(Blocks.PACKED_MUD);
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
		return ModSurfaceRules.EldritchBandlands.INSTANCE;
	}

	public static SurfaceRules.RuleSource rainbowBandlands()
	{
		return ModSurfaceRules.RainbowBandlands.INSTANCE;
	}

	private static SurfaceRules.RuleSource goodlandsGrassBlockRule(SurfaceRules.ConditionSource condition, SurfaceRules.ConditionSource condition1, SurfaceRules.ConditionSource condition2, SurfaceRules.ConditionSource condition3, SurfaceRules.ConditionSource condition4, SurfaceRules.RuleSource ruleSource)
	{
		return SurfaceRules.ifTrue(condition, SurfaceRules.ifTrue(SurfaceRules.not(condition1), SurfaceRules.sequence(SurfaceRules.ifTrue(condition2, ruleSource), SurfaceRules.ifTrue(condition3, ruleSource), SurfaceRules.ifTrue(condition4, ruleSource))));
	}

	public static SurfaceRules.RuleSource rules()
	{
		SurfaceRules.ConditionSource yBlockCheckCondition = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(256), 0);
		SurfaceRules.ConditionSource yBlockCheckCondition1 = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(63), 0);
		SurfaceRules.ConditionSource goodlandsYBlockCheckCondition = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(61), 2);
		SurfaceRules.ConditionSource goodlandsYBlockCheckCondition1 = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(65), 2);
		SurfaceRules.ConditionSource goodlandsYBlockCheckCondition2 = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(77), 2);
		SurfaceRules.ConditionSource goodlandsYBlockCheckCondition3 = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(81), 2);
		SurfaceRules.ConditionSource goodlandsYBlockCheckCondition4 = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(93), 2);
		SurfaceRules.ConditionSource goodlandsYBlockCheckCondition5 = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(97), 2);
		SurfaceRules.ConditionSource goodlandsYBlockCheckCondition6 = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(109), 2);
		SurfaceRules.ConditionSource goodlandsYBlockCheckCondition7 = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(113), 2);
		SurfaceRules.ConditionSource goodlandsYBlockCheckCondition8 = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(125), 2);
		SurfaceRules.ConditionSource yStartCheckCondition = SurfaceRules.yStartCheck(VerticalAnchor.absolute(63), -1);
		SurfaceRules.ConditionSource yStartCheckCondition1 = SurfaceRules.yStartCheck(VerticalAnchor.absolute(74), 1);
		SurfaceRules.ConditionSource waterBlockCheckCondition = SurfaceRules.waterBlockCheck(0, 0);
		SurfaceRules.ConditionSource waterBlockCheckCondition1 = SurfaceRules.waterBlockCheck(-1, 0);
		SurfaceRules.ConditionSource waterBlockCheckCondition2 = SurfaceRules.waterStartCheck(-6, -1);
		SurfaceRules.ConditionSource surfaceNoiseCondition = SurfaceRules.noiseCondition(Noises.SURFACE, -0.909D, -0.5454D);
		SurfaceRules.ConditionSource surfaceNoiseCondition1 = SurfaceRules.noiseCondition(Noises.SURFACE, -0.1818D, 0.1818D);
		SurfaceRules.ConditionSource surfaceNoiseCondition2 = SurfaceRules.noiseCondition(Noises.SURFACE, 0.5454D, 0.909D);
		SurfaceRules.ConditionSource secondarySurfaceNoiseCondition = SurfaceRules.noiseCondition(Noises.SURFACE_SECONDARY, -0.5454D, -0.1818D);
		SurfaceRules.ConditionSource secondarySurfaceNoiseCondition1 = SurfaceRules.noiseCondition(Noises.SURFACE_SECONDARY, 0.1818D, 0.5454D);
		SurfaceRules.ConditionSource steepCondition = SurfaceRules.steep();
        SurfaceRules.RuleSource grassBlockRule = SurfaceRules.sequence(SurfaceRules.ifTrue(waterBlockCheckCondition, GRASS_BLOCK), DIRT);
		SurfaceRules.RuleSource sandRule = SurfaceRules.sequence(SurfaceRules.ifTrue(SurfaceRules.ON_CEILING, SANDSTONE), SAND);
		SurfaceRules.RuleSource gravelRule = SurfaceRules.sequence(SurfaceRules.ifTrue(SurfaceRules.ON_CEILING, STONE), GRAVEL);
		SurfaceRules.RuleSource floorGravelRule = SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, SurfaceRules.ifTrue(SurfaceRules.not(SurfaceRules.ON_CEILING), GRAVEL));
		SurfaceRules.RuleSource packedMudRule = SurfaceRules.ifTrue(waterBlockCheckCondition, PACKED_MUD);
		SurfaceRules.RuleSource biomeRule = SurfaceRules.sequence(
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.VOLCANIC_PEAKS),
				SurfaceRules.sequence(
					SurfaceRules.ifTrue(surfaceNoiseCondition, BLACKSTONE),
					SurfaceRules.ifTrue(surfaceNoiseCondition1, BASALT),
					SurfaceRules.ifTrue(surfaceNoiseCondition2, BASALT),
					SMOOTH_BASALT
				)
			),
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.BONEYARD),
				SurfaceRules.sequence(
					SurfaceRules.ifTrue(surfaceNoiseCondition, gravelRule),
					SurfaceRules.ifTrue(surfaceNoiseCondition1,
						SurfaceRules.sequence(
							SurfaceRules.ifTrue(secondarySurfaceNoiseCondition1, SANDSTONE),
							sandRule
						)
					),
					SurfaceRules.ifTrue(surfaceNoiseCondition2, gravelRule),
					LIGHT_GRAY_TERRACOTTA
				)
			),
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.SPIKY_REEFS), STONE)
		);
		SurfaceRules.RuleSource biomeRule1 = SurfaceRules.sequence(
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.INSANE_PEAKS),
				SurfaceRules.sequence(
					SurfaceRules.ifTrue(steepCondition, PACKED_ICE),
					SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.POWDER_SNOW, 0.48D, 0.52D), SurfaceRules.ifTrue(waterBlockCheckCondition, POWDER_SNOW)),
					SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, -0.0625D, 0.025D), ICE),
					SurfaceRules.ifTrue(waterBlockCheckCondition, PACKED_ICE)
				)
			),
			biomeRule,
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.ABANDONED_FIELDS),
				SurfaceRules.sequence(
					SurfaceRules.ifTrue(surfaceNoiseCondition1, DIRT),
					SurfaceRules.ifTrue(secondarySurfaceNoiseCondition1, packedMudRule),
					DIRT
				)
			),
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.HAUNTED_WOODS), SurfaceRules.ifTrue(waterBlockCheckCondition,
				SurfaceRules.sequence(
					SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, -0.3125D, -0.125D), gravelRule),
					SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, -0.0625D, 0.0125D), SOUL_SOIL)
				)
			))
		);
		SurfaceRules.RuleSource biomeRule2 = SurfaceRules.sequence(
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.INSANE_PEAKS),
				SurfaceRules.sequence(
					SurfaceRules.ifTrue(steepCondition, PACKED_ICE),
					SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.POWDER_SNOW, 0.45D, 0.56D), SurfaceRules.ifTrue(waterBlockCheckCondition, POWDER_SNOW)),
					SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, 0.0D, 0.025D), ICE),
					SurfaceRules.ifTrue(waterBlockCheckCondition, PACKED_ICE)
				)
			),
			biomeRule,
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.ABANDONED_FIELDS),
				SurfaceRules.sequence(
					SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, -0.275D, -0.25D), packedMudRule),
					SurfaceRules.ifTrue(surfaceNoiseCondition1,
						SurfaceRules.sequence(
							SurfaceRules.ifTrue(waterBlockCheckCondition, SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, -0.025D, -0.0125D), floorGravelRule)),
							COARSE_DIRT
						)
					),
					SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, -0.0125D, 0.025D), COARSE_DIRT),
					SurfaceRules.ifTrue(secondarySurfaceNoiseCondition1, packedMudRule),
					grassBlockRule
				)
			),
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.UMBRAL_FOREST),
				SurfaceRules.sequence(
					SurfaceRules.ifTrue(surfaceNoiseCondition, COARSE_DIRT),
					SurfaceRules.ifTrue(surfaceNoiseCondition2, COARSE_DIRT),
					SurfaceRules.ifTrue(secondarySurfaceNoiseCondition, COARSE_DIRT),
					SurfaceRules.ifTrue(secondarySurfaceNoiseCondition1, COARSE_DIRT),
					grassBlockRule
				)
			),
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.HAUNTED_WOODS),
				SurfaceRules.sequence(
					SurfaceRules.ifTrue(waterBlockCheckCondition,
						SurfaceRules.sequence(
							SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, -0.325D, -0.25D), floorGravelRule),
							SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, -0.1D, -0.0175D), SOUL_SOIL),
							SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, -0.0175D, 0.0125D), SOUL_SAND),
							SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, 0.0125D, 0.025D), SOUL_SOIL),
							SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, 0.25D, 0.375D), PODZOL)
						)
					),
					COARSE_DIRT
				)
			),
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.PUMPKIN_PATCHES), SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.ICE, -0.0125D, 0.0025D), COARSE_DIRT))
		);
		SurfaceRules.RuleSource biomeRule3 = SurfaceRules.sequence(
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.ELDRITCH_VALLEY),
				SurfaceRules.sequence(
					SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR,
						SurfaceRules.sequence(
							SurfaceRules.ifTrue(yBlockCheckCondition, BLUE_TERRACOTTA),
							SurfaceRules.ifTrue(yStartCheckCondition1,
								SurfaceRules.sequence(
									SurfaceRules.ifTrue(surfaceNoiseCondition, CYAN_TERRACOTTA),
									SurfaceRules.ifTrue(surfaceNoiseCondition1, CYAN_TERRACOTTA),
									SurfaceRules.ifTrue(surfaceNoiseCondition2, CYAN_TERRACOTTA),
									eldritchBandlands()
								)
							),
							SurfaceRules.ifTrue(waterBlockCheckCondition1,
								SurfaceRules.sequence(
									SurfaceRules.ifTrue(SurfaceRules.ON_CEILING, SANDSTONE),
									SurfaceRules.ifTrue(surfaceNoiseAbove(1.75D), LIGHT_GRAY_TERRACOTTA),
									SurfaceRules.ifTrue(surfaceNoiseAbove(-0.5D), MAGENTA_TERRACOTTA),
									LIGHT_BLUE_TERRACOTTA
								)
							),
							SurfaceRules.ifTrue(SurfaceRules.not(SurfaceRules.hole()), BLUE_TERRACOTTA),
							SurfaceRules.ifTrue(waterBlockCheckCondition2, WHITE_TERRACOTTA),
							gravelRule
						)
					),
					SurfaceRules.ifTrue(yStartCheckCondition,
						SurfaceRules.sequence(
							SurfaceRules.ifTrue(yBlockCheckCondition1, SurfaceRules.ifTrue(SurfaceRules.not(yStartCheckCondition1), BLUE_TERRACOTTA)),
							eldritchBandlands()
						)
					),
					SurfaceRules.ifTrue(SurfaceRules.UNDER_FLOOR, SurfaceRules.ifTrue(waterBlockCheckCondition2, WHITE_TERRACOTTA))
				)
			),
			SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.GOODLANDS),
				SurfaceRules.sequence(
					SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR,
						SurfaceRules.sequence(
							goodlandsGrassBlockRule(goodlandsYBlockCheckCondition, goodlandsYBlockCheckCondition1, surfaceNoiseCondition, surfaceNoiseCondition1, surfaceNoiseCondition2, grassBlockRule),
							goodlandsGrassBlockRule(goodlandsYBlockCheckCondition2, goodlandsYBlockCheckCondition3, surfaceNoiseCondition, surfaceNoiseCondition1, surfaceNoiseCondition2, grassBlockRule),
							goodlandsGrassBlockRule(goodlandsYBlockCheckCondition4, goodlandsYBlockCheckCondition5, surfaceNoiseCondition, surfaceNoiseCondition1, surfaceNoiseCondition2, grassBlockRule),
							goodlandsGrassBlockRule(goodlandsYBlockCheckCondition6, goodlandsYBlockCheckCondition7, surfaceNoiseCondition, surfaceNoiseCondition1, surfaceNoiseCondition2, grassBlockRule),
							SurfaceRules.ifTrue(goodlandsYBlockCheckCondition8,
								SurfaceRules.sequence(
									SurfaceRules.ifTrue(surfaceNoiseCondition, grassBlockRule),
									SurfaceRules.ifTrue(surfaceNoiseCondition1, grassBlockRule),
									SurfaceRules.ifTrue(surfaceNoiseCondition2, grassBlockRule)
								)
							),
							SurfaceRules.ifTrue(SurfaceRules.not(SurfaceRules.hole()), rainbowBandlands()),
							SurfaceRules.ifTrue(waterBlockCheckCondition2, rainbowBandlands()),
							gravelRule
						)
					),
					SurfaceRules.ifTrue(yStartCheckCondition, rainbowBandlands()),
					SurfaceRules.ifTrue(SurfaceRules.UNDER_FLOOR, SurfaceRules.ifTrue(waterBlockCheckCondition2, rainbowBandlands()))
				)
			),
			SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, SurfaceRules.ifTrue(waterBlockCheckCondition1, biomeRule2)),
			SurfaceRules.ifTrue(waterBlockCheckCondition2,
				SurfaceRules.sequence(
					SurfaceRules.ifTrue(SurfaceRules.UNDER_FLOOR, biomeRule1),
					SurfaceRules.ifTrue(SurfaceRules.VERY_DEEP_UNDER_FLOOR,
						SurfaceRules.sequence(
							biomeRule,
							SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.BONEYARD),
								SurfaceRules.sequence(
									SurfaceRules.ifTrue(surfaceNoiseCondition, STONE),
									SurfaceRules.ifTrue(surfaceNoiseCondition1, SANDSTONE),
									SurfaceRules.ifTrue(surfaceNoiseCondition2, STONE),
									LIGHT_GRAY_TERRACOTTA
								)
							)
						)
					)
				)
			),
			SurfaceRules.ifTrue(SurfaceRules.stoneDepthCheck(0, true, 12, CaveSurface.FLOOR), SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.INSANE_PEAKS), SurfaceRules.ifTrue(waterBlockCheckCondition2, BLUE_ICE))),
			SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.INSANE_PEAKS), STONE))
		);
		return SurfaceRules.ifTrue(SurfaceRules.abovePreliminarySurface(), biomeRule3);
	}
}