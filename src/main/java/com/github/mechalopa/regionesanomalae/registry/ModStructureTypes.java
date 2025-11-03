package com.github.mechalopa.regionesanomalae.registry;

import com.github.mechalopa.regionesanomalae.RegionesAnomalae;
import com.github.mechalopa.regionesanomalae.world.level.levelgen.structure.structures.SkeletonTrapHorseFossilStructure;
import com.github.mechalopa.regionesanomalae.world.level.levelgen.structure.structures.SurfaceFossilStructure;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModStructureTypes
{
	private static final DeferredRegister<StructureType<?>> REGISTRY = DeferredRegister.create(Registries.STRUCTURE_TYPE, RegionesAnomalae.MODID);

	public static final DeferredHolder<StructureType<?>, StructureType<SkeletonTrapHorseFossilStructure>> SKELETON_TRAP_HORSE_FOSSIL = REGISTRY.register("skeleton_trap_horse_fossil", () -> () -> SkeletonTrapHorseFossilStructure.CODEC);
	public static final DeferredHolder<StructureType<?>, StructureType<SurfaceFossilStructure>> SURFACE_FOSSIL = REGISTRY.register("surface_fossil", () -> () -> SurfaceFossilStructure.CODEC);

	@SubscribeEvent
	public static void register(IEventBus eventBus)
	{
		REGISTRY.register(eventBus);
	}
}