package com.github.mechalopa.strangebiomez;

import org.slf4j.Logger;

import com.github.mechalopa.strangebiomez.registry.ModAttachmentTypes;
import com.github.mechalopa.strangebiomez.registry.ModBiomeFeatures;
import com.github.mechalopa.strangebiomez.registry.ModBlocks;
import com.github.mechalopa.strangebiomez.registry.ModCreativeModeTabs;
import com.github.mechalopa.strangebiomez.registry.ModItems;
import com.github.mechalopa.strangebiomez.registry.ModStructurePieceTypes;
import com.github.mechalopa.strangebiomez.registry.ModStructureTypes;
import com.mojang.logging.LogUtils;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(StrangeBiomez.MODID)
public class StrangeBiomez
{
	public static final String MODID = "strangebiomez";

	public static final Logger LOGGER = LogUtils.getLogger();

	public StrangeBiomez(IEventBus modEventBus, ModContainer modContainer, Dist dist)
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
		ModItems.register(modEventBus);
		ModStructurePieceTypes.register(modEventBus);
		ModStructureTypes.register(modEventBus);
	}
}