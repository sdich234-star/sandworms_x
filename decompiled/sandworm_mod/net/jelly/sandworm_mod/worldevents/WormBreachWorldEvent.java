/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.Vec3
 *  team.lodestar.lodestone.systems.worldevent.WorldEventInstance
 *  team.lodestar.lodestone.systems.worldevent.WorldEventType
 */
package net.jelly.sandworm_mod.worldevents;

import net.jelly.sandworm_mod.registry.common.WorldEventRegistry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import team.lodestar.lodestone.systems.worldevent.WorldEventInstance;
import team.lodestar.lodestone.systems.worldevent.WorldEventType;

public class WormBreachWorldEvent
extends WorldEventInstance {
    public Vec3 position;
    public boolean spawnedParticles;
    public int lifetime = 0;

    public WormBreachWorldEvent() {
        super((WorldEventType)WorldEventRegistry.WORM_BREACH.get());
    }

    public WormBreachWorldEvent setPosition(Vec3 pos) {
        this.position = pos;
        return this;
    }

    public void tick(Level level) {
        if (this.level == null) {
            this.discarded = true;
            return;
        }
        ++this.lifetime;
        if (this.lifetime >= 480) {
            this.discarded = true;
            this.end(level);
        }
    }

    public void addAdditionalSaveData(CompoundTag pCompound) {
        if (this.position != null) {
            pCompound.putDouble("x", this.position.x);
            pCompound.putDouble("y", this.position.y);
            pCompound.putDouble("z", this.position.z);
        }
        pCompound.putBoolean("spawnedparticles", this.spawnedParticles);
        pCompound.putInt("age", this.lifetime);
    }

    public void readAdditionalSaveData(CompoundTag pCompound) {
        this.position = new Vec3(pCompound.getDouble("x"), pCompound.getDouble("y"), pCompound.getDouble("z"));
        this.spawnedParticles = pCompound.getBoolean("spawnedparticles");
        this.lifetime = pCompound.getInt("age");
    }
}

