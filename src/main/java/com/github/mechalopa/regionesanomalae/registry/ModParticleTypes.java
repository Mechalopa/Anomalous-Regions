package com.github.mechalopa.regionesanomalae.registry;

import java.util.function.Function;

import com.github.mechalopa.regionesanomalae.RegionesAnomalae;
import com.mojang.serialization.MapCodec;

import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModParticleTypes
{
	private static final DeferredRegister<ParticleType<?>> REGISTRY = DeferredRegister.create(Registries.PARTICLE_TYPE, RegionesAnomalae.MODID);

	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> ENCHANTMENT_PORTAL = REGISTRY.register("enchantment_portal", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, ParticleType<BlockParticleOption>> GLOWCAP_AIR = REGISTRY.register("glowcap_air", () -> create(false, BlockParticleOption::codec, BlockParticleOption::streamCodec));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> RAINBOW_AIR_BUBBLE = REGISTRY.register("rainbow_air_bubble", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> UMBRAFFLESIA_AIR = REGISTRY.register("umbrafflesia_air", () -> new SimpleParticleType(false));

	@SubscribeEvent
	public static void register(IEventBus eventBus)
	{
		REGISTRY.register(eventBus);
	}

	private static <T extends ParticleOptions> ParticleType<T> create(boolean overrideLimitter, final Function<ParticleType<T>, MapCodec<T>> codecGetter, final Function<ParticleType<T>, StreamCodec<? super RegistryFriendlyByteBuf, T>> streamCodecGetter)
	{
		return new ParticleType<T>(overrideLimitter)
		{
			@Override
			public MapCodec<T> codec()
			{
				return codecGetter.apply(this);
			}

			@Override
			public StreamCodec<? super RegistryFriendlyByteBuf, T> streamCodec()
			{
				return streamCodecGetter.apply(this);
			}
		};
	}
}