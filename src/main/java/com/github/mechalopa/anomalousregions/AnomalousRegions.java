package com.github.mechalopa.anomalousregions;

import org.slf4j.Logger;

import com.github.mechalopa.anomalousregions.registry.ModAttachmentTypes;
import com.github.mechalopa.anomalousregions.registry.ModBlockStateProvider;
import com.github.mechalopa.anomalousregions.registry.ModFeatureTypes;
import com.github.mechalopa.anomalousregions.registry.ModMaterialRuleTypes;
import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod(AnomalousRegions.MODID)
@EventBusSubscriber(modid = AnomalousRegions.MODID)
public class AnomalousRegions
{
	public static final String MODID = "anomalousregions";
	public static final Logger LOGGER = LogUtils.getLogger();

	public AnomalousRegions(IEventBus modEventBus, ModContainer modContainer)
	{
		modContainer.registerConfig(ModConfig.Type.LOCAL, ModConfigs.SERVER_CONFIG);

		ModAttachmentTypes.register(modEventBus);
		ModBlockStateProvider.register(modEventBus);
		ModFeatureTypes.register(modEventBus);
		ModMaterialRuleTypes.register(modEventBus);
	}

	@SubscribeEvent
	public static void commonSetup(final FMLCommonSetupEvent event)
	{
	}
}