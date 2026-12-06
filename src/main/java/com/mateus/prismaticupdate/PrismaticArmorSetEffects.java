package com.mateus.prismaticupdate;

import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingKnockBackEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = PrismaticUpdate.MODID)
public class PrismaticArmorSetEffects {

    private static final float MAX_REDUCED_DAMAGE = 6.0F;
    private static final int NIGHT_VISION_DURATION_TICKS = 220;
    private static final int NIGHT_VISION_REFRESH_THRESHOLD_TICKS = 200;
    private static final EquipmentSlot[] PRISMATIC_ARMOR_SLOTS = {
            EquipmentSlot.HEAD,
            EquipmentSlot.CHEST,
            EquipmentSlot.LEGS,
            EquipmentSlot.FEET
    };
    private static final Map<LivingEntity, DamageContext> RECENT_DAMAGE =
            Collections.synchronizedMap(new WeakHashMap<>());

    private PrismaticArmorSetEffects() {
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        RECENT_DAMAGE.remove(player);
        if (player.level().isClientSide()
                || !player.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.PRISMATIC_HELMET.get())) {
            return;
        }

        MobEffectInstance nightVision = player.getEffect(MobEffects.NIGHT_VISION);
        if (nightVision == null || nightVision.getDuration() <= NIGHT_VISION_REFRESH_THRESHOLD_TICKS) {
            player.addEffect(new MobEffectInstance(
                    MobEffects.NIGHT_VISION, NIGHT_VISION_DURATION_TICKS, 0, true, false, false));
        }
    }

    @SubscribeEvent
    public static void onDamage(LivingDamageEvent.Pre event) {
        if (event.getEntity() instanceof Player player) {
            RECENT_DAMAGE.put(player, new DamageContext(
                    player.level().getGameTime(),
                    event.getNewDamage()));
        }
        applyPrismaticThorns(event);
    }

    private static void applyPrismaticThorns(LivingDamageEvent.Pre event) {
        LivingEntity wearer = event.getEntity();
        DamageSource source = event.getSource();
        Entity attacker = source.getEntity();
        if (attacker == null || attacker == wearer || event.getNewDamage() <= 0.0F
                || source.is(DamageTypes.THORNS)) {
            return;
        }

        for (EquipmentSlot slot : PRISMATIC_ARMOR_SLOTS) {
            ItemStack armor = wearer.getItemBySlot(slot);
            if (!isPrismaticArmor(armor) || wearer.getRandom().nextFloat() >= 0.45F) {
                continue;
            }

            attacker.hurt(wearer.damageSources().thorns(wearer), wearer.getRandom().nextInt(4) + 1);
            armor.hurtAndBreak(3, wearer, slot);
        }
    }

    private static boolean isPrismaticArmor(ItemStack stack) {
        return stack.is(ModItems.PRISMATIC_HELMET.get())
                || stack.is(ModItems.PRISMATIC_CHESTPLATE.get())
                || stack.is(ModItems.PRISMATIC_LEGGINGS.get())
                || stack.is(ModItems.PRISMATIC_BOOTS.get());
    }

    @SubscribeEvent
    public static void onKnockback(LivingKnockBackEvent event) {
        if (!(event.getEntity() instanceof Player player)) {
            return;
        }

        DamageContext context = RECENT_DAMAGE.remove(player);
        if (hasFullPrismaticSet(player)
                && context != null
                && context.gameTime() == player.level().getGameTime()
                && context.damage() <= MAX_REDUCED_DAMAGE) {
            event.setCanceled(true);
        }
    }

    private static boolean hasFullPrismaticSet(Player player) {
        return player.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.PRISMATIC_HELMET.get())
                && player.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.PRISMATIC_CHESTPLATE.get())
                && player.getItemBySlot(EquipmentSlot.LEGS).is(ModItems.PRISMATIC_LEGGINGS.get())
                && player.getItemBySlot(EquipmentSlot.FEET).is(ModItems.PRISMATIC_BOOTS.get());
    }

    private record DamageContext(long gameTime, float damage) {
    }
}
