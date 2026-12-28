package com.github.mechalopa.anomalousregions.registry;

import com.github.mechalopa.anomalousregions.AnomalousRegions;
import com.github.mechalopa.anomalousregions.world.level.levelgen.material.rule.EldritchBandsRule;
import com.mojang.serialization.MapCodec;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMaterialRuleTypes
{
	private static final DeferredRegister<MapCodec<? extends MaterialRule>> REGISTRY = DeferredRegister.create(Registries.MATERIAL_RULE_TYPE, AnomalousRegions.MODID);

	public static final DeferredHolder<MapCodec<? extends MaterialRule>, MapCodec<EldritchBandsRule>> ELDRITCH_BANDLANDS = REGISTRY.register("eldritch_bands", () -> EldritchBandsRule.CODEC);

	@SubscribeEvent
	public static void register(IEventBus eventBus)
	{
		REGISTRY.register(eventBus);
	}
}