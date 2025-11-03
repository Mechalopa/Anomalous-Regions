package com.github.mechalopa.regionesanomalae.world.level.levelgen.structure.structures;

import java.util.Optional;

import com.github.mechalopa.regionesanomalae.registry.ModStructureTypes;
import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePieceAccessor;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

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
		return onTopOfChunkCenter(context, Heightmap.Types.WORLD_SURFACE_WG);
	}

	protected static Optional<Structure.GenerationStub> onTopOfChunkCenter(Structure.GenerationContext context, Heightmap.Types heightmapTypes)
	{
		ChunkPos chunkpos = context.chunkPos();
		int i = chunkpos.getMiddleBlockX();
		int j = chunkpos.getMiddleBlockZ();
		int k = context.chunkGenerator().getFirstOccupiedHeight(i, j, heightmapTypes, context.heightAccessor(), context.randomState());
		BlockPos blockpos = new BlockPos(i, k, j);
		return Optional.of(new Structure.GenerationStub(blockpos, p -> addPieces(context.structureTemplateManager(), p, context.random(), blockpos)));
	}

	public static void addPieces(StructureTemplateManager structureManager, StructurePieceAccessor pieces, RandomSource random, BlockPos pos)
	{
		Rotation rotation = Rotation.getRandom(random);
		pieces.addPiece(new SkeletonTrapHorseFossilPiece(structureManager, pos, rotation));
	}

	@Override
	public StructureType<?> type()
	{
		return ModStructureTypes.SKELETON_TRAP_HORSE_FOSSIL.get();
	}
}