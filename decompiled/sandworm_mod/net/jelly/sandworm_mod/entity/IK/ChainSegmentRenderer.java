/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.entity.EntityRenderer
 *  net.minecraft.client.renderer.entity.EntityRendererProvider$Context
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.Vec3
 *  team.lodestar.lodestone.systems.rendering.VFXBuilders
 *  team.lodestar.lodestone.systems.rendering.VFXBuilders$WorldVFXBuilder
 */
package net.jelly.sandworm_mod.entity.IK;

import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import net.jelly.sandworm_mod.entity.IK.ChainSegment;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import team.lodestar.lodestone.systems.rendering.VFXBuilders;

public class ChainSegmentRenderer
extends EntityRenderer<ChainSegment> {
    protected static final ResourceLocation LIGHT_TRAIL = ResourceLocation.fromNamespaceAndPath((String)"sandworm_mod", (String)"textures/vfx/light_trail.png");

    public ChainSegmentRenderer(EntityRendererProvider.Context pContext) {
        super(pContext);
    }

    public ResourceLocation getTextureLocation(ChainSegment pEntity) {
        return null;
    }

    public void render(ChainSegment pEntity, float pEntityYaw, float pPartialTick, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render((Entity)pEntity, pEntityYaw, pPartialTick, pPoseStack, pBuffer, pPackedLight);
        VFXBuilders.WorldVFXBuilder builder = VFXBuilders.createWorld();
        builder.setColor(new Color(255, 0, 0));
        pPoseStack.pushPose();
        Vec3 position = pEntity.getPosition(pPartialTick);
        pPoseStack.translate(-position.x, -position.y, -position.z);
        Vec3 startPosition = position.add(pEntity.getDirectionVector().normalize().scale((double)(-pEntity.getLength())));
        pPoseStack.popPose();
    }
}

