package com.github.mechalopa.regionesanomalae.mixin;

import java.util.ArrayList;
import java.util.List;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import com.github.mechalopa.regionesanomalae.util.ModTags;
import com.google.common.collect.Lists;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

@Mixin(ShearsItem.class)
public abstract class ShearsItemMixin
{
	@ModifyArg(method = "Lnet/minecraft/world/item/ShearsItem;createToolProperties()Lnet/minecraft/world/item/component/Tool;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/component/Tool;<init>(Ljava/util/List;FI)V"), index = 0)
	private static List<Tool.Rule> modifyRule(List<Tool.Rule> list)
	{
		ArrayList<Tool.Rule> list1 = Lists.newArrayList(list);
		list1.add(Tool.Rule.overrideSpeed(ModTags.BlockTags.MEGABLOOM_PETALS, 15.0F));
		list1.add(Tool.Rule.overrideSpeed(ModTags.BlockTags.LICHEN, 2.0F));
		return list1;
	}

	@Inject(method = "mineBlock", at = @At("RETURN"), cancellable = true, locals = LocalCapture.CAPTURE_FAILEXCEPTION)
	public void regionesanomalae_mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity entity, CallbackInfoReturnable<Boolean> cir)
	{
		if (state.is(ModTags.BlockTags.MEGABLOOM_PETALS))
		{
			cir.setReturnValue(true);
		}
	}
}