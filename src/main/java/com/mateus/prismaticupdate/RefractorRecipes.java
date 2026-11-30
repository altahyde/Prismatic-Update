package com.mateus.prismaticupdate;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.List;
import java.util.function.Supplier;

public class RefractorRecipes {

    public record Recipe(Supplier<Item> inputA, Supplier<Item> inputB,
                         Supplier<Item> result, int resultCount, int ticks) {

        // As duas entradas podem estar em qualquer um dos dois espaços
        public boolean matches(ItemStack first, ItemStack second) {
            return (first.is(inputA.get()) && second.is(inputB.get()))
                    || (first.is(inputB.get()) && second.is(inputA.get()));
        }

        public boolean usesIngredient(ItemStack stack) {
            return stack.is(inputA.get()) || stack.is(inputB.get());
        }
    }

    // 20 ticks = 1 segundo de sol
    public static final List<Recipe> RECIPES = List.of(
            // 1 lingote prismático + 1 fragmento de ametista -> 2 fragmentos (2 minutos)
            new Recipe(() -> ModItems.PRISMATIC_INGOT.get(), () -> Items.AMETHYST_SHARD,
                    () -> ModItems.PRISMATIC_SHARD.get(), 2, 2400),
            // 1 lingote de netherite + 1 estrela do Nether -> 1 catalisador (5 minutos)
            new Recipe(() -> Items.NETHERITE_INGOT, () -> Items.NETHER_STAR,
                    () -> ModItems.PRISMATIC_CATALYST.get(), 1, 6000)
    );

    // Acha a receita que combina com os dois espaços de entrada (ou null)
    public static Recipe find(ItemStack first, ItemStack second) {
        if (first.isEmpty() || second.isEmpty()) {
            return null;
        }
        for (Recipe recipe : RECIPES) {
            if (recipe.matches(first, second)) {
                return recipe;
            }
        }
        return null;
    }

    // Esse item é ingrediente de alguma receita?
    public static boolean isIngredient(ItemStack stack) {
        for (Recipe recipe : RECIPES) {
            if (recipe.usesIngredient(stack)) {
                return true;
            }
        }
        return false;
    }
}