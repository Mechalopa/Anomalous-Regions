package com.github.mechalopa.strangebiomez.world.level.levelgen.structure.structures;

import com.github.mechalopa.strangebiomez.StrangeBiomez;
import com.github.mechalopa.strangebiomez.registry.ModStructurePieceTypes;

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

public class SDFossilPieces
{
	private static final ResourceLocation[] FOSSILS = new ResourceLocation[]
	{
		createSDFossilResourceLocation(1),
		createSDFossilResourceLocation(2),
		createSDFossilResourceLocation(3),
		createSDFossilResourceLocation(4),
		createSDFossilResourceLocation(5),
		createSDFossilResourceLocation(6),
		createSDFossilResourceLocation(7),
		createSDFossilResourceLocation(8),
		createSDFossilResourceLocation(9),
		createSDFossilResourceLocation(10),
		createSDFossilResourceLocation(11),
		createSDFossilResourceLocation(12),
		createSDFossilResourceLocation(13),
		createSDFossilResourceLocation(14)
	};

	private static ResourceLocation createSDFossilResourceLocation(int i)
	{
		return ResourceLocation.fromNamespaceAndPath(StrangeBiomez.MODID, "subterranean_den_fossils/fossil_" + i);
	}

	public static void addPieces(StructureTemplateManager structureManager, StructurePieceAccessor pieces, RandomSource random, BlockPos pos)
	{
		Rotation rotation = Rotation.getRandom(random);
		pieces.addPiece(new SDFossilPieces.SDFossilPiece(structureManager, Util.getRandom(FOSSILS, random), pos, rotation));
	}

	public static class SDFossilPiece extends TemplateStructurePiece
	{
		public SDFossilPiece(StructureTemplateManager structureManager, ResourceLocation location, BlockPos pos, Rotation rotation)
		{
			super(ModStructurePieceTypes.SUBTERRANEAN_DEN_FOSSIL.get(), 0, structureManager, location, location.toString(), makeSettings(rotation), pos);
		}

		public SDFossilPiece(StructureTemplateManager structureManager, CompoundTag tag)
		{
			super(ModStructurePieceTypes.SUBTERRANEAN_DEN_FOSSIL.get(), tag, structureManager, p -> makeSettings(Rotation.valueOf(tag.getString("Rot"))));
		}

		public SDFossilPiece(StructurePieceSerializationContext context, CompoundTag tag)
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