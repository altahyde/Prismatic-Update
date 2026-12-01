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
            () -> new ArmorMaterial(
                    // Defesa de cada peça (total 30)
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.HELMET, 6);
                        map.put(ArmorItem.Type.CHESTPLATE, 10);
                        map.put(ArmorItem.Type.LEGGINGS, 8);
                        map.put(ArmorItem.Type.BOOTS, 6);
                        map.put(ArmorItem.Type.BODY, 11); // armadura de animais
                    }),
                    20,                                       // encantabilidade
                    SoundEvents.ARMOR_EQUIP_NETHERITE,        // som ao equipar
                    () -> Ingredient.of(ModItems.PRISMATIC_INGOT.get()), // material de reparo
                    // Nome base das texturas: prismatic_layer_1.png e prismatic_layer_2.png
                    List.of(new ArmorMaterial.Layer(
                            ResourceLocation.fromNamespaceAndPath("prismatic_update", "prismatic"))),
                    4.0F,    // toughness
                    0.15F)); // resistência a empurrão (por peça)

    public static void register(IEventBus eventBus) {
        ARMOR_MATERIALS.register(eventBus);
    }
}