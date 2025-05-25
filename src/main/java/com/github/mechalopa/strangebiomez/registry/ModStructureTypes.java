package com.github.mechalopa.strangebiomez.registry;

import com.github.mechalopa.strangebiomez.StrangeBiomez;
import com.github.mechalopa.strangebiomez.world.level.levelgen.structure.structures.SDFossilStructure;
import com.github.mechalopa.strangebiomez.world.level.levelgen.structure.structures.SurfaceFossilStructure;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModStructureTypes
{
	private static final DeferredRegister<StructureType<?>> REGISTRY = DeferredRegister.create(Registries.STRUCTURE_TYPE, StrangeBiomez.MODID);

	public static final DeferredHolder<StructureType<?>, StructureType<SDFossilStructure>> SUBTERRANEAN_DEN_FOSSIL = REGISTRY.register("subterranean_den_fossil", () -> () -> SDFossilStructure.CODEC);
	public static final DeferredHolder<StructureType<?>, StructureType<SurfaceFossilStructure>> SURFACE_FOSSIL = REGISTRY.register("surface_fossil", () -> () -> SurfaceFossilStructure.CODEC);

	@SubscribeEvent
	public static void register(IEventBus eventBus)
	{
		REGISTRY.register(eventBus);
	}
}