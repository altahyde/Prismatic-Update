package com.mateus.prismaticupdate;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;

@EventBusSubscriber(modid = "prismatic_update", value = Dist.CLIENT)
public class ElementalClientEvents {

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.PRISMATIC_ELEMENTAL.get(), PrismaticElementalRenderer::new);
        event.registerEntityRenderer(ModEntities.PRISMATIC_FRAGMENT.get(), PrismaticFragmentRenderer::new);
        event.registerEntityRenderer(ModEntities.PRISMATIC_SHURIKEN.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ModEntities.PRISMATIC_FLASHBANG.get(), ThrownItemRenderer::new);
    }
}