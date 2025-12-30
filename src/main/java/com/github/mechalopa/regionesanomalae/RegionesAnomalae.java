package com.github.mechalopa.regionesanomalae;

import org.slf4j.Logger;

import com.github.mechalopa.regionesanomalae.registry.ModAttachmentTypes;
import com.github.mechalopa.regionesanomalae.registry.ModBiomeFeatures;
import com.github.mechalopa.regionesanomalae.registry.ModBlocks;
import com.github.mechalopa.regionesanomalae.registry.ModCreativeModeTabs;
import com.github.mechalopa.regionesanomalae.registry.ModFoliagePlacerTypes;
import com.github.mechalopa.regionesanomalae.registry.ModItems;
import com.github.mechalopa.regionesanomalae.registry.ModParticleTypes;
import com.github.mechalopa.regionesanomalae.registry.ModRecipes;
import com.github.mechalopa.regionesanomalae.registry.ModStructurePieceTypes;
import com.github.mechalopa.regionesanomalae.registry.ModStructureTypes;
import com.github.mechalopa.regionesanomalae.registry.ModTrunkPlacerTypes;
import com.mojang.logging.LogUtils;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(RegionesAnomalae.MODID)
public class RegionesAnomalae
{
	public static final String MODID = "regionesanomalae";

	public static final Logger LOGGER = LogUtils.getLogger();

	public RegionesAnomalae(IEventBus modEventBus, ModContainer modContainer, Dist dist)
	{
		modEventBus.addListener(ModConfigs::loadConfig);
		modContainer.registerConfig(ModConfig.Type.COMMON, ModConfigs.SERVER_CONFIG);

		if (dist == Dist.CLIENT)
		{
			modContainer.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
		}

		ModAttachmentTypes.register(modEventBus);
		ModBlocks.register(modEventBus);
		ModBiomeFeatures.register(modEventBus);
		ModCreativeModeTabs.register(modEventBus);
		ModFoliagePlacerTypes.register(modEventBus);
		ModItems.register(modEventBus);
		ModParticleTypes.register(modEventBus);
		ModRecipes.register(modEventBus);
		ModStructurePieceTypes.register(modEventBus);
		ModStructureTypes.register(modEventBus);
		ModTrunkPlacerTypes.register(modEventBus);
	}
}