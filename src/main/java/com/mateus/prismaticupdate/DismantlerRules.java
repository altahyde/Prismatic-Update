package com.mateus.prismaticupdate;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.Tags;

import java.util.List;

public final class DismantlerRules {

    private DismantlerRules() {
    }

    public static boolean accepts(ItemStack stack) {
        return !stack.isEmpty()
                && (stack.is(Tags.Items.TOOLS)
                || stack.isDamageableItem()
                && !(stack.getItem() instanceof ArmorItem)
                && !stack.is(Tags.Items.ARMORS));
    }

    public static ItemStack recoveredMaterial(Level level, ItemStack tool) {
        ItemStack material = findIngredient(
                level, tool, level.getRecipeManager().getAllRecipesFor(RecipeType.CRAFTING), false);
        if (!material.isEmpty()) {
            return material;
        }
        return findIngredient(
                level, tool, level.getRecipeManager().getAllRecipesFor(RecipeType.SMITHING), true);
    }

    private static <T extends Recipe<?>> ItemStack findIngredient(
            Level level, ItemStack tool, List<RecipeHolder<T>> recipes, boolean searchBackward) {
        for (RecipeHolder<T> holder : recipes) {
            if (!holder.value().getResultItem(level.registryAccess()).is(tool.getItem())) {
                continue;
            }

            List<Ingredient> ingredients = holder.value().getIngredients();
            for (int step = 0; step < ingredients.size(); step++) {
                int index = searchBackward ? ingredients.size() - 1 - step : step;
                for (ItemStack candidate : ingredients.get(index).getItems()) {
                    if (!candidate.isEmpty()
                            && !candidate.is(Items.STICK)
                            && !candidate.isDamageableItem()) {
                        return candidate.copyWithCount(1);
                    }
                }
            }
        }
        return ItemStack.EMPTY;
    }
}
