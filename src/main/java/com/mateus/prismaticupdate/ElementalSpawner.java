package com.mateus.prismaticupdate;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = "prismatic_update")
public class ElementalSpawner {

    // ---- Ajustes ----
    private static final double SPAWN_CHANCE = 1.0;     // 1.0 = 100%. Depois troque para 0.5 (50%)
    private static final int CHECK_INTERVAL = 100;      // confere a cada 5 segundos
    private static final int MIN_DISTANCE = 12;         // distância mínima do jogador
    private static final int MAX_DISTANCE = 24;         // mantém o Elemental dentro do alcance de perseguição
    private static final int NO_ELEMENTAL_RADIUS = 48;  // evita bloquear o spawn por um Elemental distante

    private static final String KEY_LAST_DAY = "prismatic_elemental_last_day";

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.tickCount % CHECK_INTERVAL != 0) {
            return;
        }
        if (!(player.level() instanceof ServerLevel level)) {
            return;
        }
        if (player.isSpectator()
                || level.dimension() != Level.OVERWORLD
                || !level.isDay()
                || level.getDifficulty() == Difficulty.PEACEFUL
                || !isPeak(level, player.blockPosition())) {
            return;
        }

        // Já houve o sorteio de hoje?
        long day = level.getDayTime() / 24000L;
        CompoundTag data = player.getPersistentData();
        if (data.contains(KEY_LAST_DAY) && data.getLong(KEY_LAST_DAY) == day) {
            return;
        }

        // Já existe um Elemental por perto? Então não precisa de outro
        AABB area = player.getBoundingBox().inflate(NO_ELEMENTAL_RADIUS, 128, NO_ELEMENTAL_RADIUS);
        if (!level.getEntitiesOfClass(PrismaticElemental.class, area).isEmpty()) {
            return;
        }

        // Sorteio do dia: se não saiu, só tenta de novo amanhã
        if (level.random.nextDouble() >= SPAWN_CHANCE) {
            data.putLong(KEY_LAST_DAY, day);
            return;
        }

        // Saiu: tenta colocar um Elemental. Se não achar lugar, tenta de novo em 5 segundos
        if (trySpawn(level, player)) {
            data.putLong(KEY_LAST_DAY, day);
        }
    }

    // Os três picos de montanha
    private static boolean isPeak(ServerLevel level, BlockPos pos) {
        Holder<Biome> biome = level.getBiome(pos);
        return biome.is(Biomes.JAGGED_PEAKS)
                || biome.is(Biomes.FROZEN_PEAKS)
                || biome.is(Biomes.STONY_PEAKS);
    }

    // Procura um ponto de superfície em volta do jogador e faz o Elemental nascer
    private static boolean trySpawn(ServerLevel level, Player player) {
        for (int attempt = 0; attempt < 40; attempt++) {
            double angle = level.random.nextDouble() * Math.PI * 2;
            double distance = MIN_DISTANCE + level.random.nextDouble() * (MAX_DISTANCE - MIN_DISTANCE);
            int x = Mth.floor(player.getX() + Math.cos(angle) * distance);
            int z = Mth.floor(player.getZ() + Math.sin(angle) * distance);

            // y = o primeiro bloco livre acima do chão
            int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
            BlockPos pos = new BlockPos(x, y, z);

            if (!isPeak(level, pos) || !level.canSeeSky(pos)) {
                continue;
            }
            // Precisa ter chão firme embaixo e espaço livre para o corpo dele
            if (!level.getBlockState(pos.below()).isFaceSturdy(level, pos.below(), Direction.UP)) {
                continue;
            }
            if (!level.noCollision(ModEntities.PRISMATIC_ELEMENTAL.get()
                    .getSpawnAABB(x + 0.5, y, z + 0.5))) {
                continue;
            }

            PrismaticElemental elemental =
                    ModEntities.PRISMATIC_ELEMENTAL.get().spawn(level, pos, MobSpawnType.EVENT);
            if (elemental != null) {
                return true;
            }
        }
        return false;
    }
}