package com.mateus.prismaticupdate.compat.jei;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class SolarChestplateJeiCategory implements IRecipeCategory<SolarChestplateJeiCategory.DisplayRecipe> {

    public static final RecipeType<DisplayRecipe> RECIPE_TYPE =
            RecipeType.create("prismatic_update", "solar_chestplate_upgrades", DisplayRecipe.class);

    private static final int WIDTH = 198;
    private static final int HEIGHT = 38;

    private final IDrawable icon;

    public SolarChestplateJeiCategory(IGuiHelper guiHelper) {
        icon = guiHelper.createDrawableItemStack(new ItemStack(Items.SMITHING_TABLE));
    }

    @Override
    public RecipeType<DisplayRecipe> getRecipeType() {
        return RECIPE_TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("jei.prismatic_update.solar_upgrades.title");
    }

    @Override
    public int getWidth() {
        return WIDTH;
    }

    @Override
    public int getHeight() {
        return HEIGHT;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, DisplayRecipe recipe, IFocusGroup focuses) {
        builder.addInputSlot(8, 10)
                .setStandardSlotBackground()
                .addItemStack(recipe.template());
        builder.addInputSlot(42, 10)
                .setStandardSlotBackground()
                .addItemStack(recipe.base());
        builder.addInputSlot(76, 10)
                .setStandardSlotBackground()
                .addItemStack(recipe.addition());
        builder.addOutputSlot(174, 10)
                .setOutputSlotBackground()
                .addItemStack(recipe.output());
    }

    @Override
    public void draw(DisplayRecipe recipe,
                     mezz.jei.api.gui.ingredient.IRecipeSlotsView recipeSlotsView,
                     GuiGraphics guiGraphics,
                     double mouseX,
                     double mouseY) {
        var font = net.minecraft.client.Minecraft.getInstance().font;
        guiGraphics.drawString(font, "+", 29, 15, 0x404040, false);
        guiGraphics.drawString(font, "+", 63, 15, 0x404040, false);
        guiGraphics.drawString(font, ">", 142, 15, 0x404040, false);
    }

    public record DisplayRecipe(ItemStack template, ItemStack base, ItemStack addition, ItemStack output) {
    }
}
