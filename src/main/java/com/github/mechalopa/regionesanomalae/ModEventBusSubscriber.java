package com.github.mechalopa.regionesanomalae;

import com.github.mechalopa.regionesanomalae.registry.ModBiomes;
import com.github.mechalopa.regionesanomalae.registry.ModBlocks;
import com.github.mechalopa.regionesanomalae.registry.ModDataMaps;
import com.github.mechalopa.regionesanomalae.world.level.levelgen.ModOverworldSurfaceRule;
import com.google.common.collect.Maps;
import com.terraformersmc.biolith.api.biome.BiomePlacement;
import com.terraformersmc.biolith.api.surface.SurfaceGeneration;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.datamaps.RegisterDataMapTypesEvent;

@EventBusSubscriber(modid = RegionesAnomalae.MODID)
public class ModEventBusSubscriber
{
	@SubscribeEvent
	public static void setup(final FMLCommonSetupEvent event)
	{
		event.enqueueWork(() -> {
			registerStrippables();
			registerBiomePlacements();
			registerSurfaceRules();
		});
	}

	public static void registerStrippables()
	{
		AxeItem.STRIPPABLES = Maps.newHashMap(AxeItem.STRIPPABLES);
		AxeItem.STRIPPABLES.put(ModBlocks.SPOOKY_SPRUCE_LOG.get(), Blocks.STRIPPED_SPRUCE_LOG);
		AxeItem.STRIPPABLES.put(ModBlocks.SPOOKY_SPRUCE_WOOD.get(), Blocks.STRIPPED_SPRUCE_WOOD);
	}

	public static void registerBiomePlacements()
	{
		BiomePlacement.replaceOverworld(Biomes.DESERT, ModBiomes.BONEYARD, 0.15D);
		BiomePlacement.replaceOverworld(Biomes.BADLANDS, ModBiomes.ELDRITCH_VALLEY, 0.2D);
		BiomePlacement.addOverworld(ModBiomes.GLOWCAP_GROTTO, new Climate.ParameterPoint(Climate.Parameter.span(-0.9F, 0.55F), Climate.Parameter.span(0.1F, 0.7F), Climate.Parameter.span(0.03F, 0.7F), Climate.Parameter.span(-0.2225F, 0.55F), Climate.Parameter.span(0.2F, 0.9F), Climate.Parameter.span(-1.0F, -0.7F), 0L));
		BiomePlacement.replaceOverworld(Biomes.SAVANNA_PLATEAU, ModBiomes.GOODLANDS, 0.3D);
		BiomePlacement.replaceOverworld(Biomes.OLD_GROWTH_SPRUCE_TAIGA, ModBiomes.HAUNTED_WOODS, 0.25D);
		BiomePlacement.replaceOverworld(Biomes.FROZEN_PEAKS, ModBiomes.INSANE_PEAKS, 0.3D);
		BiomePlacement.replaceOverworld(Biomes.FOREST, ModBiomes.MAGICAL_FOREST, 0.15D);
		BiomePlacement.replaceOverworld(Biomes.PLAINS, ModBiomes.MEGABLOOMING_GARDEN, 0.15D);
//		BiomePlacement.replaceOverworld(Biomes.PLAINS, ModBiomes.MIDAS_FIELDS, 0.125D);
		BiomePlacement.replaceOverworld(Biomes.TAIGA, ModBiomes.PUMPKIN_PATCHES, 0.15D);
//		BiomePlacement.replaceOverworld(Biomes.SNOWY_PLAINS, ModBiomes.SNOWY_GARDEN, 0.15D);
//		BiomePlacement.addOverworld(ModBiomes.SPIKY_REEFS, new Climate.ParameterPoint(Climate.Parameter.span(-0.45F, 0.55F), Climate.Parameter.span(-1.0F, 0.7F), Climate.Parameter.span(-0.455F, -0.19F), Climate.Parameter.span(-1.0F, 0.55F), Climate.Parameter.point(0.0F), Climate.Parameter.span(0.1F, 0.9F), 0L));
		BiomePlacement.replaceOverworld(Biomes.DARK_FOREST, ModBiomes.UMBRAL_FOREST, 0.15D);
		BiomePlacement.replaceOverworld(Biomes.STONY_PEAKS, ModBiomes.VOLCANIC_PEAKS, 0.3D);
	}

	public static void registerSurfaceRules()
	{
		SurfaceGeneration.addOverworldSurfaceRules(ResourceLocation.fromNamespaceAndPath(RegionesAnomalae.MODID, "surface_rules"), ModOverworldSurfaceRule.rules());
	}

	@SubscribeEvent
	public static void registerDataMaps(final RegisterDataMapTypesEvent event)
	{
		event.register(ModDataMaps.MEGABLOOMING_FLOWERS);
	}
}