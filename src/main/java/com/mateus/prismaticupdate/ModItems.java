package com.mateus.prismaticupdate;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;

public class ModItems {

        public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("prismatic_update");

        // Materiais
        public static final DeferredItem<Item> PRISMATIC_SHARD = ITEMS.registerSimpleItem("prismatic_shard");
        public static final DeferredItem<Item> RAW_PRISMATIC = ITEMS.registerSimpleItem("raw_prismatic");
        public static final DeferredItem<Item> PRISMATIC_INGOT = ITEMS.registerSimpleItem("prismatic_ingot");
        public static final DeferredItem<Item> PRISMATIC_CORE = ITEMS.registerSimpleItem("prismatic_core");
        public static final DeferredItem<Item> PRISMATIC_CATALYST = ITEMS.registerSimpleItem("prismatic_catalyst");

        // Chips solares
        public static final DeferredItem<Item> SOLAR_CHIP_BASIC = ITEMS.registerSimpleItem("solar_chip_basic");
        public static final DeferredItem<Item> SOLAR_CHIP_ADVANCED = ITEMS.registerSimpleItem("solar_chip_advanced");
        public static final DeferredItem<Item> SOLAR_CHIP_ULTIMATE = ITEMS.registerSimpleItem("solar_chip_ultimate");

        // Item do bloco do minério
        public static final DeferredItem<BlockItem> PRISMATIC_ORE_ITEM = ITEMS.registerSimpleBlockItem("prismatic_ore",
                        ModBlocks.PRISMATIC_ORE);

        public static final DeferredItem<BlockItem> PRISMATIC_REFRACTOR_ITEM = ITEMS
                        .registerSimpleBlockItem("prismatic_refractor", ModBlocks.PRISMATIC_REFRACTOR);

        public static final DeferredItem<DeferredSpawnEggItem> PRISMATIC_ELEMENTAL_SPAWN_EGG = ITEMS.register(
                        "prismatic_elemental_spawn_egg",
                        () -> new DeferredSpawnEggItem(ModEntities.PRISMATIC_ELEMENTAL,
                                        0x5A3FA0, 0xFF66CC, new Item.Properties()));

        // Ferramentas (resistentes a fogo, como a netherite)
        public static final DeferredItem<SwordItem> PRISMATIC_SWORD = ITEMS.register("prismatic_sword",
                        () -> new SwordItem(ModTiers.PRISMATIC, new Item.Properties().fireResistant()
                                        .attributes(SwordItem.createAttributes(ModTiers.PRISMATIC, 3, -2.4F))));

        public static final DeferredItem<PickaxeItem> PRISMATIC_PICKAXE = ITEMS.register("prismatic_pickaxe",
                        () -> new PickaxeItem(ModTiers.PRISMATIC, new Item.Properties().fireResistant()
                                        .attributes(PickaxeItem.createAttributes(ModTiers.PRISMATIC, 1.0F, -2.8F))));

        public static final DeferredItem<AxeItem> PRISMATIC_AXE = ITEMS.register("prismatic_axe",
                        () -> new AxeItem(ModTiers.PRISMATIC, new Item.Properties().fireResistant()
                                        .attributes(AxeItem.createAttributes(ModTiers.PRISMATIC, 5.0F, -3.0F))));

        public static final DeferredItem<ShovelItem> PRISMATIC_SHOVEL = ITEMS.register("prismatic_shovel",
                        () -> new ShovelItem(ModTiers.PRISMATIC, new Item.Properties().fireResistant()
                                        .attributes(ShovelItem.createAttributes(ModTiers.PRISMATIC, 1.5F, -3.0F))));

        public static final DeferredItem<HoeItem> PRISMATIC_HOE = ITEMS.register("prismatic_hoe",
                        () -> new HoeItem(ModTiers.PRISMATIC, new Item.Properties().fireResistant()
                                        .attributes(HoeItem.createAttributes(ModTiers.PRISMATIC, -4.0F, 0.0F))));

        // Armadura (durabilidade = fator 45 vezes o valor base de cada peça)
        public static final DeferredItem<ArmorItem> PRISMATIC_HELMET = ITEMS.register("prismatic_helmet",
                        () -> new ArmorItem(ModArmorMaterials.PRISMATIC, ArmorItem.Type.HELMET,
                                        new Item.Properties().fireResistant()
                                                        .durability(ArmorItem.Type.HELMET.getDurability(45))));

