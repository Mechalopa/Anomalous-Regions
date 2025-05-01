package com.github.mechalopa.strangebiomez;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

public class ModConfigs
{
	private static final ModConfigSpec.Builder SERVER_BUILDER = new ModConfigSpec.Builder();
	public static ModConfigSpec SERVER_CONFIG;

//	public static ModConfigSpec.IntValue ELDRITCH_VALLEY_WEIGHT;
//	public static ModConfigSpec.IntValue MAGICAL_FOREST_WEIGHT;
//	public static ModConfigSpec.IntValue SUBTERRANEAN_DEN_WEIGHT;

	public static ModConfigSpec.DoubleValue GLOWCAP_GROW_CHANCE;
	public static ModConfigSpec.DoubleValue SILVER_SPROUTS_INFESTED_EFFECT_CHANCE;
	public static ModConfigSpec.DoubleValue TWISTING_DEAD_BUSH_CONVERT_CHANCE;
	public static ModConfigSpec.BooleanValue ADDITIONAL_WANDERER_TRADES;

	static
	{
//		SERVER_BUILDER.push("biomeWeight");

//		ELDRITCH_VALLEY_WEIGHT = SERVER_BUILDER.defineInRange("eldritchValleyReplaceProportion", 2, 0, Integer.MAX_VALUE);
//		MAGICAL_FOREST_WEIGHT = SERVER_BUILDER.defineInRange("magicalForestReplaceProportion", 1, 0, Integer.MAX_VALUE);
//		SUBTERRANEAN_DEN_WEIGHT = SERVER_BUILDER.defineInRange("subterraneanDenReplaceProportion", 2, 0, Integer.MAX_VALUE);

//		SERVER_BUILDER.pop();

		SERVER_BUILDER.push("general");

		GLOWCAP_GROW_CHANCE = SERVER_BUILDER.defineInRange("glowcapGrowChance", 1.0D, 0.0D, 1.0D);
		SILVER_SPROUTS_INFESTED_EFFECT_CHANCE = SERVER_BUILDER.defineInRange("silverSproutsInfestedEffectChance", 0.3D, 0.0D, 1.0D);
		TWISTING_DEAD_BUSH_CONVERT_CHANCE = SERVER_BUILDER.defineInRange("twistingDeadBushConvertChance", 1.0D, 0.0D, 1.0D);
		ADDITIONAL_WANDERER_TRADES = SERVER_BUILDER.define("additionalWandererTrades", true);

		SERVER_BUILDER.pop();

		SERVER_CONFIG = SERVER_BUILDER.build();
	}

	public static class cachedServer
	{
//		public static int ELDRITCH_VALLEY_WEIGHT;
//		public static int MAGICAL_FOREST_WEIGHT;
//		public static int SUBTERRANEAN_DEN_WEIGHT;

		public static double GLOWCAP_GROW_CHANCE;
		public static double SILVER_SPROUTS_INFESTED_EFFECT_CHANCE;
		public static double TWISTING_DEAD_BUSH_CONVERT_CHANCE;
		public static boolean ADDITIONAL_WANDERER_TRADES;

		public static void refresh()
		{
//			ELDRITCH_VALLEY_WEIGHT = ModConfigs.ELDRITCH_VALLEY_WEIGHT.get();
//			MAGICAL_FOREST_WEIGHT = ModConfigs.MAGICAL_FOREST_WEIGHT.get();
//			SUBTERRANEAN_DEN_WEIGHT = ModConfigs.SUBTERRANEAN_DEN_WEIGHT.get();

			GLOWCAP_GROW_CHANCE = ModConfigs.GLOWCAP_GROW_CHANCE.get();
			SILVER_SPROUTS_INFESTED_EFFECT_CHANCE = ModConfigs.SILVER_SPROUTS_INFESTED_EFFECT_CHANCE.get();
			TWISTING_DEAD_BUSH_CONVERT_CHANCE = ModConfigs.TWISTING_DEAD_BUSH_CONVERT_CHANCE.get();
			ADDITIONAL_WANDERER_TRADES = ModConfigs.ADDITIONAL_WANDERER_TRADES.get();
		}
	}

	@SubscribeEvent
	public static void loadConfig(final ModConfigEvent event)
	{
		if (event.getConfig().getSpec() == SERVER_CONFIG)
		{
			cachedServer.refresh();
		}
	}
}