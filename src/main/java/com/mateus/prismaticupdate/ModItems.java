package com.mateus.prismaticupdate;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems("prismatic_update");

    public static final DeferredItem<Item> PRISMATIC_SHARD =
            ITEMS.registerSimpleItem("prismatic_shard");
    public static final DeferredItem<Item> RAW_PRISMATIC =
            ITEMS.registerSimpleItem("raw_prismatic");
    public static final DeferredItem<Item> PRISMATIC_INGOT =
            ITEMS.registerSimpleItem("prismatic_ingot");

    // O bloco do minério também precisa de um item para aparecer no inventário
    public static final DeferredItem<BlockItem> PRISMATIC_ORE_ITEM =
            ITEMS.registerSimpleBlockItem("prismatic_ore", ModBlocks.PRISMATIC_ORE);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
        eventBus.addListener(ModItems::addToCreativeTabs);
    }

    private static void addToCreativeTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(PRISMATIC_SHARD);
            event.accept(RAW_PRISMATIC);
            event.accept(PRISMATIC_INGOT);
        }
        if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            event.accept(PRISMATIC_ORE_ITEM);
        }
    }
}