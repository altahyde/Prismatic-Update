package com.mateus.prismaticupdate;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

@EventBusSubscriber(modid = "prismatic_update", value = Dist.CLIENT)
public class RefractorClientEvents {

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenus.PRISMATIC_REFRACTOR.get(), PrismaticRefractorScreen::new);
    }
}