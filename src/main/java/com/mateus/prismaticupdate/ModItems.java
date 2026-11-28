package com.mateus.prismaticupdate;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    // Lista de itens do mod, registrada com o nosso mod id
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems("prismatic_update");

    // O primeiro item: o fragmento prismático
    public static final DeferredItem<Item> PRISMATIC_SHARD =
            ITEMS.registerSimpleItem("prismatic_shard");

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
        eventBus.addListener(ModItems::addToCreativeTabs);
    }

    // Coloca o item na aba "Ingredientes" do modo criativo
    private static void addToCreativeTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(PRISMATIC_SHARD);
        }
    }
}