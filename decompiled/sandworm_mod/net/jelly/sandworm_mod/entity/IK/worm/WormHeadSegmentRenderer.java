/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.culling.Frustum
 *  net.minecraft.client.renderer.entity.EntityRendererProvider$Context
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.Vec3
 *  org.joml.Matrix4f
 *  org.joml.Vector3fc
 *  software.bernie.geckolib.model.GeoModel
 *  software.bernie.geckolib.renderer.GeoEntityRenderer
 */
package net.jelly.sandworm_mod.entity.IK.worm;

import com.mojang.blaze3d.vertex.PoseStack;
import net.jelly.sandworm_mod.entity.IK.worm.WormHeadSegment;
import net.jelly.sandworm_mod.entity.IK.worm.WormHeadSegmentModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3fc;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class WormHeadSegmentRenderer
extends GeoEntityRenderer<WormHeadSegment> {
    public WormHeadSegmentRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, (GeoModel)new WormHeadSegmentModel());
    }

    public boolean shouldRender(WormHeadSegment pLivingEntity, Frustum pCamera, double pCamX, double pCamY, double pCamZ) {
        return true;
    }

    public void render(WormHeadSegment entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        poseStack.pushPose();
        Vec3 dirVec = entity.getDirectionVector();
        Vec3 upVec = entity.getUpVector();
        Matrix4f matrix = new Matrix4f();
        matrix.rotateTowards((Vector3fc)dirVec.toVector3f(), (Vector3fc)upVec.toVector3f());
        Vec3 scaleVec = entity.getVisualScale();
        poseStack.translate(0.0, scaleVec.y / 2.0, 0.0);
        poseStack.mulPose(matrix);
        poseStack.scale((float)scaleVec.x, (float)scaleVec.y, (float)scaleVec.z);
        super.render((Entity)entity, entityYaw, partialTick, poseStack, bufferSource, 0xF00000);
        poseStack.popPose();
    }
}

