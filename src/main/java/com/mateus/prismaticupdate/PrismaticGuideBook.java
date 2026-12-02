package com.mateus.prismaticupdate;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.Filterable;
import net.minecraft.world.item.ItemStack;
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

        ItemStack guide = new ItemStack(ModItems.PRISMATIC_GUIDE_BOOK.get());
        if (!player.getInventory().add(guide)) {
            player.drop(guide, false);
        }
        player.getPersistentData().putBoolean(RECEIVED_GUIDE_KEY, true);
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
