package com.github.mechalopa.regionesanomalae.world.level.levelgen.structure.structures;

import java.util.Optional;

import com.github.mechalopa.regionesanomalae.registry.ModStructureTypes;
import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;

public class SkeletonTrapHorseFossilStructure extends Structure
{
	public static final MapCodec<SkeletonTrapHorseFossilStructure> CODEC = simpleCodec(SkeletonTrapHorseFossilStructure::new);

	public SkeletonTrapHorseFossilStructure(Structure.StructureSettings settings)
	{
		super(settings);
	}

	@Override
	public Optional<Structure.GenerationStub> findGenerationPoint(Structure.GenerationContext context)
	{
		ChunkPos chunkpos = context.chunkPos();
		WorldgenRandom worldgenrandom = context.random();
		int i = chunkpos.getMinBlockX() + worldgenrandom.nextInt(16);
		int j = chunkpos.getMinBlockZ() + worldgenrandom.nextInt(16);
		int k = context.chunkGenerator().getFirstOccupiedHeight(i, j, Heightmap.Types.WORLD_SURFACE_WG, context.heightAccessor(), context.randomState());
		BlockPos blockpos = new BlockPos(i, k, j);
		return Optional.of(new Structure.GenerationStub(blockpos, p -> {
			p.addPiece(new SkeletonTrapHorseFossilPiece(context.structureTemplateManager(), blockpos, Rotation.getRandom(worldgenrandom)));
		}));
	}

	@Override
	public StructureType<?> type()
	{
		return ModStructureTypes.SKELETON_TRAP_HORSE_FOSSIL.get();
	}
}