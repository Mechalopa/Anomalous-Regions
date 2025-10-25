package com.github.mechalopa.regionesanomalae.registry;

import java.util.function.Supplier;

import com.github.mechalopa.regionesanomalae.RegionesAnomalae;
import com.mojang.serialization.Codec;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModAttachmentTypes
{
	private static final DeferredRegister<AttachmentType<?>> REGISTRY = DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, RegionesAnomalae.MODID);

	public static final Supplier<AttachmentType<Boolean>> IGNORE_TRAP_TIME = REGISTRY.register("ignore_trap_time", () -> AttachmentType.builder(() -> false).serialize(Codec.BOOL).build());

	@SubscribeEvent
	public static void register(IEventBus eventBus)
	{
		REGISTRY.register(eventBus);
	}
}