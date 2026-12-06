package com.mateus.prismaticupdate;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = "prismatic_update")
public final class SolarChestplateEffects {

    private static final ResourceLocation ADVANCED_SPEED_MODIFIER = ResourceLocation.fromNamespaceAndPath(
            "prismatic_update", "solar_advanced_speed");
    private static final ResourceLocation ULTIMATE_SPEED_MODIFIER = ResourceLocation.fromNamespaceAndPath(
            "prismatic_update", "solar_ultimate_speed");

    private SolarChestplateEffects() {
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) {
            return;
        }

        ItemStack chestplate = player.getItemBySlot(EquipmentSlot.CHEST);
        boolean advanced = chestplate.is(ModItems.SOLAR_CHESTPLATE_ADVANCED.get());
        boolean ultimate = chestplate.is(ModItems.SOLAR_CHESTPLATE_ULTIMATE.get());

        AttributeInstance movementSpeed = player.getAttribute(Attributes.MOVEMENT_SPEED);
        if (movementSpeed != null) {
            updateSpeedModifier(movementSpeed, ADVANCED_SPEED_MODIFIER, advanced, 0.5);
            updateSpeedModifier(movementSpeed, ULTIMATE_SPEED_MODIFIER, ultimate, 1.0);
        }

        if (ultimate) {
            player.getFoodData().setSaturation(20.0F);
        }
    }

    private static void updateSpeedModifier(
            AttributeInstance attribute, ResourceLocation id, boolean enabled, double amount) {
        if (enabled && !attribute.hasModifier(id)) {
            attribute.addTransientModifier(new AttributeModifier(
                    id, amount, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
        } else if (!enabled && attribute.hasModifier(id)) {
            attribute.removeModifier(id);
        }
    }
}
