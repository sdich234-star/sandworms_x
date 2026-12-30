/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.particles.BlockParticleOption
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.Vec3
 *  team.lodestar.lodestone.systems.worldevent.WorldEventInstance
 *  team.lodestar.lodestone.systems.worldevent.WorldEventType
 */
package net.jelly.sandworm_mod.worldevents;

import net.jelly.sandworm_mod.registry.common.WorldEventRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import team.lodestar.lodestone.systems.worldevent.WorldEventInstance;
import team.lodestar.lodestone.systems.worldevent.WorldEventType;

public class WormRippleWorldEvent
extends WorldEventInstance {
    public Vec3 position;
    public int lifetime = 30;
    public int scale = 2;
    public int in = 100;
    public int out = 30;

    public WormRippleWorldEvent() {
        super((WorldEventType)WorldEventRegistry.WORM_RIPPLE.get());
    }

    public WormRippleWorldEvent spawnRipple(Vec3 pos) {
        this.position = pos;
        return this;
    }

    public void tick(Level level) {
        if (this.level == null) {
            return;
        }
        if (this.lifetime <= 0) {
            this.end(level);
        }
        if (!this.level.isClientSide && this.lifetime > 0) {
            this.spawnSpiralParticles(this.position, this.lifetime);
        }
        --this.lifetime;
    }

    private void spawnSpiralParticles(Vec3 pos, int lifetime) {
        for (int t = 0; t < 360; ++t) {
            if (t % 10 != 0) continue;
            int theta = t - 12 * lifetime;
            this.spawnParticle(new Vec3(pos.x + (double)this.scale * ((double)lifetime / 30.0) * (double)t / 20.0 * Math.cos(Math.toRadians(theta)), pos.y, pos.z + (double)this.scale * ((double)lifetime / 30.0) * (double)t / 20.0 * Math.sin(Math.toRadians(theta))));
        }
    }

    private void spawnParticle(Vec3 pos) {
        int heightDecrement = 0;
        BlockPos blockPos = BlockPos.containing((double)pos.x, (double)(pos.y - 1.0), (double)pos.z);
        BlockState blockState = this.level.getBlockState(blockPos);
        while (blockState.isAir()) {
            blockPos = BlockPos.containing((double)pos.x, (double)(pos.y - 1.0 - (double)heightDecrement), (double)pos.z);
            blockState = this.level.getBlockState(blockPos);
            if (++heightDecrement < 20) continue;
        }
        BlockParticleOption blockParticle = new BlockParticleOption(ParticleTypes.BLOCK, blockState);
        ((ServerLevel)this.level).sendParticles((ParticleOptions)blockParticle, pos.x, (double)(blockPos.getY() + 1), pos.z, 1, 0.2, 0.0, 0.2, 0.0);
    }

    public void addAdditionalSaveData(CompoundTag pCompound) {
        if (this.position != null) {
            pCompound.putDouble("x", this.position.x);
            pCompound.putDouble("y", this.position.y);
            pCompound.putDouble("z", this.position.z);
        }
        pCompound.putInt("lifetime", this.lifetime);
    }

    public void readAdditionalSaveData(CompoundTag pCompound) {
        this.position = new Vec3(pCompound.getDouble("x"), pCompound.getDouble("y"), pCompound.getDouble("z"));
        this.lifetime = pCompound.getInt("lifetime");
    }

    float lerp(float a, float b, float f) {
        return (float)((double)a * (1.0 - (double)f)) + b * f;
    }
}

