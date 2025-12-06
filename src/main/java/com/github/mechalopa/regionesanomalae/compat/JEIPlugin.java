package com.github.mechalopa.regionesanomalae.compat;

import java.util.ArrayList;
import java.util.List;

import com.github.mechalopa.regionesanomalae.RegionesAnomalae;
import com.github.mechalopa.regionesanomalae.util.ModTags;
import com.github.mechalopa.regionesanomalae.world.item.crafting.DyeDuplicateRecipe;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.NonNullList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.ShapelessRecipe;

@JeiPlugin
public class JEIPlugin implements IModPlugin
{
	@Override
	public ResourceLocation getPluginUid()
	{
		return ResourceLocation.fromNamespaceAndPath(RegionesAnomalae.MODID, RegionesAnomalae.MODID);
	}

	@Override
	public void registerRecipes(IRecipeRegistration registration)
	{
		Minecraft minecraft = Minecraft.getInstance();
		ClientLevel clientlevel = minecraft.level;

		if (clientlevel != null)
		{
			Iterable<RecipeHolder<?>> recipes = clientlevel.getRecipeManager().getRecipes();
			List<RecipeHolder<CraftingRecipe>> craftingRecipes = new ArrayList<RecipeHolder<CraftingRecipe>>();

			for (RecipeHolder<?> recipe : recipes)
			{
				if (recipe != null && recipe.value() != null && recipe.value() instanceof DyeDuplicateRecipe)
				{
					int i = 0;
					Iterable<ItemStack> stacks = registration.getIngredientManager().getAllItemStacks().stream().filter(p -> {
						return !p.isEmpty() && p.getItem() != null && p.getItem() instanceof DyeItem && p.getItem().getDefaultMaxStackSize() >= 2;
					}).toList();

					for (ItemStack stack : stacks)
					{
						for (int j = 2; j <= Math.min(9, stack.getItem().getDefaultMaxStackSize()); j++)
						{
							craftingRecipes.add(createDyeDuplicateRecipe("dye.duplicate." + i, CraftingBookCategory.MISC, stack.getItem(), j));
						}

						i++;
					}

					break;
				}
			}

			registration.addRecipes(RecipeTypes.CRAFTING, craftingRecipes);
		}
	}

	private static RecipeHolder<CraftingRecipe> createDyeDuplicateRecipe(String name, CraftingBookCategory category, Item dyeitem, int count)
	{
		NonNullList<Ingredient> ingredients = NonNullList.withSize(count, Ingredient.of(ModTags.ItemTags.DYE_DUPLICATION_INGREDIENTS));
		ingredients.set(0, Ingredient.of(dyeitem));
		ResourceLocation id = ResourceLocation.fromNamespaceAndPath(RegionesAnomalae.MODID, name + "." + count);
		CraftingRecipe recipe = new ShapelessRecipe("jei." + RegionesAnomalae.MODID + "." + name + "." + count, CraftingBookCategory.MISC, new ItemStack(dyeitem, count), ingredients);
		return new RecipeHolder<>(id, recipe);
	}
}