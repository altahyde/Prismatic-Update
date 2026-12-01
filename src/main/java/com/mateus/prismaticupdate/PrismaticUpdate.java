package com.mateus.prismaticupdate;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(PrismaticUpdate.MODID)
public class PrismaticUpdate {
    public static final String MODID = "prismatic_update";

    public PrismaticUpdate(IEventBus modEventBus) {
        ModMenus.register(modEventBus);
        ModEntities.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModArmorMaterials.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModItems.register(modEventBus);
    }
}
