package com.github.mechalopa.regionesanomalae.world.item.crafting;

import com.github.mechalopa.regionesanomalae.registry.ModRecipes;
import com.github.mechalopa.regionesanomalae.util.ModTags;

import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

public class DyeDuplicateRecipe extends CustomRecipe
{
	public DyeDuplicateRecipe(CraftingBookCategory category)
	{
		super(category);
	}

	@Override
	public boolean matches(CraftingInput input, Level level)
	{
		int i = 0;
		boolean flag = false;
		ItemStack stack = ItemStack.EMPTY;

		for (int j = 0; j < input.size(); j++)
		{
			ItemStack stack1 = input.getItem(j);

			if (!stack1.isEmpty())
			{
				if (stack1.is(ModTags.ItemTags.DYE_DUPLICATION_INGREDIENTS))
				{
					i++;
					flag = true;
				}
				else
				{
					if (!isDuplicatableDyes(stack1) || !stack.isEmpty())
					{
						return false;
					}

					stack = stack1;
					i++;
				}
			}
		}

		return flag && !stack.isEmpty() && i >= 2 && i <= Math.min(9, stack.getItem().getDefaultMaxStackSize());
	}

	public static boolean isDuplicatableDyes(ItemStack stack)
	{
		return stack.getItem() instanceof DyeItem && !stack.is(ModTags.ItemTags.NOT_DUPLICATABLE_DYES);
	}

	@Override
	public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries)
	{
		int i = 0;
		ItemStack stack = ItemStack.EMPTY;

		for (int j = 0; j < input.size(); j++)
		{
			ItemStack stack1 = input.getItem(j);

			if (!stack1.isEmpty())
			{
				if (stack1.is(ModTags.ItemTags.DYE_DUPLICATION_INGREDIENTS))
				{
					i++;
				}
				else if (isDuplicatableDyes(stack1) && stack.isEmpty())
				{
					stack = stack1;
					i++;
				}
			}
		}

		return !stack.isEmpty() && i >= 2 && i <= Math.min(9, stack.getItem().getDefaultMaxStackSize()) ? new ItemStack(stack.getItem(), i) : ItemStack.EMPTY;
	}

	@Override
	public boolean canCraftInDimensions(int width, int height)
	{
		return width * height >= 2;
	}

	@Override
	public RecipeSerializer<?> getSerializer()
	{
		return ModRecipes.DYE_DUPLICATE.get();
	}
}