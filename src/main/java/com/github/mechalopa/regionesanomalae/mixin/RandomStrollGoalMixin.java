package com.github.mechalopa.regionesanomalae.mixin;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.github.mechalopa.regionesanomalae.registry.ModAttachmentTypes;

import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.animal.horse.SkeletonHorse;

@Mixin(RandomStrollGoal.class)
public abstract class RandomStrollGoalMixin
{
	@Shadow
	@Final
	public PathfinderMob mob;

	@Inject(method = "canUse", at = @At("HEAD"), cancellable = true)
	public void regionesanomalae_canUse(CallbackInfoReturnable<Boolean> cir)
	{
		if (this.mob != null && this.mob instanceof SkeletonHorse skeletonhorse && skeletonhorse.isTrap() && skeletonhorse.hasData(ModAttachmentTypes.IS_FOSSIL_TRAP.get()) && skeletonhorse.getData(ModAttachmentTypes.IS_FOSSIL_TRAP.get()))
		{
			cir.setReturnValue(false);
		}
	}
}