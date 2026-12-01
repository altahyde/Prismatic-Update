package com.mateus.prismaticupdate;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

@EventBusSubscriber(modid = PrismaticUpdate.MODID)
public final class PrismaticAuroraEvent {

    private static final long TICKS_PER_DAY = 24_000L;
    private static final int EVENT_DURATION = 3_600;
    private static ServerLevel lastAnnouncedLevel;
    private static long lastAnnouncedDay = Long.MIN_VALUE;

    private PrismaticAuroraEvent() {
    }

    public static boolean isActive(ServerLevel level) {
        if (level.dimension() != Level.OVERWORLD) {
            return false;
        }

        long day = Math.floorDiv(level.getDayTime(), TICKS_PER_DAY);
        long timeOfDay = Math.floorMod(level.getDayTime(), TICKS_PER_DAY);
        int startTime = getStartTime(level, day);
        return startTime >= 0
                && timeOfDay >= startTime
                && timeOfDay < startTime + EVENT_DURATION;
    }

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        ServerLevel level = event.getServer().getLevel(Level.OVERWORLD);
        if (level == null) {
            return;
        }

        long dayTime = level.getDayTime();
        long day = Math.floorDiv(dayTime, TICKS_PER_DAY);
        if (Math.floorMod(dayTime, TICKS_PER_DAY) == getStartTime(level, day)
                && (lastAnnouncedLevel != level || lastAnnouncedDay != day)) {
            lastAnnouncedLevel = level;
            lastAnnouncedDay = day;
            Component message = Component.translatable("message.prismatic_update.aurora_started");
            for (ServerPlayer player : level.players()) {
                player.displayClientMessage(message, false);
            }
        }
    }

    private static int getStartTime(ServerLevel level, long day) {
        long seed = level.getServer().getWorldData().worldGenOptions().seed();
        RandomSource random = RandomSource.create(seed ^ day * 341_873_128_712L);
        if (random.nextInt(8) != 0) {
            return -1;
        }
        return 13_000 + random.nextInt(7_000);
    }
}
