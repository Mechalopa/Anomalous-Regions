package com.github.mechalopa.regionesanomalae.registry;

import com.github.mechalopa.regionesanomalae.RegionesAnomalae;
import com.github.mechalopa.regionesanomalae.world.level.levelgen.feature.trunkplacers.UmbralTreeTrunkPlacer;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModTrunkPlacerTypes
{
	private static final DeferredRegister<TrunkPlacerType<?>> REGISTRY = DeferredRegister.create(Registries.TRUNK_PLACER_TYPE, RegionesAnomalae.MODID);

	public static final DeferredHolder<TrunkPlacerType<?>, TrunkPlacerType<UmbralTreeTrunkPlacer>> UMBRAL_TREE_TRUNK_PLACER = REGISTRY.register("umbral_tree_trunk_placer", () -> new TrunkPlacerType<>(UmbralTreeTrunkPlacer.CODEC));

	@SubscribeEvent
	public static void register(IEventBus eventBus)
	{
		REGISTRY.register(eventBus);
	}
}