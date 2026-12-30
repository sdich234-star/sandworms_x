/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.commands.arguments.EntityAnchorArgument$Anchor
 *  net.minecraft.core.Holder
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.syncher.SynchedEntityData$Builder
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  software.bernie.geckolib.animatable.GeoAnimatable
 *  software.bernie.geckolib.animatable.GeoEntity
 *  software.bernie.geckolib.animatable.instance.AnimatableInstanceCache
 *  software.bernie.geckolib.animatable.instance.SingletonAnimatableInstanceCache
 *  software.bernie.geckolib.animation.AnimatableManager$ControllerRegistrar
 *  software.bernie.geckolib.animation.AnimationController
 *  software.bernie.geckolib.animation.AnimationState
 *  software.bernie.geckolib.animation.PlayState
 */
package net.jelly.sandworm_mod.entity.IK.worm;

import java.util.List;
import java.util.UUID;
import net.jelly.sandworm_mod.config.CommonConfigs;
import net.jelly.sandworm_mod.entity.IK.ChainSegment;
import net.jelly.sandworm_mod.entity.IK.worm.WormChainEntity;
import net.jelly.sandworm_mod.registry.common.DamageTypesRegistry;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animatable.instance.SingletonAnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.animation.PlayState;

public class WormSegment
extends ChainSegment
implements GeoEntity {
    private static int STAGE_TRACK = 0;
    private static int STAGE_BURROW = 1;
    private int stage = 0;
    private AnimatableInstanceCache cache = new SingletonAnimatableInstanceCache((GeoAnimatable)this);
    private UUID ownerEntityUUID;
    private transient WormChainEntity cachedOwner;
    private int ownerLookupCooldown = 0;
    private int discardTimer = 0;
    private DamageSource dmgSource = new DamageSource((Holder)this.level().registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypesRegistry.WORM));

    public WormSegment(EntityType<?> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    public void tick() {
        super.tick();
        this.lookAt(EntityAnchorArgument.Anchor.FEET, this.position().add(this.getDirectionVector()));
        if (!this.level().isClientSide()) {
            if (this.getOwner() == null) {
                if (this.discardTimer < 120) {
                    ++this.discardTimer;
                } else {
                    this.discard();
                }
            } else {
                this.discardTimer = 0;
            }
            List<LivingEntity> collidingEntities = this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox());
            for (int i = 0; i < collidingEntities.size(); ++i) {
                LivingEntity target = collidingEntities.get(i);
                if (target.hurtTime != 0) continue;
                Vec3 vec3 = target.position().subtract(this.position()).normalize();
                target.hurt(this.dmgSource, (float)this.getDamage());
                Vec3 knockback = this.getKB();
                target.addDeltaMovement(new Vec3(vec3.x * knockback.x, vec3.y * knockback.y, vec3.z * knockback.z));
            }
        }
    }

    protected double getDamage() {
        return 10.0 * (Double)CommonConfigs.DAMAGE_SCALE.get();
    }

    protected Vec3 getKB() {
        return new Vec3(3.0, 2.0, 3.0);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
    }

    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {
        controllerRegistrar.add(new AnimationController((GeoAnimatable)this, "controller", 0, this::predicate));
    }

    private <T extends GeoAnimatable> PlayState predicate(AnimationState<T> tAnimationState) {
        return PlayState.CONTINUE;
    }

    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag pCompound) {
        super.readAdditionalSaveData(pCompound);
        this.ownerEntityUUID = pCompound.getUUID("chain_entity_UUID");
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag pCompound) {
        super.addAdditionalSaveData(pCompound);
        pCompound.putUUID("chain_entity_UUID", this.ownerEntityUUID);
    }

    public void setOwnerEntityUUID(UUID uuid) {
        this.ownerEntityUUID = uuid;
        this.cachedOwner = null;
        this.ownerLookupCooldown = 0;
    }

    public WormChainEntity getOwner() {
        if (this.cachedOwner != null && !this.cachedOwner.isRemoved()) {
            return this.cachedOwner;
        }
        if (this.ownerEntityUUID == null) {
            return null;
        }
        if (this.ownerLookupCooldown > 0) {
            --this.ownerLookupCooldown;
            return null;
        }
        this.ownerLookupCooldown = 20;
        AABB searchBounds = new AABB(this.position().add(200.0, 200.0, 200.0), this.position().add(-200.0, -200.0, -200.0));
        this.cachedOwner = this.level().getEntitiesOfClass(WormChainEntity.class, searchBounds).stream()
            .filter(entity -> entity.getUUID().equals(this.ownerEntityUUID))
            .findFirst().orElse(null);
        return this.cachedOwner;
    }

    public boolean shouldRenderAtSqrDistance(double pDistance) {
        return true;
    }
}

