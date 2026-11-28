package com.mateus.prismaticupdate;

import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks("prismatic_update");

    public static final DeferredBlock<PrismaticOreBlock> PRISMATIC_ORE = BLOCKS.registerBlock(
            "prismatic_ore",
            PrismaticOreBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(25.0F, 1200.0F)          // dureza e resistência a explosão
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)
                    // acende com luz 9 (igual à redstone) quando LIT = true
                    .lightLevel(state -> state.getValue(PrismaticOreBlock.LIT) ? 9 : 0));

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}