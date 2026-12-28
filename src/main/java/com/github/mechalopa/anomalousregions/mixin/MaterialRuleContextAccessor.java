package com.github.mechalopa.anomalousregions.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.material.MaterialRuleContext;
import net.minecraft.world.level.levelgen.material.MaterialSystem;

@Mixin(MaterialRuleContext.class)
public interface MaterialRuleContextAccessor
{
	@Accessor("system")
	public MaterialSystem anomalousregions$system();
	
	@Accessor("randomState")
	public RandomState anomalousregions$randomState();
}