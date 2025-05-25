package com.github.mechalopa.strangebiomez;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

public class ModConfigs
{
	private static final ModConfigSpec.Builder SERVER_BUILDER = new ModConfigSpec.Builder();
	public static ModConfigSpec SERVER_CONFIG;

	public static ModConfigSpec.DoubleValue GLOWCAP_GROW_CHANCE;
	public static ModConfigSpec.DoubleValue SILVER_SPROUTS_INFESTED_EFFECT_CHANCE;
//	public static ModConfigSpec.DoubleValue TWISTING_DEAD_BUSH_CONVERT_CHANCE;
	public static ModConfigSpec.BooleanValue ADDITIONAL_WANDERER_TRADES;

	static
	{
		SERVER_BUILDER.push("general");

		GLOWCAP_GROW_CHANCE = SERVER_BUILDER.defineInRange("glowcapGrowChance", 1.0D, 0.0D, 1.0D);
		SILVER_SPROUTS_INFESTED_EFFECT_CHANCE = SERVER_BUILDER.defineInRange("silverSproutsInfestedEffectChance", 0.3D, 0.0D, 1.0D);
//		TWISTING_DEAD_BUSH_CONVERT_CHANCE = SERVER_BUILDER.defineInRange("twistingDeadBushConvertChance", 1.0D, 0.0D, 1.0D);
		ADDITIONAL_WANDERER_TRADES = SERVER_BUILDER.define("additionalWandererTrades", true);

		SERVER_BUILDER.pop();

		SERVER_CONFIG = SERVER_BUILDER.build();
	}

	public static class cachedServer
	{
		public static double GLOWCAP_GROW_CHANCE;
		public static double SILVER_SPROUTS_INFESTED_EFFECT_CHANCE;
//		public static double TWISTING_DEAD_BUSH_CONVERT_CHANCE;
		public static boolean ADDITIONAL_WANDERER_TRADES;

		public static void refresh()
		{
			GLOWCAP_GROW_CHANCE = ModConfigs.GLOWCAP_GROW_CHANCE.get();
			SILVER_SPROUTS_INFESTED_EFFECT_CHANCE = ModConfigs.SILVER_SPROUTS_INFESTED_EFFECT_CHANCE.get();
//			TWISTING_DEAD_BUSH_CONVERT_CHANCE = ModConfigs.TWISTING_DEAD_BUSH_CONVERT_CHANCE.get();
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