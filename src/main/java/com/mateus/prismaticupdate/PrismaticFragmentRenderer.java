package com.mateus.prismaticupdate;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;

public class PrismaticFragmentRenderer
        extends HumanoidMobRenderer<PrismaticFragment, HumanoidModel<PrismaticFragment>> {

    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
            "prismatic_update", "textures/entity/prismatic_elemental.png");

    public PrismaticFragmentRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.ZOMBIE)), 0.2F);
    }

    @Override
    public ResourceLocation getTextureLocation(PrismaticFragment entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(PrismaticFragment entity, PoseStack poseStack, float partialTickTime) {
        poseStack.scale(0.35F, 0.35F, 0.35F);
    }
}
