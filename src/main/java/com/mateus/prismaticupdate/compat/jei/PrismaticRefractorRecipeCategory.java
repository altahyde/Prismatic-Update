package com.mateus.prismaticupdate.compat.jei;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import com.mateus.prismaticupdate.ModItems;

public class PrismaticRefractorRecipeCategory
        implements IRecipeCategory<PrismaticRefractorJeiPlugin.DisplayRecipe> {

    public static final RecipeType<PrismaticRefractorJeiPlugin.DisplayRecipe> RECIPE_TYPE =
            RecipeType.create("prismatic_update", "prismatic_refractor",
                    PrismaticRefractorJeiPlugin.DisplayRecipe.class);

    private static final int WIDTH = 190;
    private static final int HEIGHT = 72;

    private final IDrawable icon;

    public PrismaticRefractorRecipeCategory(IGuiHelper guiHelper) {
        icon = guiHelper.createDrawableItemStack(new ItemStack(ModItems.PRISMATIC_REFRACTOR_ITEM.get()));
    }

    @Override
    public RecipeType<PrismaticRefractorJeiPlugin.DisplayRecipe> getRecipeType() {
        return RECIPE_TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("block.prismatic_update.prismatic_refractor");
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
    public void setRecipe(
            IRecipeLayoutBuilder builder,
            PrismaticRefractorJeiPlugin.DisplayRecipe recipe,
            IFocusGroup focuses) {
        builder.addInputSlot(12, 20)
                .setStandardSlotBackground()
                .addItemStack(recipe.inputA());
        builder.addInputSlot(42, 20)
                .setStandardSlotBackground()
                .addItemStack(recipe.inputB());
        builder.addOutputSlot(156, 20)
                .setOutputSlotBackground()
                .addItemStack(recipe.output());
    }

    @Override
    public void draw(
            PrismaticRefractorJeiPlugin.DisplayRecipe recipe,
            mezz.jei.api.gui.ingredient.IRecipeSlotsView recipeSlotsView,
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY) {
        var font = Minecraft.getInstance().font;
        guiGraphics.drawString(font, ">", 91, 25, 0x404040, false);

        int seconds = recipe.ticks() / 20;
        String duration = "%d:%02d".formatted(seconds / 60, seconds % 60);
        guiGraphics.drawString(font,
                Component.translatable("jei.prismatic_update.refractor.duration", duration),
                8, 48, 0x404040, false);
        guiGraphics.drawString(font,
                Component.translatable("jei.prismatic_update.refractor.conditions"),
                8, 60, 0x404040, false);
    }
}
