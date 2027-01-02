package com.github.mechalopa.anomalousregions.registry;

import java.util.function.Supplier;

import com.github.mechalopa.anomalousregions.AnomalousRegions;
import com.mojang.serialization.Codec;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModAttachmentTypes
{
	private static final DeferredRegister<AttachmentType<?>> REGISTRY = DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, AnomalousRegions.MODID);

	public static final Supplier<AttachmentType<Boolean>> IS_NATURALLY_SPAWNED_SKELETON_HORSE = REGISTRY.register("is_naturally_spawned_skeleton_horse", () -> AttachmentType.builder(() -> false).serialize(Codec.BOOL.fieldOf("is_naturally_spawned_skeleton_horse")).build());

	@SubscribeEvent
	public static void register(IEventBus eventBus)
	{
		REGISTRY.register(eventBus);
	}
}