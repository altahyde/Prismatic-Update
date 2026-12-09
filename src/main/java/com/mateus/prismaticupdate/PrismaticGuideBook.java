package com.mateus.prismaticupdate;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.Filterable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.WrittenBookContent;
import net.minecraft.world.level.saveddata.SavedData;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import java.util.List;
import java.util.UUID;
import java.util.HashSet;
import java.util.Set;

@EventBusSubscriber(modid = PrismaticUpdate.MODID)
public class PrismaticGuideBook {

    private static final String RECEIVED_GUIDE_DATA_NAME = "prismatic_update_guide";

    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }

        GuideBookData data = player.serverLevel().getDataStorage().computeIfAbsent(
                new SavedData.Factory<>(GuideBookData::new, GuideBookData::load),
                RECEIVED_GUIDE_DATA_NAME);

        if (data.hasReceivedGuide(player.getUUID())) {
            return;
        }

        ItemStack guide = new ItemStack(ModItems.PRISMATIC_GUIDE_BOOK.get());
        if (!player.getInventory().add(guide)) {
            player.drop(guide, false);
        }
        data.markGuideReceived(player.getUUID());
    }

    private static final class GuideBookData extends SavedData {
        private final Set<UUID> receivedPlayers = new HashSet<>();

        boolean hasReceivedGuide(UUID uuid) {
            return receivedPlayers.contains(uuid);
        }

        void markGuideReceived(UUID uuid) {
            receivedPlayers.add(uuid);
            setDirty();
        }

        static GuideBookData load(CompoundTag tag, HolderLookup.Provider registries) {
            GuideBookData data = new GuideBookData();
            ListTag players = tag.getList("ReceivedPlayers", StringTag.TAG_STRING);
            for (int i = 0; i < players.size(); i++) {
                try {
                    data.receivedPlayers.add(UUID.fromString(players.getString(i)));
                } catch (IllegalArgumentException ignored) {
                }
            }
            return data;
        }

        @Override
        public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
            ListTag players = new ListTag();
            for (UUID uuid : receivedPlayers) {
                players.add(StringTag.valueOf(uuid.toString()));
            }
            tag.put("ReceivedPlayers", players);
            return tag;
        }
    }

    public static WrittenBookContent createContent() {
        return new WrittenBookContent(
                Filterable.passThrough("Prismatic Update Guide"),
                "altahyde",
                0,
                List.of(
                        Filterable.passThrough(Component.translatable("book.prismatic_update.guide.page1")),
                        Filterable.passThrough(Component.translatable("book.prismatic_update.guide.page2")),
                        Filterable.passThrough(Component.translatable("book.prismatic_update.guide.page3")),
                        Filterable.passThrough(Component.translatable("book.prismatic_update.guide.page4")),
                        Filterable.passThrough(Component.translatable("book.prismatic_update.guide.page5")),
                        Filterable.passThrough(Component.translatable("book.prismatic_update.guide.page6")),
                        Filterable.passThrough(Component.translatable("book.prismatic_update.guide.page7")),
                        Filterable.passThrough(Component.translatable("book.prismatic_update.guide.page8")),
                        Filterable.passThrough(Component.translatable("book.prismatic_update.guide.page9")),
                        Filterable.passThrough(Component.translatable("book.prismatic_update.guide.page10")),
                        Filterable.passThrough(Component.translatable("book.prismatic_update.guide.page11"))),
                true);
    }
}
