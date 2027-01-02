package com.github.mechalopa.anomalousregions.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.github.mechalopa.anomalousregions.registry.ModAttachmentTypes;

import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.equine.SkeletonHorse;

@Mixin(Animal.class)
public abstract class AnimalMixin
{
	@Inject(method = "Lnet/minecraft/world/entity/animal/Animal;removeWhenFarAway(D)Z", at = @At("HEAD"), cancellable = true)
	public void anomalousregions$removeWhenFarAway(double distSqr, CallbackInfoReturnable<Boolean> cir)
	{
		Object object = this;

		if (object instanceof SkeletonHorse skeletonHorse)
		{
			if (skeletonHorse.hasData(ModAttachmentTypes.IS_NATURALLY_SPAWNED_SKELETON_HORSE.get()))
			{
				cir.setReturnValue(true);
			}
		}
	}
}