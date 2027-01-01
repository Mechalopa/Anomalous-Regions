package com.github.mechalopa.anomalousregions.registry;

import com.github.mechalopa.anomalousregions.AnomalousRegions;
import com.github.mechalopa.anomalousregions.world.level.levelgen.feature.ModSpikeFeature;
import com.github.mechalopa.anomalousregions.world.level.levelgen.feature.RibFossilFeature;
import com.github.mechalopa.anomalousregions.world.level.levelgen.feature.SkullPoleFeature;
import com.mojang.serialization.MapCodec;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModFeatureTypes
{
	private static final DeferredRegister<MapCodec<? extends Feature>> REGISTRY = DeferredRegister.create(Registries.FEATURE_TYPE, AnomalousRegions.MODID);

	public static final DeferredHolder<MapCodec<? extends Feature>, MapCodec<RibFossilFeature>> RIB_FOSSIL = REGISTRY.register("rib_fossil", () -> RibFossilFeature.CODEC);
	public static final DeferredHolder<MapCodec<? extends Feature>, MapCodec<ModSpikeFeature>> SPIKE = REGISTRY.register("spike", () -> ModSpikeFeature.CODEC);
	public static final DeferredHolder<MapCodec<? extends Feature>, MapCodec<SkullPoleFeature>> SKULL_POLE = REGISTRY.register("skull_pole", () -> SkullPoleFeature.CODEC);

	@SubscribeEvent
	public static void register(IEventBus eventBus)
	{
		REGISTRY.register(eventBus);
	}
}