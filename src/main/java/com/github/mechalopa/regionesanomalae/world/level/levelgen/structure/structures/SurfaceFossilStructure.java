package com.github.mechalopa.regionesanomalae.world.level.levelgen.structure.structures;

import java.util.Optional;

import com.github.mechalopa.regionesanomalae.registry.ModStructureTypes;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.WorldGenerationContext;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.feature.DripstoneUtils;
import net.minecraft.world.level.levelgen.heightproviders.HeightProvider;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;

public class SurfaceFossilStructure extends Structure
{
	public static final MapCodec<SurfaceFossilStructure> CODEC = RecordCodecBuilder.mapCodec(p -> p.group(settingsCodec(p), Codec.floatRange(0.0F, 1.0F).fieldOf("chance_of_skeleton_trap").forGetter(p1 -> p1.chanceOfSkeletonTrap), HeightProvider.CODEC.fieldOf("height").forGetter(p1 -> p1.height)).apply(p, SurfaceFossilStructure::new));
	public final float chanceOfSkeletonTrap;
	public final HeightProvider height;

	public SurfaceFossilStructure(Structure.StructureSettings settings, float chanceOfSkeletonTrap, HeightProvider height)
	{
		super(settings);
		this.chanceOfSkeletonTrap = chanceOfSkeletonTrap;
		this.height = height;
	}

	@Override
	public Optional<Structure.GenerationStub> findGenerationPoint(Structure.GenerationContext context)
	{
		WorldgenRandom worldgenrandom = context.random();
		int i = context.chunkPos().getMinBlockX() + worldgenrandom.nextInt(16);
		int j = context.chunkPos().getMinBlockZ() + worldgenrandom.nextInt(16);
		int k = context.chunkGenerator().getMinY();
		WorldGenerationContext worldgenerationcontext = new WorldGenerationContext(context.chunkGenerator(), context.heightAccessor());
		int l = this.height.sample(worldgenrandom, worldgenerationcontext);
		NoiseColumn noisecolumn = context.chunkGenerator().getBaseColumn(i, j, context.heightAccessor(), context.randomState());
		BlockPos.MutableBlockPos mutableblockpos = new BlockPos.MutableBlockPos(i, l, j);

		while (l > k)
		{
			BlockState blockstate = noisecolumn.getBlock(l);
			BlockState blockstate1 = noisecolumn.getBlock(--l);

			if (DripstoneUtils.isEmptyOrWater(blockstate) && (blockstate1.is(Blocks.SOUL_SAND) || blockstate1.isFaceSturdy(EmptyBlockGetter.INSTANCE, mutableblockpos.setY(l), Direction.UP)))
			{
				break;
			}
		}

		if (l <= k)
		{
			return Optional.empty();
		}
		else
		{
			BlockPos blockpos = new BlockPos(i, l, j);
			return Optional.of(new Structure.GenerationStub(blockpos, p -> SurfaceFossilPieces.addPieces(context.structureTemplateManager(), p, worldgenrandom, blockpos, this.chanceOfSkeletonTrap)));
		}
	}

	@Override
	public StructureType<?> type()
	{
		return ModStructureTypes.SURFACE_FOSSIL.get();
	}
}