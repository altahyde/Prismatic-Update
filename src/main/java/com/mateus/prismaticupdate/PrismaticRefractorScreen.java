package com.mateus.prismaticupdate;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

import java.util.ArrayList;
import java.util.List;

public class PrismaticRefractorScreen extends AbstractContainerScreen<PrismaticRefractorMenu> {

    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
            "prismatic_update", "textures/gui/prismatic_refractor.png");

    // Posições dentro da janela
    private static final int ARROW_X = 68;
    private static final int ARROW_Y = 36;
    private static final int ARROW_W = 24;
    private static final int ARROW_H = 16;
    private static final int SUN_X = 15;
    private static final int SUN_Y = 36;
    private static final int SUN_SIZE = 16;

    public PrismaticRefractorScreen(PrismaticRefractorMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = leftPos;
        int y = topPos;

        // Fundo da janela
        graphics.blit(TEXTURE, x, y, 0, 0, imageWidth, imageHeight);

        // Seta de progresso (preenche da esquerda para a direita)
        int arrow = menu.getScaledProgress();
        if (arrow > 0) {
            graphics.blit(TEXTURE, x + ARROW_X, y + ARROW_Y, 176, 0, arrow, ARROW_H);
        }

        // Sol aceso ou apagado
        graphics.blit(TEXTURE, x + SUN_X, y + SUN_Y, menu.isSunny() ? 176 : 192, 20, SUN_SIZE, SUN_SIZE);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
        renderMachineTooltips(graphics, mouseX, mouseY);
    }

    // Textos ao passar o mouse sobre a seta e sobre o sol
    private void renderMachineTooltips(GuiGraphics graphics, int mouseX, int mouseY) {
        if (isOver(mouseX, mouseY, ARROW_X, ARROW_Y, ARROW_W, ARROW_H)) {
            List<Component> lines = new ArrayList<>();
            if (menu.getMaxProgress() > 0) {
                int percent = menu.getProgress() * 100 / menu.getMaxProgress();
                int secondsLeft = (menu.getMaxProgress() - menu.getProgress()) / 20;
                String time = String.format("%d:%02d", secondsLeft / 60, secondsLeft % 60);
                lines.add(Component.translatable("gui.prismatic_update.refractor.progress", percent));
                lines.add(Component.translatable("gui.prismatic_update.refractor.time_left", time)
                        .withStyle(ChatFormatting.GRAY));
            } else {
                lines.add(Component.translatable("gui.prismatic_update.refractor.idle"));
            }
            graphics.renderComponentTooltip(font, lines, mouseX, mouseY);
        } else if (isOver(mouseX, mouseY, SUN_X, SUN_Y, SUN_SIZE, SUN_SIZE)) {
            String key = menu.isSunny()
                    ? "gui.prismatic_update.refractor.sun_ok"
                    : "gui.prismatic_update.refractor.sun_missing";
            graphics.renderTooltip(font, Component.translatable(key), mouseX, mouseY);
        }
    }

    private boolean isOver(int mouseX, int mouseY, int x, int y, int width, int height) {
        int left = leftPos + x;
        int top = topPos + y;
        return mouseX >= left && mouseX < left + width && mouseY >= top && mouseY < top + height;
    }
}