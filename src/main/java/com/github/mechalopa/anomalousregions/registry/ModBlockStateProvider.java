package com.github.mechalopa.anomalousregions.registry;

import com.github.mechalopa.anomalousregions.AnomalousRegions;
import com.github.mechalopa.anomalousregions.world.level.levelgen.feature.stateproviders.WaterloggableBlockProvider;
import com.mojang.serialization.MapCodec;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlockStateProvider
{
	private static final DeferredRegister<MapCodec<? extends BlockStateProvider>> REGISTRY = DeferredRegister.create(Registries.BLOCK_STATE_PROVIDER_TYPE, AnomalousRegions.MODID);

	public static final DeferredHolder<MapCodec<? extends BlockStateProvider>, MapCodec<WaterloggableBlockProvider>> WATERLOGGABLE = REGISTRY.register("waterloggable", () -> WaterloggableBlockProvider.CODEC);

	@SubscribeEvent
	public static void register(IEventBus eventBus)
	{
		REGISTRY.register(eventBus);
	}
}