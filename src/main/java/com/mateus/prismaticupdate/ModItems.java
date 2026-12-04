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
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Rarity;

public class ModItems {

        public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("prismatic_update");

        // Materiais
        public static final DeferredItem<Item> PRISMATIC_SHARD = ITEMS.registerSimpleItem("prismatic_shard");
        public static final DeferredItem<Item> PRISMATIC_STICK = ITEMS.registerSimpleItem("prismatic_stick");
        public static final DeferredItem<Item> RAW_PRISMATIC = ITEMS.registerSimpleItem("raw_prismatic");
        public static final DeferredItem<Item> PRISMATIC_INGOT = ITEMS.registerSimpleItem("prismatic_ingot");
        public static final DeferredItem<Item> PRISMATIC_CORE = ITEMS.registerSimpleItem("prismatic_core");
        public static final DeferredItem<Item> PRISMATIC_CATALYST = ITEMS.registerSimpleItem("prismatic_catalyst");
        public static final DeferredItem<Item> COMPRESSED_GLASS = ITEMS.registerSimpleItem("compressed_glass");
        public static final DeferredItem<Item> DIAMOND_PRISM_HALF = ITEMS.registerSimpleItem("diamond_prism_half");
        public static final DeferredItem<Item> DIAMOND_PRISM = ITEMS.registerSimpleItem("diamond_prism");
        public static final DeferredItem<Item> RAW_ESTOPORANIO = ITEMS.registerSimpleItem("raw_estoporanio");
        public static final DeferredItem<Item> ESTOPORANIO_INGOT = ITEMS.registerSimpleItem("estoporanio_ingot");
        public static final DeferredItem<Item> ESTOPORANIO_NUGGET = ITEMS.registerSimpleItem("estoporanio_nugget");
        public static final DeferredItem<PrismaticShurikenItem> PRISMATIC_SHURIKEN = ITEMS.register(
                        "prismatic_shuriken",
                        () -> new PrismaticShurikenItem(new Item.Properties().stacksTo(16)));
        public static final DeferredItem<PrismaticGuideBookItem> PRISMATIC_GUIDE_BOOK = ITEMS.register(
                        "prismatic_guide_book",
                        () -> new PrismaticGuideBookItem(new Item.Properties()
                                        .stacksTo(1)
                                        .component(DataComponents.WRITTEN_BOOK_CONTENT,
                                                        PrismaticGuideBook.createContent())));
        public static final DeferredItem<PrismaticFlashbangItem> PRISMATIC_FLASHBANG = ITEMS.register(
                        "prismatic_flashbang",
                        () -> new PrismaticFlashbangItem(new Item.Properties().stacksTo(16)));

        // Chips solares
        public static final DeferredItem<Item> SOLAR_CHIP_BASIC = ITEMS.registerSimpleItem("solar_chip_basic");
        public static final DeferredItem<Item> SOLAR_CHIP_ADVANCED = ITEMS.registerSimpleItem("solar_chip_advanced");
        public static final DeferredItem<Item> SOLAR_CHIP_ULTIMATE = ITEMS.registerSimpleItem("solar_chip_ultimate");

        // Item do bloco do minério
        public static final DeferredItem<BlockItem> PRISMATIC_ORE_ITEM = ITEMS.registerSimpleBlockItem("prismatic_ore",
                        ModBlocks.PRISMATIC_ORE);

        public static final DeferredItem<BlockItem> ESTOPORANIO_ORE_ITEM = ITEMS
                        .registerSimpleBlockItem("estoporanio_ore", ModBlocks.ESTOPORANIO_ORE);

        public static final DeferredItem<BlockItem> DEEPSLATE_ESTOPORANIO_ORE_ITEM = ITEMS
                        .registerSimpleBlockItem("deepslate_estoporanio_ore", ModBlocks.DEEPSLATE_ESTOPORANIO_ORE);

        public static final DeferredItem<BlockItem> PRISMATIC_REFRACTOR_ITEM = ITEMS
                        .registerSimpleBlockItem("prismatic_refractor", ModBlocks.PRISMATIC_REFRACTOR);

            public static final DeferredItem<BlockItem> PRISMATIC_BLOCK_ITEM =
            ITEMS.registerSimpleBlockItem("prismatic_block", ModBlocks.PRISMATIC_BLOCK);

    public static final DeferredItem<BlockItem> ESTOPORANIO_BLOCK_ITEM =
            ITEMS.registerSimpleBlockItem("estoporanio_block", ModBlocks.ESTOPORANIO_BLOCK);