        public static final DeferredItem<ArmorItem> PRISMATIC_CHESTPLATE = ITEMS.register("prismatic_chestplate",
                        () -> new ArmorItem(ModArmorMaterials.PRISMATIC, ArmorItem.Type.CHESTPLATE,
                                        new Item.Properties().fireResistant()
                                                        .durability(ArmorItem.Type.CHESTPLATE.getDurability(45))));

        public static final DeferredItem<ArmorItem> PRISMATIC_LEGGINGS = ITEMS.register("prismatic_leggings",
                        () -> new ArmorItem(ModArmorMaterials.PRISMATIC, ArmorItem.Type.LEGGINGS,
                                        new Item.Properties().fireResistant()
                                                        .durability(ArmorItem.Type.LEGGINGS.getDurability(45))));

        public static final DeferredItem<ArmorItem> PRISMATIC_BOOTS = ITEMS.register("prismatic_boots",
                        () -> new ArmorItem(ModArmorMaterials.PRISMATIC, ArmorItem.Type.BOOTS,
                                        new Item.Properties().fireResistant()
                                                        .durability(ArmorItem.Type.BOOTS.getDurability(45))));

        // Peitorais solares (o último número é o nível: 1 básico, 2 avançado, 3
        // ultimate)
        public static final DeferredItem<SolarChestplateItem> SOLAR_CHESTPLATE_BASIC = ITEMS.register(
                        "solar_chestplate_basic",
                        () -> new SolarChestplateItem(ModArmorMaterials.PRISMATIC,
                                        new Item.Properties().fireResistant()
                                                        .durability(ArmorItem.Type.CHESTPLATE.getDurability(45)),
                                        1));

        public static final DeferredItem<SolarChestplateItem> SOLAR_CHESTPLATE_ADVANCED = ITEMS.register(
                        "solar_chestplate_advanced",
                        () -> new SolarChestplateItem(ModArmorMaterials.PRISMATIC,
                                        new Item.Properties().fireResistant()
                                                        .durability(ArmorItem.Type.CHESTPLATE.getDurability(45)),
                                        2));

        public static final DeferredItem<SolarChestplateItem> SOLAR_CHESTPLATE_ULTIMATE = ITEMS.register(
                        "solar_chestplate_ultimate",
                        () -> new SolarChestplateItem(ModArmorMaterials.PRISMATIC,
                                        new Item.Properties().fireResistant()
                                                        .durability(ArmorItem.Type.CHESTPLATE.getDurability(45)),
                                        3));

        public static void register(IEventBus eventBus) {
                ITEMS.register(eventBus);
                eventBus.addListener(ModItems::addToCreativeTabs);
        }

        private static void addToCreativeTabs(BuildCreativeModeTabContentsEvent event) {
                if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
                        event.accept(PRISMATIC_SHARD);
                        event.accept(RAW_PRISMATIC);
                        event.accept(PRISMATIC_INGOT);
                        event.accept(PRISMATIC_CORE);
                        event.accept(SOLAR_CHIP_BASIC);
                        event.accept(SOLAR_CHIP_ADVANCED);
                        event.accept(SOLAR_CHIP_ULTIMATE);
                        event.accept(PRISMATIC_CATALYST);
                }
                if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
                        event.accept(PRISMATIC_ORE_ITEM);
                }
                if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
                        event.accept(PRISMATIC_REFRACTOR_ITEM);
                }
                if (event.getTabKey() == CreativeModeTabs.COMBAT) {
                        event.accept(PRISMATIC_SWORD);
                        event.accept(PRISMATIC_AXE);
                        event.accept(PRISMATIC_HELMET);
                        event.accept(PRISMATIC_CHESTPLATE);
                        event.accept(PRISMATIC_LEGGINGS);
                        event.accept(PRISMATIC_BOOTS);
                        event.accept(SOLAR_CHESTPLATE_BASIC);
                        event.accept(SOLAR_CHESTPLATE_ADVANCED);
                        event.accept(SOLAR_CHESTPLATE_ULTIMATE);
                }
                if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
                        event.accept(PRISMATIC_PICKAXE);
                        event.accept(PRISMATIC_AXE);
                        event.accept(PRISMATIC_SHOVEL);
                        event.accept(PRISMATIC_HOE);
                }
                if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
                        event.accept(PRISMATIC_ELEMENTAL_SPAWN_EGG);
                }
        }
}
