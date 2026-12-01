package com.mateus.prismaticupdate;

import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.world.level.block.Block;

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
                    .lightLevel(state -> state.getValue(PrismaticOreBlock.LIT)
                            || state.getValue(PrismaticOreBlock.AURORA) ? 9 : 0));

    public static final DeferredBlock<Block> ESTOPORANIO_ORE = BLOCKS.registerSimpleBlock(
            "estoporanio_ore",
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .strength(3.0F, 3.0F)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)
                    .lightLevel(state -> 5));

    public static final DeferredBlock<Block> DEEPSLATE_ESTOPORANIO_ORE = BLOCKS.registerSimpleBlock(
            "deepslate_estoporanio_ore",
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .strength(4.5F, 3.0F)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.DEEPSLATE)
                    .lightLevel(state -> 5));

    public static final DeferredBlock<PrismaticRefractorBlock> PRISMATIC_REFRACTOR = BLOCKS.registerBlock(
            "prismatic_refractor",
            PrismaticRefractorBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(3.5F, 6.0F)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)
                    // luz 10 enquanto está funcionando
                    .lightLevel(state -> state.getValue(PrismaticRefractorBlock.WORKING) ? 10 : 0));

        public static final DeferredBlock<Block> PRISMATIC_BLOCK = BLOCKS.registerSimpleBlock(
            "prismatic_block",
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_MAGENTA)
                    .strength(20.0F, 1200.0F)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.NETHERITE_BLOCK));

    public static final DeferredBlock<Block> ESTOPORANIO_BLOCK = BLOCKS.registerSimpleBlock(
                    "estoporanio_block",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.COLOR_RED)
                            .strength(5.0F, 6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.METAL));

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}