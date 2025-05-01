package com.github.mechalopa.strangebiomez.mixin;

import java.util.ArrayList;
import java.util.List;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import com.github.mechalopa.strangebiomez.util.ModTags;
import com.google.common.collect.Lists;

import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.item.component.Tool;

@Mixin(ShearsItem.class)
public abstract class ShearsItemMixin
{
	@ModifyArg(method = "createToolProperties", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/component/Tool;<init>(Ljava/util/List;FI)V"), index = 0)
	private static List<Tool.Rule> modifyRule(List<Tool.Rule> list)
	{
		ArrayList<Tool.Rule> list1 = Lists.newArrayList(list);
		list1.add(Tool.Rule.overrideSpeed(ModTags.BlockTags.LICHEN, 2.0F));
		return list1;
	}
}