package com.mateus.prismaticupdate;

import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.event.entity.living.LivingFallEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = "prismatic_update")
public class SolarFlight {

    // Identificação do "modificador" que liga o voo
    private static final ResourceLocation FLIGHT_MODIFIER_ID = ResourceLocation.fromNamespaceAndPath("prismatic_update",
            "solar_flight");

    // Chaves guardadas no jogador
    private static final String KEY_FLIGHT_TICKS = "prismatic_flight_ticks";
    private static final String KEY_EXHAUSTED = "prismatic_flight_exhausted";
    private static final String KEY_NO_FALL = "prismatic_no_fall_damage";

    // ---- Ajustes de balanceamento ----
    private static final int ENERGY_COST_PER_SECOND = 1000; // 1 kFE por segundo de voo
    private static final int DRAIN_INTERVAL = 5; // desconta a cada 5 ticks
    private static final int SLOW_FALL_TICKS = 40; // 5 s de queda lenta
    private static final int WARNING_SECONDS = 3; // aviso vermelho

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) {
            return;
        }
        // No criativo e no espectador, deixamos o jogo cuidar do voo
        if (player.isCreative() || player.isSpectator()) {
            return;
        }

        CompoundTag data = player.getPersistentData();
        ItemStack chest = player.getItemBySlot(EquipmentSlot.CHEST);

        // Sem peitoral solar: sem voo
        if (!(chest.getItem() instanceof SolarChestplateItem solar)) {
            setFlightAllowed(player, false);
            data.putInt(KEY_FLIGHT_TICKS, 0);
            data.putBoolean(KEY_EXHAUSTED, false);
            data.putBoolean(KEY_NO_FALL, false);
            return;
        }

        // Tocou o chão: reinicia a contagem do voo
        if (player.onGround()) {
            data.putInt(KEY_FLIGHT_TICKS, 0);
            data.putBoolean(KEY_EXHAUSTED, false);
            data.putBoolean(KEY_NO_FALL, false);
        }

        int energy = SolarChestplateItem.getEnergy(chest);
        int maxTicks = solar.getMaxFlightSeconds() * 20;
        int flightTicks = data.getInt(KEY_FLIGHT_TICKS);
        int costPerInterval = ENERGY_COST_PER_SECOND * DRAIN_INTERVAL / 20;

        boolean canFly = !data.getBoolean(KEY_EXHAUSTED)
                && energy >= costPerInterval
                && flightTicks < maxTicks;

        setFlightAllowed(player, canFly);
        if (!canFly || !player.getAbilities().flying) {
            return;
        }

        // ---- O jogador está voando ----
        flightTicks++;
        data.putInt(KEY_FLIGHT_TICKS, flightTicks);

        if (flightTicks % DRAIN_INTERVAL == 0) {
            energy -= costPerInterval;
            SolarChestplateItem.setEnergy(chest, energy);
        }

        // Mensagem na barra de ação, a cada meio segundo
        if (flightTicks % 10 == 0) {
            int secondsLeft = Math.min((maxTicks - flightTicks) / 20, energy / ENERGY_COST_PER_SECOND);
            MutableComponent message = Component.translatable(
                    "message.prismatic_update.flight_status", Math.max(0, secondsLeft), energy / 1000);
            message.withStyle(secondsLeft <= WARNING_SECONDS ? ChatFormatting.RED : ChatFormatting.AQUA);
            player.displayClientMessage(message, true);
        }

        // Acabou o tempo ou a bateria
        if (energy < costPerInterval || flightTicks >= maxTicks) {
            endFlight(player, solar, data);
        }
    }

    // Liga ou desliga o voo criativo do jogador
    private static void setFlightAllowed(Player player, boolean allowed) {
        AttributeInstance attribute = player.getAttribute(NeoForgeMod.CREATIVE_FLIGHT);
        if (attribute == null) {
            return;
        }
        boolean hasModifier = attribute.hasModifier(FLIGHT_MODIFIER_ID);
        if (allowed && !hasModifier) {
            attribute.addTransientModifier(new AttributeModifier(
                    FLIGHT_MODIFIER_ID, 1.0, AttributeModifier.Operation.ADD_VALUE));
        } else if (!allowed && hasModifier) {
            attribute.removeModifier(FLIGHT_MODIFIER_ID);
            player.getAbilities().flying = false;
            player.onUpdateAbilities();
        }
    }

    // Termina o voo: básico e avançado ganham queda lenta; o ultimate não leva dano
    // de queda
    private static void endFlight(Player player, SolarChestplateItem solar, CompoundTag data) {
        data.putBoolean(KEY_EXHAUSTED, true);
        setFlightAllowed(player, false);

        if (solar.getTier() >= 3) {
            data.putBoolean(KEY_NO_FALL, true);
        } else {
            player.addEffect(new MobEffectInstance(
                    MobEffects.SLOW_FALLING, SLOW_FALL_TICKS, 0, false, false, true));
        }
        player.displayClientMessage(
                Component.translatable("message.prismatic_update.flight_ended")
                        .withStyle(ChatFormatting.RED),
                true);
    }

    // Anula o dano de queda do ultimate depois que o voo acabou
    @SubscribeEvent
    public static void onFall(LivingFallEvent event) {
        if (event.getEntity() instanceof Player player
                && player.getPersistentData().getBoolean(KEY_NO_FALL)) {
            event.setDamageMultiplier(0.0F);
        }
    }
}