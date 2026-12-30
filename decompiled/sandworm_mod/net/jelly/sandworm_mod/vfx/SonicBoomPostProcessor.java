/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.EffectInstance
 *  net.minecraft.resources.ResourceLocation
 *  org.joml.Matrix4f
 *  team.lodestar.lodestone.systems.postprocess.MultiInstancePostProcessor
 */
package net.jelly.sandworm_mod.vfx;

import net.jelly.sandworm_mod.vfx.SonicBoomFx;
import net.minecraft.client.renderer.EffectInstance;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix4f;
import team.lodestar.lodestone.systems.postprocess.MultiInstancePostProcessor;

public class SonicBoomPostProcessor
extends MultiInstancePostProcessor<SonicBoomFx> {
    public static final SonicBoomPostProcessor INSTANCE = new SonicBoomPostProcessor();
    private EffectInstance effectGlow;

    public ResourceLocation getPostChainLocation() {
        return ResourceLocation.fromNamespaceAndPath((String)"sandworm_mod", (String)"sonic_boom_post");
    }

    protected int getMaxInstances() {
        return 16;
    }

    protected int getDataSizePerInstance() {
        return 7;
    }

    public void init() {
        super.init();
        if (this.postChain != null) {
            this.effectGlow = this.effects[0];
        }
    }

    public void beforeProcess(Matrix4f viewModelMatrix) {
        super.beforeProcess(viewModelMatrix);
        this.setDataBufferUniform(this.effectGlow, "DataBuffer", "InstanceCount");
    }

    public void afterProcess() {
    }
}

