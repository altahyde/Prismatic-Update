package com.mateus.prismaticupdate;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;

public class PrismaticElementalRenderer
        extends HumanoidMobRenderer<PrismaticElemental, HumanoidModel<PrismaticElemental>> {

    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
            "prismatic_update", "textures/entity/prismatic_elemental.png");

    public PrismaticElementalRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.ZOMBIE)), 0.6F);
    }

    @Override
    public ResourceLocation getTextureLocation(PrismaticElemental entity) {
        return TEXTURE;
    }

    // Deixa o mob 30% maior
    @Override
    protected void scale(PrismaticElemental entity, PoseStack poseStack, float partialTickTime) {
        poseStack.scale(1.3F, 1.3F, 1.3F);
    }
}