package com.github.mechalopa.regionesanomalae.registry;

import com.github.mechalopa.regionesanomalae.RegionesAnomalae;
import com.github.mechalopa.regionesanomalae.world.item.crafting.DyeDuplicateRecipe;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipes
{
	private static final DeferredRegister<RecipeSerializer<?>> REGISTRY = DeferredRegister.create(Registries.RECIPE_SERIALIZER, RegionesAnomalae.MODID);

	public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<DyeDuplicateRecipe>> DYE_DUPLICATE = REGISTRY.register("dye_duplicate", () -> new SimpleCraftingRecipeSerializer<>(DyeDuplicateRecipe::new));

	@SubscribeEvent
	public static void register(IEventBus eventBus)
	{
		REGISTRY.register(eventBus);
	}
}