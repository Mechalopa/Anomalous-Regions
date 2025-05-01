package com.github.mechalopa.strangebiomez.registry;

import java.util.Locale;

import com.github.mechalopa.strangebiomez.StrangeBiomez;
import com.github.mechalopa.strangebiomez.world.level.levelgen.structure.structures.SDFossilPieces;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModStructurePieceTypes
{
	private static final DeferredRegister<StructurePieceType> REGISTRY = DeferredRegister.create(Registries.STRUCTURE_PIECE, StrangeBiomez.MODID);

	public static final DeferredHolder<StructurePieceType, StructurePieceType> SUBTERRANEAN_DEN_FOSSIL = register("SDFossil", SDFossilPieces.SDFossilPiece::new);

	private static DeferredHolder<StructurePieceType, StructurePieceType> register(String name, StructurePieceType type)
	{
		return REGISTRY.register(name.toLowerCase(Locale.ROOT), () -> type);
	}

	@SubscribeEvent
	public static void register(IEventBus eventBus)
	{
		REGISTRY.register(eventBus);
	}
}