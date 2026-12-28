package com.github.mechalopa.anomalousregions;

import org.slf4j.Logger;

import com.github.mechalopa.anomalousregions.registry.ModMaterialRuleTypes;
import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

@Mod(AnomalousRegions.MODID)
public class AnomalousRegions
{
	public static final String MODID = "anomalousregions";
	public static final Logger LOGGER = LogUtils.getLogger();

	public AnomalousRegions(IEventBus modEventBus, ModContainer modContainer)
	{
		modEventBus.addListener(this::commonSetup);

		NeoForge.EVENT_BUS.register(this);

		modContainer.registerConfig(ModConfig.Type.LOCAL, ModConfigs.SERVER_CONFIG);

		ModMaterialRuleTypes.register(modEventBus);
	}

	private void commonSetup(FMLCommonSetupEvent event)
	{
	}

	@SubscribeEvent
	public void onServerStarting(ServerStartingEvent event)
	{
	}
}