package com.mateus.prismaticupdate;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;

// value = Dist.CLIENT: esta classe só existe no cliente (é só desenho na tela)
@EventBusSubscriber(modid = "prismatic_update", value = Dist.CLIENT)
public class BatteryHud {

    private static final ResourceLocation LAYER_ID = ResourceLocation.fromNamespaceAndPath("prismatic_update",
            "battery_hud");

    // ---- Posição e tamanho (ajuste aqui se quiser) ----
    private static final int MARGIN_LEFT = 18; // distância da borda esquerda
    private static final int MARGIN_BOTTOM = 27; // distância da borda de baixo
    private static final int BAR_WIDTH = 70;
    private static final int BAR_HEIGHT = 7;

    // Registra o medidor como uma "camada" da interface
    @SubscribeEvent
    public static void registerLayers(RegisterGuiLayersEvent event) {
        event.registerAboveAll(LAYER_ID, BatteryHud::render);
    }

    private static void render(GuiGraphics graphics, DeltaTracker deltaTracker) {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null || mc.options.hideGui || mc.screen instanceof ChatScreen) {
            return;
        }

        // Só aparece com o peitoral solar equipado
        ItemStack chest = player.getItemBySlot(EquipmentSlot.CHEST);
        if (!(chest.getItem() instanceof SolarChestplateItem solar)) {
            return;
        }

        int energy = SolarChestplateItem.getEnergy(chest);
        int capacity = solar.getCapacity();
        float fraction = Math.min(1.0F, (float) energy / capacity);

        int x = MARGIN_LEFT;
        int y = graphics.guiHeight() - MARGIN_BOTTOM;

        // Cor da barra: verde, amarelo ou vermelho
        int color;
        if (fraction > 0.5F) {
            color = 0xFF50DC78;
        } else if (fraction > 0.25F) {
            color = 0xFFF2D13C;
        } else {
            color = 0xFFE64A4A;
        }

        // Texto acima da barra
        Component label = Component.translatable("tooltip.prismatic_update.energy",
                energy / 1000, capacity / 1000);
        graphics.drawString(mc.font, label, x, y - 11, 0xFFFFFFFF, true);

        // Moldura, fundo e preenchimento da barra
        graphics.fill(x - 1, y - 1, x + BAR_WIDTH + 1, y + BAR_HEIGHT + 1, 0xFF000000);
        graphics.fill(x, y, x + BAR_WIDTH, y + BAR_HEIGHT, 0xFF2B2B2B);
        int filled = Math.round(BAR_WIDTH * fraction);
        if (filled > 0) {
            graphics.fill(x, y, x + filled, y + BAR_HEIGHT, color);
            // Faixa clara no topo, para dar um ar de brilho
            graphics.fill(x, y, x + filled, y + 1, 0x66FFFFFF);
        }

        // Sol ao lado da barra quando está recarregando
        boolean charging = energy < capacity
                && !player.getAbilities().flying
                && SolarCharging.isExposedToSun(player);
        if (charging) {
            int sx = x + BAR_WIDTH + 6;
            int sy = y + 1;
            int sun = 0xFFFFD84A;
            graphics.fill(sx, sy, sx + 3, sy + 3, sun); // centro
            graphics.fill(sx + 1, sy - 2, sx + 2, sy, sun); // raio de cima
            graphics.fill(sx + 1, sy + 3, sx + 2, sy + 5, sun); // raio de baixo
            graphics.fill(sx - 2, sy + 1, sx, sy + 2, sun); // raio da esquerda
            graphics.fill(sx + 3, sy + 1, sx + 5, sy + 2, sun); // raio da direita
        }
    }
}