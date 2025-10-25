package com.github.mechalopa.regionesanomalae.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import com.github.mechalopa.regionesanomalae.registry.ModAttachmentTypes;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.horse.SkeletonHorse;
import net.minecraft.world.level.Level;

@Mixin(SkeletonHorse.class)
public abstract class SkeletonHorseMixin extends Entity
{
	public SkeletonHorseMixin(EntityType<?> entityType, Level level)
	{
		super(entityType, level);
	}

	@Shadow
	public int trapTime;

	@Inject(method = "Lnet/minecraft/world/entity/animal/horse/SkeletonHorse;aiStep()V", at = @At("HEAD"), locals = LocalCapture.CAPTURE_FAILEXCEPTION)
	public void regionesanomalae_aiStep(CallbackInfo info)
	{
		if (this.hasData(ModAttachmentTypes.IGNORE_TRAP_TIME.get()) && this.getData(ModAttachmentTypes.IGNORE_TRAP_TIME.get()))
		{
			this.trapTime = 0;
		}
	}

	@Inject(method = "Lnet/minecraft/world/entity/animal/horse/SkeletonHorse;setTrap(Z)V", at = @At("TAIL"), locals = LocalCapture.CAPTURE_FAILEXCEPTION)
	public void regionesanomalae_setTrap(boolean isTrap, CallbackInfo info)
	{
		if (!isTrap)
		{
			if (this.hasData(ModAttachmentTypes.IGNORE_TRAP_TIME.get()))
			{
				this.removeData(ModAttachmentTypes.IGNORE_TRAP_TIME.get());
			}
		}
	}
}