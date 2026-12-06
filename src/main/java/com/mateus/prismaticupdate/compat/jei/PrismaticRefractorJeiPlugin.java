package com.mateus.prismaticupdate.compat.jei;

import java.util.List;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import com.mateus.prismaticupdate.ModItems;
import com.mateus.prismaticupdate.RefractorRecipes;

@JeiPlugin
public class PrismaticRefractorJeiPlugin implements IModPlugin {

    private static final ResourceLocation PLUGIN_ID = ResourceLocation.fromNamespaceAndPath(
            "prismatic_update", "jei_plugin");

    @Override
    public ResourceLocation getPluginUid() {
        return PLUGIN_ID;
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        var guiHelper = registration.getJeiHelpers().getGuiHelper();
        registration.addRecipeCategories(
                new PrismaticRefractorRecipeCategory(guiHelper),
                new SolarChestplateJeiCategory(guiHelper));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        List<DisplayRecipe> recipes = RefractorRecipes.RECIPES.stream()
                .map(recipe -> new DisplayRecipe(
                        new ItemStack(recipe.inputA().get()),
                        new ItemStack(recipe.inputB().get()),
                        new ItemStack(recipe.result().get(), recipe.resultCount()),
                        recipe.ticks()))
                .toList();
        registration.addRecipes(PrismaticRefractorRecipeCategory.RECIPE_TYPE, recipes);

        List<SolarChestplateJeiCategory.DisplayRecipe> solarUpgrades = List.of(
                solarUpgrade(ModItems.SOLAR_CHIP_BASIC.get(), ModItems.PRISMATIC_CHESTPLATE.get(),
                        ModItems.SOLAR_CHESTPLATE_BASIC.get()),
                solarUpgrade(ModItems.SOLAR_CHIP_ADVANCED.get(), ModItems.PRISMATIC_CHESTPLATE.get(),
                        ModItems.SOLAR_CHESTPLATE_ADVANCED.get()),
                solarUpgrade(ModItems.SOLAR_CHIP_ADVANCED.get(), ModItems.SOLAR_CHESTPLATE_BASIC.get(),
                        ModItems.SOLAR_CHESTPLATE_ADVANCED.get()),
                solarUpgrade(ModItems.SOLAR_CHIP_ULTIMATE.get(), ModItems.PRISMATIC_CHESTPLATE.get(),
                        ModItems.SOLAR_CHESTPLATE_ULTIMATE.get()),
                solarUpgrade(ModItems.SOLAR_CHIP_ULTIMATE.get(), ModItems.SOLAR_CHESTPLATE_BASIC.get(),
                        ModItems.SOLAR_CHESTPLATE_ULTIMATE.get()),
                solarUpgrade(ModItems.SOLAR_CHIP_ULTIMATE.get(), ModItems.SOLAR_CHESTPLATE_ADVANCED.get(),
                        ModItems.SOLAR_CHESTPLATE_ULTIMATE.get()));
        registration.addRecipes(SolarChestplateJeiCategory.RECIPE_TYPE, solarUpgrades);
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalysts(
                PrismaticRefractorRecipeCategory.RECIPE_TYPE,
                ModItems.PRISMATIC_REFRACTOR_ITEM.get());
        registration.addRecipeCatalysts(SolarChestplateJeiCategory.RECIPE_TYPE, Items.SMITHING_TABLE);
    }

    private static SolarChestplateJeiCategory.DisplayRecipe solarUpgrade(
            net.minecraft.world.item.Item template,
            net.minecraft.world.item.Item base,
            net.minecraft.world.item.Item result) {
        return new SolarChestplateJeiCategory.DisplayRecipe(
                new ItemStack(template),
                new ItemStack(base),
                new ItemStack(ModItems.PRISMATIC_INGOT.get()),
                new ItemStack(result));
    }

    public record DisplayRecipe(ItemStack inputA, ItemStack inputB, ItemStack output, int ticks) {
    }
}
