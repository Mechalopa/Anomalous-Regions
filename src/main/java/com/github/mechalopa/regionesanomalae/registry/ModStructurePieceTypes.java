package com.github.mechalopa.regionesanomalae.registry;

import java.util.Locale;

import com.github.mechalopa.regionesanomalae.RegionesAnomalae;
import com.github.mechalopa.regionesanomalae.world.level.levelgen.structure.structures.SkeletonTrapHorseFossilPiece;
import com.github.mechalopa.regionesanomalae.world.level.levelgen.structure.structures.SurfaceFossilPieces;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModStructurePieceTypes
{
	private static final DeferredRegister<StructurePieceType> REGISTRY = DeferredRegister.create(Registries.STRUCTURE_PIECE, RegionesAnomalae.MODID);

	public static final DeferredHolder<StructurePieceType, StructurePieceType> SKELETON_TRAP_HORSE_FOSSIL = create("SkeletonTrapHorseFossil", SkeletonTrapHorseFossilPiece::new); //todo rework
	public static final DeferredHolder<StructurePieceType, StructurePieceType> SURFACE_FOSSIL = create("SurfaceFossil", SurfaceFossilPieces.SurfaceFossilPiece::new);

	private static DeferredHolder<StructurePieceType, StructurePieceType> create(String name, StructurePieceType type)
	{
		return REGISTRY.register(name.toLowerCase(Locale.ROOT), () -> type);
	}

	@SubscribeEvent
	public static void register(IEventBus eventBus)
	{
		REGISTRY.register(eventBus);
	}
}