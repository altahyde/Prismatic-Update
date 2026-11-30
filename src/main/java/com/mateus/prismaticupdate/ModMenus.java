package com.mateus.prismaticupdate;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMenus {

    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, "prismatic_update");

    public static final DeferredHolder<MenuType<?>, MenuType<PrismaticRefractorMenu>> PRISMATIC_REFRACTOR =
            MENUS.register("prismatic_refractor",
                    () -> IMenuTypeExtension.create(PrismaticRefractorMenu::new));

    public static void register(IEventBus eventBus) {
        MENUS.register(eventBus);
    }
}