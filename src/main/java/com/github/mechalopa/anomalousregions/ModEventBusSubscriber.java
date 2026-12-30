package com.github.mechalopa.anomalousregions;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@EventBusSubscriber(modid = AnomalousRegions.MODID)
public class ModEventBusSubscriber
{
	@SubscribeEvent
	public static void commonSetup(final FMLCommonSetupEvent event)
	{
	}
}