package com.github.mechalopa.anomalousregions;

import org.slf4j.Logger;

import com.github.mechalopa.anomalousregions.registry.ModBlockStateProvider;
import com.github.mechalopa.anomalousregions.registry.ModFeatureTypes;
import com.github.mechalopa.anomalousregions.registry.ModMaterialRuleTypes;
import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(AnomalousRegions.MODID)
public class AnomalousRegions
{
	public static final String MODID = "anomalousregions";
	public static final Logger LOGGER = LogUtils.getLogger();

	public AnomalousRegions(IEventBus modEventBus, ModContainer modContainer)
	{
//		modEventBus.addListener(this::commonSetup);
		modEventBus.addListener(ModConfigs::loadConfig);
//		NeoForge.EVENT_BUS.register(this);
		modContainer.registerConfig(ModConfig.Type.LOCAL, ModConfigs.SERVER_CONFIG);

		ModBlockStateProvider.register(modEventBus);
		ModFeatureTypes.register(modEventBus);
		ModMaterialRuleTypes.register(modEventBus);
	}

//	private void commonSetup(FMLCommonSetupEvent event)
//	{
//	}

//	@SubscribeEvent
//	public void onServerStarting(ServerStartingEvent event)
//	{
//	}
}