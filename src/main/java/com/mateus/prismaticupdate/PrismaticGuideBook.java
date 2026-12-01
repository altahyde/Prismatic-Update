package com.mateus.prismaticupdate;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.Filterable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.WrittenBookContent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import java.util.List;

@EventBusSubscriber(modid = PrismaticUpdate.MODID)
public class PrismaticGuideBook {

    private static final String RECEIVED_GUIDE_KEY = "PrismaticUpdateGuideReceived";

    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)
                || player.getPersistentData().getBoolean(RECEIVED_GUIDE_KEY)) {
            return;
        }

        ItemStack guide = new ItemStack(Items.WRITTEN_BOOK);
        guide.set(DataComponents.CUSTOM_NAME, Component.translatable("item.prismatic_update.guide_book"));
        guide.set(DataComponents.WRITTEN_BOOK_CONTENT, new WrittenBookContent(
                Filterable.passThrough("Prismatic Update Guide"),
                "Prismatic Update",
                0,
                List.of(
                        Filterable.passThrough(Component.translatable("book.prismatic_update.guide.page1")),
                        Filterable.passThrough(Component.translatable("book.prismatic_update.guide.page2")),
                        Filterable.passThrough(Component.translatable("book.prismatic_update.guide.page3")),
                        Filterable.passThrough(Component.translatable("book.prismatic_update.guide.page4")),
                        Filterable.passThrough(Component.translatable("book.prismatic_update.guide.page5")),
                        Filterable.passThrough(Component.translatable("book.prismatic_update.guide.page6"))),
                true));

        if (!player.getInventory().add(guide)) {
            player.drop(guide, false);
        }
        player.getPersistentData().putBoolean(RECEIVED_GUIDE_KEY, true);
    }
}
