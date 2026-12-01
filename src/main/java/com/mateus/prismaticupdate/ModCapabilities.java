package com.mateus.prismaticupdate;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

@EventBusSubscriber(modid = "prismatic_update")
public class ModCapabilities {

    @SubscribeEvent
    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        // O "side" (lado) é ignorado: todos os lados usam as mesmas regras
        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                ModBlockEntities.PRISMATIC_REFRACTOR.get(),
                (blockEntity, side) -> blockEntity.getAutomationHandler());
    }
}