package com.mateus.prismaticupdate;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber(modid = "prismatic_update")
public class ModEntities {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, "prismatic_update");

    public static final DeferredHolder<EntityType<?>, EntityType<PrismaticElemental>> PRISMATIC_ELEMENTAL =
            ENTITY_TYPES.register("prismatic_elemental", () -> EntityType.Builder
                    .of(PrismaticElemental::new, MobCategory.MONSTER)
                    .sized(0.8F, 2.5F)       // largura e altura (uns 30% maior que um jogador)
                    .fireImmune()
                    .clientTrackingRange(8)
                    .build("prismatic_elemental"));

    public static final DeferredHolder<EntityType<?>, EntityType<PrismaticShurikenEntity>> PRISMATIC_SHURIKEN =
            ENTITY_TYPES.register("prismatic_shuriken", () -> EntityType.Builder
                    .<PrismaticShurikenEntity>of(PrismaticShurikenEntity::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build("prismatic_shuriken"));

    public static final DeferredHolder<EntityType<?>, EntityType<PrismaticFragment>> PRISMATIC_FRAGMENT =
            ENTITY_TYPES.register("prismatic_fragment", () -> EntityType.Builder
                    .<PrismaticFragment>of(PrismaticFragment::new, MobCategory.MONSTER)
                    .sized(0.35F, 0.55F)
                    .fireImmune()
                    .clientTrackingRange(8)
                    .build("prismatic_fragment"));

    public static final DeferredHolder<EntityType<?>, EntityType<PrismaticFlashbangEntity>> PRISMATIC_FLASHBANG =
            ENTITY_TYPES.register("prismatic_flashbang", () -> EntityType.Builder
                    .<PrismaticFlashbangEntity>of(PrismaticFlashbangEntity::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build("prismatic_flashbang"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }

    // Dá ao mob os atributos (vida, dano...)
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(PRISMATIC_ELEMENTAL.get(), PrismaticElemental.createAttributes().build());
        event.put(PRISMATIC_FRAGMENT.get(), PrismaticFragment.createAttributes().build());
    }

    // Liga a regra de nascimento natural
    @SubscribeEvent
    public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        event.register(PRISMATIC_ELEMENTAL.get(),
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                PrismaticElemental::checkSpawnRules,
                RegisterSpawnPlacementsEvent.Operation.OR);
    }
}