    // Maçã Prismática: brilha como encantada e dá vários efeitos positivos
    public static final DeferredItem<Item> PRISMATIC_APPLE = ITEMS.register("prismatic_apple",
            () -> new Item(new Item.Properties()
                    .rarity(Rarity.EPIC)
                    .component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)
                    .food(new FoodProperties.Builder()
                            .nutrition(4)
                            .saturationModifier(1.2F)
                            .alwaysEdible()
                            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 400, 2), 1.0F)
                            .effect(() -> new MobEffectInstance(MobEffects.ABSORPTION, 3600, 4), 1.0F)
                            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1200, 1), 1.0F)
                            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 6000, 0), 1.0F)
                            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 2400, 1), 1.0F)
                            .build())));

        public static final DeferredItem<DeferredSpawnEggItem> PRISMATIC_ELEMENTAL_SPAWN_EGG = ITEMS.register(
                        "prismatic_elemental_spawn_egg",
                        () -> new DeferredSpawnEggItem(ModEntities.PRISMATIC_ELEMENTAL,
                                        0x5A3FA0, 0xFF66CC, new Item.Properties()));

        // Ferramentas (resistentes a fogo, como a netherite)
        public static final DeferredItem<SwordItem> PRISMATIC_SWORD = ITEMS.register("prismatic_sword",
                        () -> new SwordItem(ModTiers.PRISMATIC, new Item.Properties().fireResistant()
                                        .attributes(SwordItem.createAttributes(ModTiers.PRISMATIC, 6.0F, -2.4F))));

        public static final DeferredItem<PickaxeItem> PRISMATIC_PICKAXE = ITEMS.register("prismatic_pickaxe",
                        () -> new PickaxeItem(ModTiers.PRISMATIC, new Item.Properties().fireResistant()
                                        .attributes(PickaxeItem.createAttributes(ModTiers.PRISMATIC, 4.0F, -2.8F))));

        public static final DeferredItem<AxeItem> PRISMATIC_AXE = ITEMS.register("prismatic_axe",
                        () -> new AxeItem(ModTiers.PRISMATIC, new Item.Properties().fireResistant()
                                        .attributes(AxeItem.createAttributes(ModTiers.PRISMATIC, 7.5F, -3.0F))));

        public static final DeferredItem<ShovelItem> PRISMATIC_SHOVEL = ITEMS.register("prismatic_shovel",
                        () -> new ShovelItem(ModTiers.PRISMATIC, new Item.Properties().fireResistant()
                                        .attributes(ShovelItem.createAttributes(ModTiers.PRISMATIC, 3.0F, -3.0F))));

        public static final DeferredItem<HoeItem> PRISMATIC_HOE = ITEMS.register("prismatic_hoe",
                        () -> new HoeItem(ModTiers.PRISMATIC, new Item.Properties().fireResistant()
                                        .attributes(HoeItem.createAttributes(ModTiers.PRISMATIC, 2.0F, 0.0F))));

        public static final DeferredItem<PrismaticPaxelItem> PRISMATIC_PAXEL = ITEMS.register("prismatic_paxel",
                        () -> new PrismaticPaxelItem(ModTiers.PRISMATIC, new Item.Properties()));

        // Armadura (durabilidade = fator 45 vezes o valor base de cada peça)
        public static final DeferredItem<ArmorItem> PRISMATIC_HELMET = ITEMS.register("prismatic_helmet",
                        () -> new PrismaticArmorItem(ModArmorMaterials.PRISMATIC, ArmorItem.Type.HELMET,
                                        new Item.Properties().fireResistant()
                                                        .durability(ArmorItem.Type.HELMET.getDurability(45))));

        public static final DeferredItem<ArmorItem> PRISMATIC_CHESTPLATE = ITEMS.register("prismatic_chestplate",
                        () -> new PrismaticArmorItem(ModArmorMaterials.PRISMATIC, ArmorItem.Type.CHESTPLATE,
                                        new Item.Properties().fireResistant()
                                                        .durability(ArmorItem.Type.CHESTPLATE.getDurability(45))));

        public static final DeferredItem<ArmorItem> PRISMATIC_LEGGINGS = ITEMS.register("prismatic_leggings",
                        () -> new PrismaticArmorItem(ModArmorMaterials.PRISMATIC, ArmorItem.Type.LEGGINGS,
                                        new Item.Properties().fireResistant()
                                                        .durability(ArmorItem.Type.LEGGINGS.getDurability(45))));

        public static final DeferredItem<ArmorItem> PRISMATIC_BOOTS = ITEMS.register("prismatic_boots",
                        () -> new PrismaticArmorItem(ModArmorMaterials.PRISMATIC, ArmorItem.Type.BOOTS,
                                        new Item.Properties().fireResistant()
                                                        .durability(ArmorItem.Type.BOOTS.getDurability(45))));

        // Peitorais solares (o último número é o nível: 1 básico, 2 avançado, 3
        // ultimate)
        public static final DeferredItem<SolarChestplateItem> SOLAR_CHESTPLATE_BASIC = ITEMS.register(
                        "solar_chestplate_basic",
                        () -> new SolarChestplateItem(ModArmorMaterials.PRISMATIC_SOLAR_BASIC,
                                        new Item.Properties().fireResistant()
                                                        .durability(ArmorItem.Type.CHESTPLATE.getDurability(45)),
                                        1));

        public static final DeferredItem<SolarChestplateItem> SOLAR_CHESTPLATE_ADVANCED = ITEMS.register(
                        "solar_chestplate_advanced",
                        () -> new SolarChestplateItem(ModArmorMaterials.PRISMATIC_SOLAR_ADVANCED,
                                        new Item.Properties().fireResistant()
                                                        .durability(ArmorItem.Type.CHESTPLATE.getDurability(45)),
                                        2));

        public static final DeferredItem<SolarChestplateItem> SOLAR_CHESTPLATE_ULTIMATE = ITEMS.register(
                        "solar_chestplate_ultimate",
                        () -> new SolarChestplateItem(ModArmorMaterials.PRISMATIC_SOLAR_ULTIMATE,
                                        new Item.Properties().fireResistant()
                                                        .durability(ArmorItem.Type.CHESTPLATE.getDurability(45)),
                                        3));

        // Novos materiais
