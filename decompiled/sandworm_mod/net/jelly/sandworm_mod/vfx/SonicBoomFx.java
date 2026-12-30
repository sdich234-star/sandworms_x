/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  team.lodestar.lodestone.systems.postprocess.DynamicShaderFxInstance
 */
package net.jelly.sandworm_mod.vfx;

import java.util.function.BiConsumer;
import org.joml.Vector3f;
import team.lodestar.lodestone.systems.postprocess.DynamicShaderFxInstance;

public class SonicBoomFx
extends DynamicShaderFxInstance {
    public Vector3f center;
    public float radius;
    public float speed;
    public float magnitude;
    public float frequency;

    public SonicBoomFx(Vector3f center, float radius, float speed, float magnitude, float frequency) {
        this.center = center;
        this.radius = radius;
        this.speed = speed;
        this.magnitude = magnitude;
        this.frequency = frequency;
    }

    public void writeDataToBuffer(BiConsumer<Integer, Float> writer) {
        writer.accept(0, Float.valueOf(this.center.x()));
        writer.accept(1, Float.valueOf(this.center.y()));
        writer.accept(2, Float.valueOf(this.center.z()));
        writer.accept(3, Float.valueOf(this.radius));
        writer.accept(4, Float.valueOf(this.speed));
        writer.accept(5, Float.valueOf(this.magnitude));
        writer.accept(6, Float.valueOf(this.frequency));
    }
}

