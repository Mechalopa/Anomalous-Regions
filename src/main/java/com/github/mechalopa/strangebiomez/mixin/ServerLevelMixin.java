package com.github.mechalopa.strangebiomez.mixin;

import java.util.function.Supplier;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;

import com.github.mechalopa.strangebiomez.util.ModTags;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.storage.WritableLevelData;

@Mixin(ServerLevel.class)
public abstract class ServerLevelMixin extends Level
{
	boolean forceSpawnSkeletonTrap = false;

	protected ServerLevelMixin(WritableLevelData levelData, ResourceKey<Level> dimension, RegistryAccess registryAccess, Holder<DimensionType> dimensionTypeRegistration, Supplier<ProfilerFiller> profiler, boolean isClientSide, boolean isDebug, long biomeZoomSeed, int maxChainedNeighborUpdates)
	{
		super(levelData, dimension, registryAccess, dimensionTypeRegistration, profiler, isClientSide, isDebug, biomeZoomSeed, maxChainedNeighborUpdates);
	}

	@Redirect(method = "Lnet/minecraft/server/level/ServerLevel;tickChunk(Lnet/minecraft/world/level/chunk/LevelChunk;I)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;isRainingAt(Lnet/minecraft/core/BlockPos;)Z"))
	private boolean redirectRainingAt(ServerLevel level, BlockPos blockpos)
	{
		this.forceSpawnSkeletonTrap = this.forceSpawnSkeletonTrapAt(level, blockpos);
		return level.isRainingAt(blockpos) || this.forceSpawnSkeletonTrap;
	}

	@ModifyVariable(method = "Lnet/minecraft/server/level/ServerLevel;tickChunk(Lnet/minecraft/world/level/chunk/LevelChunk;I)V", at = @At("STORE"), ordinal = 1)
	private boolean modifyFlag(boolean flag)
	{
		if (this.forceSpawnSkeletonTrap)
		{
			this.forceSpawnSkeletonTrap = false;
			return true;
		}
		else
		{
			return flag;
		}
	}

	private boolean forceSpawnSkeletonTrapAt(Level level, BlockPos pos)
	{
		if (!level.getBiome(pos).is(ModTags.BiomeTags.MORE_FREQUENT_SKELETON_TRAP_SPAWNS) || !level.isRaining() || !level.canSeeSky(pos) || level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING, pos).getY() > pos.getY())
		{
			return false;
		}
		else
		{
			return level.getGameRules().getBoolean(GameRules.RULE_DOMOBSPAWNING) && level.getRandom().nextDouble() < level.getCurrentDifficultyAt(pos).getEffectiveDifficulty() * 0.05D && !level.getBlockState(pos.below()).is(Blocks.LIGHTNING_ROD);
		}
	}
}