public static final DeferredItem<Item> DIAMOND_PRISM = ITEMS.registerSimpleItem("diamond_prism");
public static final DeferredItem<Item> DIAMOND_PRISM_HALF = ITEMS.registerSimpleItem("diamond_prism_half");
public static final DeferredItem<Item> COMPRESSED_GLASS = ITEMS.registerSimpleItem("compressed_glass");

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
            event.accept(PRISMATIC_CATALYST);
            event.accept(COMPRESSED_GLASS);
            event.accept(DIAMOND_PRISM_HALF);
            event.accept(DIAMOND_PRISM);
            event.accept(RAW_ESTOPORANIO);
            event.accept(ESTOPORANIO_INGOT);
            event.accept(ESTOPORANIO_NUGGET);
            event.accept(SOLAR_CHIP_BASIC);
            event.accept(SOLAR_CHIP_ADVANCED);
            event.accept(SOLAR_CHIP_ULTIMATE);
            event.accept(DIAMOND_PRISM);
            event.accept(DIAMOND_PRISM_HALF);
            event.accept(COMPRESSED_GLASS);
            

        }
        if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            event.accept(PRISMATIC_ORE_ITEM);
            event.accept(ESTOPORANIO_ORE_ITEM);
            event.accept(DEEPSLATE_ESTOPORANIO_ORE_ITEM);
        }
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(PRISMATIC_BLOCK_ITEM);
            event.accept(ESTOPORANIO_BLOCK_ITEM);
        }
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.accept(PRISMATIC_REFRACTOR_ITEM);
        }
        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(PRISMATIC_APPLE);
        }
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(PRISMATIC_SWORD);
            event.accept(PRISMATIC_AXE);
            event.accept(PRISMATIC_HELMET);
            event.accept(PRISMATIC_CHESTPLATE);
            event.accept(PRISMATIC_LEGGINGS);
            event.accept(PRISMATIC_BOOTS);
            event.accept(PRISMATIC_SHURIKEN);
            event.accept(PRISMATIC_FLASHBANG);
            event.accept(SOLAR_CHESTPLATE_BASIC);
            event.accept(SOLAR_CHESTPLATE_ADVANCED);
            event.accept(SOLAR_CHESTPLATE_ULTIMATE);
        }
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(PRISMATIC_GUIDE_BOOK);
            event.accept(PRISMATIC_PICKAXE);
            event.accept(PRISMATIC_AXE);
            event.accept(PRISMATIC_SHOVEL);
            event.accept(PRISMATIC_HOE);
            event.accept(PRISMATIC_PAXEL);
        }
        if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            event.accept(PRISMATIC_ELEMENTAL_SPAWN_EGG);
        }
        }
}

