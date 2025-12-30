package com.github.mechalopa.regionesanomalae.registry;

import com.github.mechalopa.regionesanomalae.RegionesAnomalae;
import com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.foliageplacers.UmbralTreeFoliagePlacer;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModFoliagePlacerTypes
{
	private static final DeferredRegister<FoliagePlacerType<?>> REGISTRY = DeferredRegister.create(Registries.FOLIAGE_PLACER_TYPE, RegionesAnomalae.MODID);

	public static final DeferredHolder<FoliagePlacerType<?>, FoliagePlacerType<UmbralTreeFoliagePlacer>> UMBRAL_TREE_FOLIAGE_PLACER = REGISTRY.register("umbral_tree_foliage_placer", () -> new FoliagePlacerType<>(UmbralTreeFoliagePlacer.CODEC));

	@SubscribeEvent
	public static void register(IEventBus eventBus)
	{
		REGISTRY.register(eventBus);
	}
}