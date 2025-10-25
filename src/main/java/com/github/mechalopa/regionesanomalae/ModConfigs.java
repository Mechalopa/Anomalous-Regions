package com.github.mechalopa.regionesanomalae;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

public class ModConfigs
{
	private static final ModConfigSpec.Builder SERVER_BUILDER = new ModConfigSpec.Builder();
	public static ModConfigSpec SERVER_CONFIG;

	public static ModConfigSpec.BooleanValue ADDITIONAL_WANDERER_TRADES;
	public static ModConfigSpec.DoubleValue GLOWCAP_GROW_CHANCE;
	public static ModConfigSpec.DoubleValue MEGABLOOM_GROW_CHANCE;
	public static ModConfigSpec.DoubleValue TALL_GLOWCAP_SPREAD_CHANCE;

	static
	{
		SERVER_BUILDER.push("general");

		ADDITIONAL_WANDERER_TRADES = SERVER_BUILDER.define("additionalWandererTrades", true);
		GLOWCAP_GROW_CHANCE = SERVER_BUILDER.defineInRange("glowcapGrowChance", 0.6D, 0.0D, 1.0D);
		MEGABLOOM_GROW_CHANCE = SERVER_BUILDER.defineInRange("megabloomGrowChance", 0.45D, 0.0D, 1.0D);
		TALL_GLOWCAP_SPREAD_CHANCE = SERVER_BUILDER.defineInRange("tallGlowcapSpreadChance", 0.45D, 0.0D, 1.0D);

		SERVER_BUILDER.pop();

		SERVER_CONFIG = SERVER_BUILDER.build();
	}

	public static class cachedServer
	{
		public static boolean ADDITIONAL_WANDERER_TRADES;
		public static double GLOWCAP_GROW_CHANCE;
		public static double MEGABLOOM_GROW_CHANCE;
		public static double TALL_GLOWCAP_SPREAD_CHANCE;

		public static void refresh()
		{
			ADDITIONAL_WANDERER_TRADES = ModConfigs.ADDITIONAL_WANDERER_TRADES.get();
			GLOWCAP_GROW_CHANCE = ModConfigs.GLOWCAP_GROW_CHANCE.get();
			MEGABLOOM_GROW_CHANCE = ModConfigs.MEGABLOOM_GROW_CHANCE.get();
			TALL_GLOWCAP_SPREAD_CHANCE = ModConfigs.TALL_GLOWCAP_SPREAD_CHANCE.get();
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