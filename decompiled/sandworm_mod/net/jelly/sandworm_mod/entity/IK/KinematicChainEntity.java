/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.syncher.SynchedEntityData$Builder
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package net.jelly.sandworm_mod.entity.IK;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.jelly.sandworm_mod.entity.IK.ChainSegment;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class KinematicChainEntity
extends Entity {
    public float tolerance = 0.01f;
    public Vec3 target = new Vec3(0.0, 0.0, 0.0);
    protected Vec3 targetV = new Vec3(0.0, 0.0, 0.0);
    public Vec3 goal = null;
    public int segmentCount = 0;
    public List<ChainSegment> segments = new ArrayList<ChainSegment>();
    public List<UUID> segmentsUUIDs = new ArrayList<UUID>();
    public int stage = 0;

    public KinematicChainEntity(EntityType<?> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    public void tick() {
        super.tick();
        if (!this.level().isClientSide()) {
            int i;
            if (this.segmentCount != 0 && this.segments.isEmpty()) {
                List<ChainSegment> nearbyChainSegs = this.level().getEntitiesOfClass(ChainSegment.class, new AABB(this.position().add(100.0, 100.0, 100.0), this.position().add(-100.0, -100.0, -100.0)));
                for (i = 0; i < this.segmentCount; ++i) {
                    UUID thisUUID = this.segmentsUUIDs.get(i);
                    this.segments.add(nearbyChainSegs.stream().filter(obj -> obj.getStringUUID().equals(thisUUID.toString())).findFirst().orElse(null));
                }
            }
            if (!this.segments.isEmpty()) {
                this.setPos(this.segments.get(0).position());
                Vec3 rootToEnd = this.segments.get(this.segmentCount - 1).position().subtract(this.segments.get(0).position()).cross(new Vec3(0.0, 0.0, 1.0));
                for (i = 0; i < this.segmentCount; ++i) {
                    if (this.segments.get(i) == null) continue;
                    this.segments.get(i).setUpVector(rootToEnd);
                }
            }
            if (this.segmentCount == 0) {
                for (int i2 = 0; i2 < 100; ++i2) {
                    this.addSegment(1.75f, new Vec3(0.0, 1.0, 0.0));
                }
            }
        }
    }

    public void fabrik() {
        int i;
        float totalLength = 0.0f;
        float distToTarget = (float)this.target.subtract(this.position()).length();
        for (i = 0; i < this.segmentCount; ++i) {
            totalLength += this.segments.get(i).getLength();
        }
        if (distToTarget > totalLength) {
            Vec3 rootToTarget = this.target.subtract(this.position()).normalize();
            for (int i2 = 0; i2 < this.segmentCount; ++i2) {
                ChainSegment currentSegment = this.segments.get(i2);
                Vec3 root = this.position();
                float length = currentSegment.getLength();
                Vec3 lastPosition = i2 == 0 ? root : this.segments.get(i2 - 1).position();
                currentSegment.setPos(lastPosition.add(rootToTarget.scale((double)length)));
                currentSegment.setDirectionVector(rootToTarget);
            }
            return;
        }
        for (i = 0; Math.abs(this.target.subtract(this.segments.get(this.segmentCount - 1).position()).length()) > (double)this.tolerance && i <= 10; ++i) {
            this.fabrikForward();
        }
    }

    public void fabrikForward() {
        for (int i = this.segmentCount - 1; i >= 0; --i) {
            Vec3 lastPosition;
            ChainSegment currentSegment = this.segments.get(i);
            Vec3 root = this.position();
            if (i == 0) {
                lastPosition = root;
            } else {
                ChainSegment lastSegment = this.segments.get(i - 1);
                lastPosition = lastSegment.position();
            }
            if (i == this.segmentCount - 1) {
                currentSegment.setPos(this.target);
            } else {
                ChainSegment nextSegment = this.segments.get(i + 1);
                Vec3 nextTail = nextSegment.position().subtract(nextSegment.getDirectionVector().scale((double)nextSegment.getLength()));
                currentSegment.setPos(nextTail);
            }
            currentSegment.setDirectionVector(currentSegment.position().subtract(lastPosition));
        }
    }

    public void fabrikBackward() {
        for (int i = 0; i < this.segmentCount; ++i) {
            Vec3 lastPosition;
            ChainSegment currentSegment = this.segments.get(i);
            Vec3 root = this.position();
            if (i == 0) {
                lastPosition = root;
            } else {
                ChainSegment lastSegment = this.segments.get(i - 1);
                lastPosition = lastSegment.position();
            }
            currentSegment.setDirectionVector(currentSegment.position().subtract(lastPosition));
            currentSegment.setPos(lastPosition.add(currentSegment.getDirectionVector().scale((double)currentSegment.getLength())));
        }
    }

    private void addSegment(float length, Vec3 dirVec) {
    }

    public void applyAcceleration(Vec3 accel) {
        this.targetV = this.targetV.add(accel);
    }

    protected void defineSynchedData(SynchedEntityData.Builder builder) {
    }

    protected void readAdditionalSaveData(CompoundTag pCompound) {
        this.segmentCount = pCompound.getInt("segment_count");
        this.segmentsUUIDs = new ArrayList<UUID>();
        for (int i = 0; i < this.segmentCount; ++i) {
            UUID thisUUID = pCompound.getUUID("segment_" + i);
            this.segmentsUUIDs.add(thisUUID);
        }
    }

    protected void addAdditionalSaveData(CompoundTag pCompound) {
        pCompound.putInt("segment_count", this.segmentCount);
        if (this.segmentCount != 0 && this.segmentsUUIDs.isEmpty()) {
            this.readAdditionalSaveData(pCompound);
        }
        for (int i = 0; i < this.segmentCount; ++i) {
            pCompound.putUUID("segment_" + i, this.segmentsUUIDs.get(i));
        }
    }
}

