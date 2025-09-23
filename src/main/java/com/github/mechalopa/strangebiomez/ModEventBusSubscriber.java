package com.github.mechalopa.strangebiomez;

import com.github.mechalopa.strangebiomez.registry.ModBiomes;
import com.github.mechalopa.strangebiomez.registry.ModDataMaps;
import com.github.mechalopa.strangebiomez.world.level.levelgen.ModOverworldSurfaceRule;
import com.terraformersmc.biolith.api.biome.BiomePlacement;
import com.terraformersmc.biolith.api.surface.SurfaceGeneration;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.datamaps.RegisterDataMapTypesEvent;

@EventBusSubscriber(modid = StrangeBiomez.MODID, bus = EventBusSubscriber.Bus.MOD)
public class ModEventBusSubscriber
{
	@SubscribeEvent
	public static void setup(final FMLCommonSetupEvent event)
	{
		event.enqueueWork(() -> {
			registerBiomePlacements();
			registerSurfaceRules();
		});
	}

	public static void registerBiomePlacements()
	{
		BiomePlacement.replaceOverworld(Biomes.DESERT, ModBiomes.BONEYARD, 0.15D);
		BiomePlacement.replaceOverworld(Biomes.BADLANDS, ModBiomes.ELDRITCH_VALLEY, 0.2D);
		BiomePlacement.replaceOverworld(Biomes.OLD_GROWTH_SPRUCE_TAIGA, ModBiomes.HAUNTED_WOODS, 0.25D);
		BiomePlacement.replaceOverworld(Biomes.FROZEN_PEAKS, ModBiomes.INSANE_PEAKS, 0.3D);
		BiomePlacement.replaceOverworld(Biomes.FOREST, ModBiomes.MAGICAL_FOREST, 0.15D);
		BiomePlacement.replaceOverworld(Biomes.PLAINS, ModBiomes.MEGABLOOM_GARDEN, 0.15D);
		BiomePlacement.replaceOverworld(Biomes.TAIGA, ModBiomes.PUMPKIN_FIELDS, 0.15D);
		BiomePlacement.addOverworld(ModBiomes.SPIKY_REEFS, new Climate.ParameterPoint(Climate.Parameter.span(-0.45F, 0.55F), Climate.Parameter.span(-1.0F, 0.3F), Climate.Parameter.span(-0.455F, -0.19F), Climate.Parameter.span(-1.0F, 0.55F), Climate.Parameter.point(0.0F), Climate.Parameter.span(0.4F, 0.9F), 0L));
		BiomePlacement.replaceOverworld(Biomes.STONY_PEAKS, ModBiomes.VOLCANIC_PEAKS, 0.3D);
	}

	public static void registerSurfaceRules()
	{
		SurfaceGeneration.addOverworldSurfaceRules(ResourceLocation.fromNamespaceAndPath(StrangeBiomez.MODID, "surface_rules"), ModOverworldSurfaceRule.rules());
	}

	@Deprecated(forRemoval = true)
	@SubscribeEvent
	public static void registerDataMaps(final RegisterDataMapTypesEvent event)
	{
		event.register(ModDataMaps.EXTRA_MONSTER_ROOM_MOBS);
	}
}