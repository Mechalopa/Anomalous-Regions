package com.github.mechalopa.anomalousregions.client;

import com.github.mechalopa.anomalousregions.AnomalousRegions;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(modid = AnomalousRegions.MODID, value = Dist.CLIENT)
public class ModClientEventBusSubscriber
{
	@SubscribeEvent
	public static void onClientSetup(final FMLClientSetupEvent event)
	{
	}
}