package com.mateus.prismaticupdate;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = "prismatic_update")
public class SolarCharging {

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        Level level = player.level();

        // Só no servidor, e só a cada 10 ticks (meio segundo) para não sobrecarregar
        if (level.isClientSide() || player.tickCount % 10 != 0) {
            return;
        }

        ItemStack chest = player.getItemBySlot(EquipmentSlot.CHEST);
        if (!(chest.getItem() instanceof SolarChestplateItem solar)) {
            return;
        }
        if (!isExposedToSun(player) || player.getAbilities().flying) {
            return; // sem sol (ou voando) não recarrega
        }

        int energy = SolarChestplateItem.getEnergy(chest);
        int capacity = solar.getCapacity();
        if (energy >= capacity) {
            return;
        }

        int gained = solar.getChargePerSecond() / 2; // 10 ticks = 0,5 segundo
        SolarChestplateItem.setEnergy(chest, Math.min(capacity, energy + gained));
    }

    // Dia, sem chuva, e a cabeça do jogador enxergando o céu aberto
    public static boolean isExposedToSun(Player player) {
        Level level = player.level();
        BlockPos headPos = BlockPos.containing(player.getEyePosition());
        return level.dimensionType().hasSkyLight()
                && level.isDay()
                && !level.isRaining()
                && level.canSeeSky(headPos);
    }
}