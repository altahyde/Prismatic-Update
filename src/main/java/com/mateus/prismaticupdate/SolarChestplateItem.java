package com.mateus.prismaticupdate;

import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;

import java.util.List;

public class SolarChestplateItem extends ArmorItem {

    private static final String ENERGY_KEY = "prismatic_energy";

    private final int tier; // 1 = básico, 2 = avançado, 3 = ultimate

    public SolarChestplateItem(Holder<ArmorMaterial> material, Item.Properties properties, int tier) {
        super(material, ArmorItem.Type.CHESTPLATE, properties);
        this.tier = tier;
    }

    public int getTier() {
        return tier;
    }

    // Capacidade da bateria, em FE
    public int getCapacity() {
        return switch (tier) {
            case 1 -> 60_000;
            case 2 -> 200_000;
            default -> 600_000;
        };
    }

    // Recarga sob o sol, em FE por segundo
    public int getChargePerSecond() {
        return switch (tier) {
            case 1 -> 500;
            case 2 -> 2_500;
            default -> 10_000;
        };
    }

    // Tempo máximo de voo contínuo, em segundos (será usado na etapa 4B)
    public int getMaxFlightSeconds() {
        return switch (tier) {
            case 1 -> 10;
            case 2 -> 20;
            default -> 30;
        };
    }

    // Lê a energia guardada no item
    public static int getEnergy(ItemStack stack) {
        return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY)
                .copyTag()
                .getInt(ENERGY_KEY);
    }

    // Grava a energia no item
    public static void setEnergy(ItemStack stack, int energy) {
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putInt(ENERGY_KEY, energy));
    }

    // Texto que aparece ao passar o mouse sobre o item
    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context,
                                List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        tooltip.add(Component.translatable("tooltip.prismatic_update.energy",
                getEnergy(stack) / 1000, getCapacity() / 1000).withStyle(ChatFormatting.AQUA));
        tooltip.add(Component.translatable("tooltip.prismatic_update.flight_time",
                getMaxFlightSeconds()).withStyle(ChatFormatting.GRAY));
        if (tier == 2) {
            tooltip.add(Component.translatable("tooltip.prismatic_update.solar_advanced_bonus")
                    .withStyle(ChatFormatting.GREEN));
        } else if (tier == 3) {
            tooltip.add(Component.translatable("tooltip.prismatic_update.solar_ultimate_bonus")
                    .withStyle(ChatFormatting.GOLD));
        }
    }
}