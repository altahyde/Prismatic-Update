package com.mateus.prismaticupdate;

import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.List;

public class ModArmorMaterials {

    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS =
            DeferredRegister.create(Registries.ARMOR_MATERIAL, "prismatic_update");

    public static final Holder<ArmorMaterial> PRISMATIC = ARMOR_MATERIALS.register("prismatic",
            () -> createMaterial("prismatic", 10));
    public static final Holder<ArmorMaterial> PRISMATIC_SOLAR_BASIC = ARMOR_MATERIALS.register(
            "prismatic_solar_basic", () -> createMaterial("solar_chestplate_basic", 10));
    public static final Holder<ArmorMaterial> PRISMATIC_SOLAR_ADVANCED = ARMOR_MATERIALS.register(
            "prismatic_solar_advanced", () -> createMaterial("solar_chestplate_advanced", 11));
    public static final Holder<ArmorMaterial> PRISMATIC_SOLAR_ULTIMATE = ARMOR_MATERIALS.register(
            "prismatic_solar_ultimate", () -> createMaterial("solar_chestplate_ultimate", 12));

    private static ArmorMaterial createMaterial(String textureName, int chestplateDefense) {
        return new ArmorMaterial(
                Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                    map.put(ArmorItem.Type.HELMET, 6);
                    map.put(ArmorItem.Type.CHESTPLATE, chestplateDefense);
                    map.put(ArmorItem.Type.LEGGINGS, 8);
                    map.put(ArmorItem.Type.BOOTS, 6);
                    map.put(ArmorItem.Type.BODY, 11);
                }),
                20,
                SoundEvents.ARMOR_EQUIP_NETHERITE,
                () -> Ingredient.of(ModItems.PRISMATIC_INGOT.get()),
                List.of(new ArmorMaterial.Layer(
                        ResourceLocation.fromNamespaceAndPath("prismatic_update", textureName))),
                4.0F,
                0.15F);
    }

    public static void register(IEventBus eventBus) {
        ARMOR_MATERIALS.register(eventBus);
    }
}