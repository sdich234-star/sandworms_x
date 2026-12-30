/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.ParticleRenderType
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.level.Level
 *  team.lodestar.lodestone.systems.easing.Easing
 *  team.lodestar.lodestone.systems.particle.SimpleParticleOptions$ParticleSpritePicker
 *  team.lodestar.lodestone.systems.particle.builder.WorldParticleBuilder
 *  team.lodestar.lodestone.systems.particle.data.GenericParticleData
 *  team.lodestar.lodestone.systems.particle.data.GenericParticleDataWrapper
 *  team.lodestar.lodestone.systems.particle.data.color.ColorParticleData
 *  team.lodestar.lodestone.systems.particle.data.color.ColorParticleDataWrapper
 *  team.lodestar.lodestone.systems.particle.data.spin.SpinParticleData
 *  team.lodestar.lodestone.systems.particle.data.spin.SpinParticleDataWrapper
 *  team.lodestar.lodestone.systems.particle.render_types.LodestoneWorldParticleRenderType
 *  team.lodestar.lodestone.systems.particle.world.LodestoneWorldParticle
 *  team.lodestar.lodestone.systems.worldevent.WorldEventRenderer
 */
package net.jelly.sandworm_mod.worldevents;

import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.function.Consumer;
import net.jelly.sandworm_mod.registry.client.ParticleRegistry;
import net.jelly.sandworm_mod.worldevents.WormBreachWorldEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import team.lodestar.lodestone.systems.easing.Easing;
import team.lodestar.lodestone.systems.particle.SimpleParticleOptions;
import team.lodestar.lodestone.systems.particle.builder.WorldParticleBuilder;
import team.lodestar.lodestone.systems.particle.data.GenericParticleData;
import team.lodestar.lodestone.systems.particle.data.GenericParticleDataWrapper;
import team.lodestar.lodestone.systems.particle.data.color.ColorParticleData;
import team.lodestar.lodestone.systems.particle.data.color.ColorParticleDataWrapper;
import team.lodestar.lodestone.systems.particle.data.spin.SpinParticleData;
import team.lodestar.lodestone.systems.particle.data.spin.SpinParticleDataWrapper;
import team.lodestar.lodestone.systems.particle.render_types.LodestoneWorldParticleRenderType;
import team.lodestar.lodestone.systems.particle.world.LodestoneWorldParticle;
import team.lodestar.lodestone.systems.worldevent.WorldEventRenderer;

public class WormBreachRenderer
extends WorldEventRenderer<WormBreachWorldEvent> {
    public void render(WormBreachWorldEvent instance, PoseStack poseStack, MultiBufferSource bufferSource, float partialTicks) {
        if (!instance.spawnedParticles) {
            int i;
            Consumer<LodestoneWorldParticle> rise = p -> p.setParticleSpeed(p.getParticleSpeed().x, Math.pow(20.0, (instance.lifetime + 2) / -15), p.getParticleSpeed().z);
            for (i = 0; i < 36; ++i) {
                WorldParticleBuilder.create(ParticleRegistry.CRINGE_PARTICLE).enableNoClip().addRenderActor(rise).enableForcedSpawn().setRenderType((ParticleRenderType)LodestoneWorldParticleRenderType.TRANSPARENT.withDepthFade()).setSpritePicker(SimpleParticleOptions.ParticleSpritePicker.RANDOM_SPRITE).setColorData((ColorParticleDataWrapper)ColorParticleData.create((Color)new Color(171, 128, 97), (Color)new Color(171, 128, 97)).build()).setTransparencyData((GenericParticleDataWrapper)GenericParticleData.create((float)0.15f, (float)0.15f, (float)0.0f).setEasing(Easing.EXPO_IN_OUT).build()).setLifetime(480).setSpinData((SpinParticleDataWrapper)SpinParticleData.createRandomDirection((RandomSource)RandomSource.create(), (float)0.005f).build()).setRandomMotion((double)0.075f, (double)0.03f, (double)0.075f).setRandomOffset(12.0, 2.0, 12.0).setScaleData((GenericParticleDataWrapper)GenericParticleData.create((float)10.0f, (float)10.0f).build()).spawn((Level)Minecraft.getInstance().level, instance.position.x, instance.position.y, instance.position.z);
            }
            for (i = 0; i < 27; ++i) {
                WorldParticleBuilder.create(ParticleRegistry.CRINGE_PARTICLE).enableNoClip().addRenderActor(rise).enableForcedSpawn().setRenderType((ParticleRenderType)LodestoneWorldParticleRenderType.TRANSPARENT.withDepthFade()).setSpritePicker(SimpleParticleOptions.ParticleSpritePicker.RANDOM_SPRITE).setColorData((ColorParticleDataWrapper)ColorParticleData.create((Color)new Color(157, 136, 108), (Color)new Color(157, 136, 108)).build()).setTransparencyData((GenericParticleDataWrapper)GenericParticleData.create((float)0.15f, (float)0.15f, (float)0.0f).setEasing(Easing.EXPO_IN_OUT).build()).setLifetime(450).setSpinData((SpinParticleDataWrapper)SpinParticleData.createRandomDirection((RandomSource)RandomSource.create(), (float)0.005f).build()).setRandomMotion((double)0.085f, (double)0.03f, (double)0.085f).setRandomOffset(20.0, 2.0, 20.0).setScaleData((GenericParticleDataWrapper)GenericParticleData.create((float)8.0f, (float)8.0f).build()).spawn((Level)Minecraft.getInstance().level, instance.position.x, instance.position.y, instance.position.z);
            }
            for (i = 0; i < 36; ++i) {
                WorldParticleBuilder.create(ParticleRegistry.CRINGE_PARTICLE).enableNoClip().addRenderActor(rise).enableForcedSpawn().setRenderType((ParticleRenderType)LodestoneWorldParticleRenderType.TRANSPARENT.withDepthFade()).setSpritePicker(SimpleParticleOptions.ParticleSpritePicker.RANDOM_SPRITE).setColorData((ColorParticleDataWrapper)ColorParticleData.create((Color)new Color(215, 194, 173), (Color)new Color(188, 155, 130)).build()).setTransparencyData((GenericParticleDataWrapper)GenericParticleData.create((float)0.04f, (float)0.15f, (float)0.0f).setEasing(Easing.EXPO_IN_OUT).build()).setLifetime(450).setSpinData((SpinParticleDataWrapper)SpinParticleData.createRandomDirection((RandomSource)RandomSource.create(), (float)0.005f).build()).setRandomMotion((double)0.085f, (double)0.04f, (double)0.085f).setRandomOffset(12.0, 2.0, 12.0).setScaleData((GenericParticleDataWrapper)GenericParticleData.create((float)3.0f, (float)10.0f).build()).spawn((Level)Minecraft.getInstance().level, instance.position.x, instance.position.y, instance.position.z);
            }
            instance.spawnedParticles = true;
        }
    }

    public boolean canRender(WormBreachWorldEvent instance) {
        return true;
    }
}

