package com.github.mechalopa.regionesanomalae.world.level.levelgen.structure.structures;

import com.github.mechalopa.regionesanomalae.RegionesAnomalae;
import com.github.mechalopa.regionesanomalae.registry.ModStructurePieceTypes;

import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePieceAccessor;
import net.minecraft.world.level.levelgen.structure.TemplateStructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockIgnoreProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

public class SurfaceFossilPieces
{
	private static final ResourceLocation[] FOSSILS = new ResourceLocation[]
	{
		createSurfaceFossilResourceLocation(1),
		createSurfaceFossilResourceLocation(2),
		createSurfaceFossilResourceLocation(3),
		createSurfaceFossilResourceLocation(4),
		createSurfaceFossilResourceLocation(5),
		createSurfaceFossilResourceLocation(6),
		createSurfaceFossilResourceLocation(7),
		createSurfaceFossilResourceLocation(8),
		createSurfaceFossilResourceLocation(9),
		createSurfaceFossilResourceLocation(10),
		createSurfaceFossilResourceLocation(11),
		createSurfaceFossilResourceLocation(12),
		createSurfaceFossilResourceLocation(13),
		createSurfaceFossilResourceLocation(14),
		createSurfaceFossilResourceLocation(15),
		createSurfaceFossilResourceLocation(16),
		createSurfaceFossilResourceLocation(17),
		createSurfaceFossilResourceLocation(18),
		createSurfaceFossilResourceLocation(19),
		createSurfaceFossilResourceLocation(20),
		createSurfaceFossilResourceLocation(21),
		createSurfaceFossilResourceLocation(22),
		createSurfaceFossilResourceLocation(23),
		createSurfaceFossilResourceLocation(24),
		createSurfaceFossilResourceLocation(25),
		createSurfaceFossilResourceLocation(26),
		createSurfaceFossilResourceLocation(27),
		createSurfaceFossilResourceLocation(28),
		createSurfaceFossilResourceLocation(29),
		createSurfaceFossilResourceLocation(30),
		createSurfaceFossilResourceLocation(31),
		createSurfaceFossilResourceLocation(32)
	};

	private static ResourceLocation createSurfaceFossilResourceLocation(int i)
	{
		return ResourceLocation.fromNamespaceAndPath(RegionesAnomalae.MODID, "surface_fossils/fossil_" + i);
	}

	public static void addPieces(StructureTemplateManager structureManager, StructurePieceAccessor pieces, RandomSource random, BlockPos pos)
	{
		Rotation rotation = Rotation.getRandom(random);
		pieces.addPiece(new SurfaceFossilPieces.SurfaceFossilPiece(structureManager, Util.getRandom(FOSSILS, random), pos, rotation));
	}

	public static class SurfaceFossilPiece extends TemplateStructurePiece
	{
		public SurfaceFossilPiece(StructureTemplateManager structureManager, ResourceLocation location, BlockPos pos, Rotation rotation)
		{
			super(ModStructurePieceTypes.SURFACE_FOSSIL.get(), 0, structureManager, location, location.toString(), makeSettings(rotation), pos);
		}

		public SurfaceFossilPiece(StructureTemplateManager structureManager, CompoundTag tag)
		{
			super(ModStructurePieceTypes.SURFACE_FOSSIL.get(), tag, structureManager, p -> makeSettings(Rotation.valueOf(tag.getString("Rot"))));
		}

		public SurfaceFossilPiece(StructurePieceSerializationContext context, CompoundTag tag)
		{
			this(context.structureTemplateManager(), tag);
		}

		private static StructurePlaceSettings makeSettings(Rotation rotation)
		{
			return new StructurePlaceSettings().setRotation(rotation).setMirror(Mirror.NONE).addProcessor(BlockIgnoreProcessor.STRUCTURE_AND_AIR);
		}

		@Override
		protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag)
		{
			super.addAdditionalSaveData(context, tag);
			tag.putString("Rot", this.placeSettings.getRotation().name());
		}

		@Override
		protected void handleDataMarker(String name, BlockPos pos, ServerLevelAccessor level, RandomSource random, BoundingBox box){}

		@SuppressWarnings("deprecation")
		@Override
		public void postProcess(WorldGenLevel level, StructureManager structureManager, ChunkGenerator generator, RandomSource random, BoundingBox box, ChunkPos chunkPos, BlockPos pos)
		{
			box.encapsulate(this.template.getBoundingBox(this.placeSettings, this.templatePosition));
			super.postProcess(level, structureManager, generator, random, box, chunkPos, pos);
		}
	}
}