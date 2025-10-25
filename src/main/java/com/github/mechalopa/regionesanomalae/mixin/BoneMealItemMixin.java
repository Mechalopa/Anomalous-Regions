package com.github.mechalopa.regionesanomalae.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.github.mechalopa.regionesanomalae.ModConfigs;
import com.github.mechalopa.regionesanomalae.world.item.MegabloomingFertilizerItem;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.ParticleUtils;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;

@Mixin(BoneMealItem.class)
public abstract class BoneMealItemMixin
{
	@Inject(method = "Lnet/minecraft/world/item/BoneMealItem;addGrowthParticles(Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;I)V", at = @At("HEAD"), cancellable = true)
	private static void regionesanomalae_addGrowthParticles(LevelAccessor level, BlockPos pos, int count, CallbackInfo info)
	{
		BlockState blockstate = level.getBlockState(pos);

		if (!(blockstate.getBlock() instanceof BonemealableBlock) && ModConfigs.cachedServer.MEGABLOOM_GROW_CHANCE > 0.0D && MegabloomingFertilizerItem.growableToMegabloom(blockstate))
		{
			ParticleUtils.spawnParticleInBlock(level, pos, count, ParticleTypes.HAPPY_VILLAGER);
			info.cancel();
		}
	}
}