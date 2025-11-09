package com.github.mechalopa.regionesanomalae.world.level.levelgen.structure.structures;

import com.github.mechalopa.regionesanomalae.RegionesAnomalae;
import com.github.mechalopa.regionesanomalae.registry.ModAttachmentTypes;
import com.github.mechalopa.regionesanomalae.registry.ModStructurePieceTypes;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.horse.SkeletonHorse;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.TemplateStructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockIgnoreProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

public class SkeletonTrapHorseFossilPiece extends TemplateStructurePiece
{
	private static final ResourceLocation FOSSIL = ResourceLocation.fromNamespaceAndPath(RegionesAnomalae.MODID, "skeleton_trap_horse_fossil");
	private boolean spawnedSkeletonTrap = false;

	public SkeletonTrapHorseFossilPiece(StructureTemplateManager structureManager, BlockPos pos, Rotation rotation)
	{
		super(ModStructurePieceTypes.SKELETON_TRAP_HORSE_FOSSIL.get(), 0, structureManager, FOSSIL, FOSSIL.toString(), makeSettings(rotation), pos);
	}

	public SkeletonTrapHorseFossilPiece(StructureTemplateManager structureManager, CompoundTag tag)
	{
		super(ModStructurePieceTypes.SKELETON_TRAP_HORSE_FOSSIL.get(), tag, structureManager, p -> makeSettings(Rotation.valueOf(tag.getString("Rot"))));
		this.spawnedSkeletonTrap = tag.getBoolean("SkeletonTrap");
	}

	public SkeletonTrapHorseFossilPiece(StructurePieceSerializationContext context, CompoundTag tag)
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
		tag.putBoolean("SkeletonTrap", this.spawnedSkeletonTrap);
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

	public void spawnSkeletonTrap(ServerLevelAccessor level, BoundingBox box, RandomSource random)
	{
		if (!this.spawnedSkeletonTrap)
		{
			BlockPos blockpos = this.getWorldPos(5, 1, 5);

			if (box.isInside(blockpos))
			{
				this.spawnedSkeletonTrap = true;
				SkeletonHorse skeletonhorse = EntityType.SKELETON_HORSE.create(level.getLevel());

				if (skeletonhorse != null)
				{
					skeletonhorse.setPersistenceRequired();
					skeletonhorse.setTrap(true);
					skeletonhorse.setAge(0);
					skeletonhorse.moveTo(blockpos.getX() + 0.5D, blockpos.getY(), blockpos.getZ() + 0.5D, random.nextFloat() * 360.0F, 0.0F);
					skeletonhorse.setData(ModAttachmentTypes.IS_FOSSIL_TRAP.get(), true);
					level.addFreshEntity(skeletonhorse);
				}
			}
		}
	}
}