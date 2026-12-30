/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.syncher.EntityDataAccessor
 *  net.minecraft.network.syncher.EntityDataSerializer
 *  net.minecraft.network.syncher.EntityDataSerializers
 *  net.minecraft.network.syncher.SynchedEntityData
 *  net.minecraft.network.syncher.SynchedEntityData$Builder
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.Vec3
 *  org.joml.Vector3f
 */
package net.jelly.sandworm_mod.entity.IK;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

public class ChainSegment
extends Entity {
    private static final EntityDataAccessor<Vector3f> DIR_VEC = SynchedEntityData.defineId(ChainSegment.class, (EntityDataSerializer)EntityDataSerializers.VECTOR3);
    private static final EntityDataAccessor<Float> LENGTH = SynchedEntityData.defineId(ChainSegment.class, (EntityDataSerializer)EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Vector3f> VISUAL_SCALE = SynchedEntityData.defineId(ChainSegment.class, (EntityDataSerializer)EntityDataSerializers.VECTOR3);
    private static final EntityDataAccessor<Vector3f> UP_VEC = SynchedEntityData.defineId(ChainSegment.class, (EntityDataSerializer)EntityDataSerializers.VECTOR3);

    public ChainSegment(EntityType<?> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(LENGTH, (Object)Float.valueOf(10.0f));
        builder.define(VISUAL_SCALE, (Object)new Vec3(1.0, 1.0, 1.0).toVector3f());
        builder.define(DIR_VEC, (Object)new Vec3(0.0, 2.0, 0.0).toVector3f());
        builder.define(UP_VEC, (Object)new Vec3(0.0, 1.0, 0.0).toVector3f());
    }

    public void tick() {
        super.tick();
    }

    public float getLength() {
        return ((Float)this.entityData.get(LENGTH)).floatValue();
    }

    public void setLength(float length) {
        this.entityData.set(LENGTH, (Object)Float.valueOf(length));
    }

    public Vec3 getVisualScale() {
        return new Vec3((Vector3f)this.entityData.get(VISUAL_SCALE));
    }

    public void setVisualScale(Vec3 scaleVec) {
        this.entityData.set(VISUAL_SCALE, (Object)scaleVec.toVector3f());
    }

    public Vec3 getDirectionVector() {
        return new Vec3((Vector3f)this.entityData.get(DIR_VEC));
    }

    public void setDirectionVector(Vec3 dirVec) {
        this.entityData.set(DIR_VEC, (Object)dirVec.normalize().toVector3f());
    }

    public Vec3 getUpVector() {
        return new Vec3((Vector3f)this.entityData.get(UP_VEC));
    }

    public void setUpVector(Vec3 upVec) {
        this.entityData.set(UP_VEC, (Object)upVec.normalize().toVector3f());
    }

    protected void readAdditionalSaveData(CompoundTag pCompound) {
        this.entityData.set(LENGTH, (Object)Float.valueOf(pCompound.getFloat("segment_length")));
        this.entityData.set(DIR_VEC, (Object)new Vector3f(pCompound.getFloat("dir_vec_x"), pCompound.getFloat("dir_vec_y"), pCompound.getFloat("dir_vec_z")));
        this.entityData.set(VISUAL_SCALE, (Object)new Vector3f(pCompound.getFloat("scale_vec_x"), pCompound.getFloat("scale_vec_y"), pCompound.getFloat("scale_vec_z")));
    }

    protected void addAdditionalSaveData(CompoundTag pCompound) {
        pCompound.putFloat("segment_length", ((Float)this.entityData.get(LENGTH)).floatValue());
        Vector3f dir_vec = (Vector3f)this.entityData.get(DIR_VEC);
        pCompound.putFloat("dir_vec_x", dir_vec.get(0));
        pCompound.putFloat("dir_vec_y", dir_vec.get(1));
        pCompound.putFloat("dir_vec_z", dir_vec.get(2));
        Vector3f scale_vec = (Vector3f)this.entityData.get(VISUAL_SCALE);
        pCompound.putFloat("scale_vec_x", scale_vec.get(0));
        pCompound.putFloat("scale_vec_y", scale_vec.get(1));
        pCompound.putFloat("scale_vec_z", scale_vec.get(2));
    }

    public boolean fireImmune() {
        return true;
    }
}

