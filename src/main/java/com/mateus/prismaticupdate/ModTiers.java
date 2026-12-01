package com.mateus.prismaticupdate;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public class ModTiers {

    public static final Tier PRISMATIC = new SimpleTier(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL, // minera tudo que a netherite minera
            3000,   // durabilidade
            14.0F,  // velocidade de mineração
            5.0F,   // bônus de dano
            20,     // encantabilidade
            () -> Ingredient.of(ModItems.PRISMATIC_INGOT.get())); // material de reparo
}