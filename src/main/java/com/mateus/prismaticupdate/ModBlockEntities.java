package com.mateus.prismaticupdate;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, "prismatic_update");

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PrismaticRefractorBlockEntity>>
            PRISMATIC_REFRACTOR = BLOCK_ENTITIES.register("prismatic_refractor",
            () -> BlockEntityType.Builder.of(
                    PrismaticRefractorBlockEntity::new,
                    ModBlocks.PRISMATIC_REFRACTOR.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}