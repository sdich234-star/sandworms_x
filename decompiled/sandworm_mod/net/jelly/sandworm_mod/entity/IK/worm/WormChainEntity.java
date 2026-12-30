/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  mod.chloeprime.aaaparticles.api.common.AAALevel
 *  mod.chloeprime.aaaparticles.api.common.ParticleEmitterInfo
 *  net.minecraft.core.BlockPos
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.protocol.common.custom.CustomPacketPayload
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Entity$RemovalReason
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.targeting.TargetingConditions
 *  net.minecraft.world.entity.item.ItemEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.LightLayer
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  net.neoforged.neoforge.network.PacketDistributor
 *  team.lodestar.lodestone.handlers.WorldEventHandler
 *  team.lodestar.lodestone.network.ScreenshakePayload
 *  team.lodestar.lodestone.systems.easing.Easing
 *  team.lodestar.lodestone.systems.worldevent.WorldEventInstance
 */
package net.jelly.sandworm_mod.entity.IK.worm;

import java.util.List;
import java.util.UUID;
import mod.chloeprime.aaaparticles.api.common.AAALevel;
import mod.chloeprime.aaaparticles.api.common.ParticleEmitterInfo;
import net.jelly.sandworm_mod.block.ModBlockEntities;
import net.jelly.sandworm_mod.config.CommonConfigs;
import net.jelly.sandworm_mod.entity.IK.ChainSegment;
import net.jelly.sandworm_mod.entity.IK.KinematicChainEntity;
import net.jelly.sandworm_mod.entity.IK.worm.WormHeadSegment;
import net.jelly.sandworm_mod.entity.IK.worm.WormSegment;
import net.jelly.sandworm_mod.entity.ModEntities;
import net.jelly.sandworm_mod.helper.BiomeHelper;
import net.jelly.sandworm_mod.item.ModItems;
import net.jelly.sandworm_mod.sound.ModSounds;
import net.jelly.sandworm_mod.worldevents.SonicBoomWorldEvent;
import net.jelly.sandworm_mod.worldevents.WormBreachWorldEvent;
import net.jelly.sandworm_mod.worldevents.WormRippleWorldEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;
import team.lodestar.lodestone.handlers.WorldEventHandler;
import team.lodestar.lodestone.network.ScreenshakePayload;
import team.lodestar.lodestone.systems.easing.Easing;
import team.lodestar.lodestone.systems.worldevent.WorldEventInstance;

public class WormChainEntity
extends KinematicChainEntity {
    private static float SPEED_SCALE = 1.3f;
    private boolean breaching = false;
    private int soundFrequencyCount = 0;
    private static final ParticleEmitterInfo SAND_IMPACT = new ParticleEmitterInfo(ResourceLocation.fromNamespaceAndPath((String)"sandworm_mod", (String)"sandimpact"));
    private static final ParticleEmitterInfo SLOWER_SAND_IMPACT = new ParticleEmitterInfo(ResourceLocation.fromNamespaceAndPath((String)"sandworm_mod", (String)"slowersandimpact"));
    private static final ParticleEmitterInfo SAND_SMOKE = new ParticleEmitterInfo(ResourceLocation.fromNamespaceAndPath((String)"sandworm_mod", (String)"sandsmoke"));
    public LivingEntity aggroTargetEntity;
    public boolean removed = false;
    private int discardTimer = 0;
    private int noTargetEscapeTimer = 0;
    private boolean escaping = false;
    private int noPlayerDiscardTimer = 0;
    private boolean isChasing = false;
    public int explodedTimes = 0;
    private WormHeadSegment head;
    public Vec3 thumperTarget = null;
    private int despawnTimer = 0;
    private int smokeCount = 0;

    public WormChainEntity(EntityType<?> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    private static final float SIZE_MULTIPLIER = 3.0f;

    private void initWorm() {
        if (this.segmentCount == 0) {
            Vec3 targetedObjectPos;
            int i;
            for (i = 0; i < 10; ++i) {
                this.addWormSegment(1.75f * SIZE_MULTIPLIER, new Vec3(1.0, 0.0, 0.0), new Vec3(7.5 * (double)((float)(i + 2) / 11.0f) * SIZE_MULTIPLIER, 7.5 * (double)((float)(i + 2) / 11.0f) * SIZE_MULTIPLIER, 5.0 * SIZE_MULTIPLIER));
            }
            for (i = 0; i < 80; ++i) {
                this.addWormSegment(1.75f * SIZE_MULTIPLIER, new Vec3(1.0, 0.0, 0.0), new Vec3(7.5 * SIZE_MULTIPLIER, 7.5 * SIZE_MULTIPLIER, 5.0 * SIZE_MULTIPLIER));
            }
            this.addHeadSegment(1.75f * SIZE_MULTIPLIER, new Vec3(1.0, 0.0, 0.0), new Vec3(7.5 * SIZE_MULTIPLIER, 7.5 * SIZE_MULTIPLIER, 5.0 * SIZE_MULTIPLIER));
            if (this.aggroTargetEntity == null && this.thumperTarget == null) {
                this.retarget(30.0f);
            }
            if ((targetedObjectPos = this.getTargetedObjectPos()) != null) {
                Vec3 lookAtAggroEntity = targetedObjectPos.subtract(this.position()).normalize();
                for (int i2 = 0; i2 < this.segmentCount; ++i2) {
                    ((ChainSegment)((Object)this.segments.get(i2))).setDirectionVector(lookAtAggroEntity);
                }
            }
        }
    }

    private void loadSavedSegments() {
        if (this.segmentCount != 0 && this.segments.isEmpty()) {
            List<ChainSegment> nearbyChainSegs = this.level().getEntitiesOfClass(ChainSegment.class, new AABB(this.position().add(200.0, 200.0, 200.0), this.position().add(-200.0, -200.0, -200.0)));
            for (int i = 0; i < this.segmentCount; ++i) {
                UUID thisUUID = (UUID)this.segmentsUUIDs.get(i);
                this.segments.add(nearbyChainSegs.stream().filter(obj -> obj.getStringUUID().equals(thisUUID.toString())).findFirst().orElse(null));
            }
        }
    }

    private int despawnBehavior() {
        for (int j = 0; j < this.segments.size(); ++j) {
            if (this.segments.get(j) != null) continue;
            if (this.discardTimer < 100) {
                ++this.discardTimer;
            } else {
                this.discard();
            }
            return 1;
        }
        this.discardTimer = 0;
        if (this.level().getNearestPlayer((Entity)this, 400.0) == null) {
            if (this.noPlayerDiscardTimer < 60) {
                ++this.noPlayerDiscardTimer;
            } else {
                this.discard();
            }
            return 1;
        }
        this.noPlayerDiscardTimer = 0;
        return 0;
    }

    private void fikBehavior() {
        if (!this.segments.isEmpty()) {
            this.setPos(((ChainSegment)((Object)this.segments.get(0))).position());
            Vec3 rootToEnd = ((ChainSegment)((Object)this.segments.get(this.segmentCount - 1))).position().subtract(((ChainSegment)((Object)this.segments.get(0))).position()).cross(new Vec3(0.0, 0.0, 1.0));
            for (int i = 0; i < this.segmentCount; ++i) {
                if (this.segments.get(i) == null) continue;
                ((ChainSegment)((Object)this.segments.get(i))).setUpVector(rootToEnd);
            }
        }
    }

    private void dolphinBehavior() {
        Vec3 targetedObjectPos = this.getTargetedObjectPos();
        if (!this.isChasing) {
            Vec3 towardTarget = targetedObjectPos.subtract(this.head.position()).normalize().multiply(20.0, 0.0, 20.0);
            this.goal = this.head.position().add(towardTarget.x, 0.0, towardTarget.z);
            this.goal = new Vec3(this.goal.x, targetedObjectPos.y, this.goal.z);
            this.isChasing = true;
        } else if (this.head.position().subtract(this.goal).horizontalDistance() <= 10.0) {
            Vec3 towardTarget = targetedObjectPos.subtract(this.head.position()).normalize().multiply(20.0, 0.0, 20.0);
            this.goal = this.head.position().add(towardTarget.x, 0.0, towardTarget.z);
            this.goal = new Vec3(this.goal.x, targetedObjectPos.y, this.goal.z);
        }
    }

    private void VFXSFXBehavior() {
        List<? extends Player> players = this.level().players();
        if (this.headIntersectsSuffocatingBlocks()) {
            float intensity;
            for (int i = 0; i < players.size(); ++i) {
                Player thisPlayer = (Player)players.get(i);
                float dist = thisPlayer.distanceTo((Entity)this.head);
                if (!(dist <= 100.0f)) continue;
                intensity = (float)Math.pow(1.0 + Math.pow(1.1f, dist - 17.5f), -1.0) + 0.2f;
                final float shakeIntensity = intensity;
                PacketDistributor.sendToPlayer((ServerPlayer)((ServerPlayer)thisPlayer), (CustomPacketPayload)new ScreenshakePayload(b -> b.setDuration(20).placedAt(this.head.position(), 200.0f).setEasing(Easing.CUBIC_OUT).setStrength(0.65f * shakeIntensity, 0.0f)), (CustomPacketPayload[])new CustomPacketPayload[0]);
            }
            Vec3 targetedObjectPos = this.getTargetedObjectPos();
            if (targetedObjectPos != null) {
                double dist = targetedObjectPos.distanceTo(this.head.position());
                intensity = (float)Math.pow(1.0 + Math.pow(1.1f, dist - 17.5), -1.0) + 0.2f;
                if ((float)this.soundFrequencyCount >= 10.0f - intensity * 10.0f) {
                    this.level().playSound(null, (Entity)this.head, SoundEvents.SAND_BREAK, SoundSource.HOSTILE, 80.0f * intensity, intensity);
                    this.head.playSound((SoundEvent)ModSounds.WORM_BURROW.get(), 80.0f * intensity, intensity);
                    this.soundFrequencyCount = 0;
                } else {
                    ++this.soundFrequencyCount;
                }
            }
        }
        Vec3 particlePos;
        if (!this.breaching && this.predictBreach(this.level(), this.head)) {
            this.breaching = true;
            particlePos = this.head.position().add(this.head.getDirectionVector().scale(8.0));
            AAALevel.addParticle((Level)this.level(), (boolean)true, (ParticleEmitterInfo)SLOWER_SAND_IMPACT.clone().scale(1.25f).position(particlePos));
            this.smokeParticles(this.level(), particlePos.add(0.0, -9.0, 0.0));
            if (!this.escaping) {
                this.playSound((SoundEvent)ModSounds.WORM_BREACH.get(), 10.0f, 1.0f);
            }
        } else if (this.breaching && !this.predictBreach(this.level(), this.head)) {
            this.breaching = false;
            particlePos = this.head.position().add(this.head.getDirectionVector().scale(8.0));
            AAALevel.addParticle((Level)this.level(), (boolean)true, (ParticleEmitterInfo)SLOWER_SAND_IMPACT.clone().scale(1.25f).position(particlePos));
            this.smokeParticles(this.level(), particlePos.add(0.0, -9.0, 0.0));
            if (!this.escaping) {
                this.playSound((SoundEvent)ModSounds.WORM_LAND.get(), 10.0f, 1.0f);
            }
        }
    }

    private boolean headIntersectsSuffocatingBlocks() {
        double halfWidth = 3.75;
        AABB originalSizeBounds = new AABB(
            this.head.getX() - halfWidth, this.head.getY(), this.head.getZ() - halfWidth,
            this.head.getX() + halfWidth, this.head.getY() + 7.5, this.head.getZ() + halfWidth
        );
        return this.level().collidesWithSuffocatingBlock(null, originalSizeBounds);
    }

    private void wormAIBehavior() {
        if (this.thumperTarget == null && (this.aggroTargetEntity == null || this.aggroTargetEntity.isRemoved() || this.aggroTargetEntity.isDeadOrDying() || !BiomeHelper.isDesertBiome((Entity)this.aggroTargetEntity))) {
            this.retarget(30.0f);
            if (this.noTargetEscapeTimer >= 20) {
                this.escaping = true;
            }
        } else if (!this.escaping) {
            Vec3 targetedObjectPos = this.getTargetedObjectPos();
            if (targetedObjectPos == null) {
                this.target = this.head.position().add(this.targetV);
                return;
            }
            if (this.head.position().subtract(targetedObjectPos).horizontalDistance() > 50.0) {
                this.dolphinBehavior();
            } else {
                this.isChasing = false;
            }
            if (!this.isChasing) {
                if (this.stage != 0 || !(targetedObjectPos.distanceTo(this.head.position()) < (double)(22.0f * SPEED_SCALE))) {
                    this.goal = targetedObjectPos;
                } else if (this.goal == null) {
                    this.goal = targetedObjectPos;
                } else if (this.stage == 0) {
                    this.sinkHole(this.level(), this.goal);
                }
            }
            this.target = this.head.position().add(this.targetV);
            Vec3 moveTowardVec = this.goal.subtract(this.head.position()).normalize();
            if (this.stage == 0) {
                this.applyAcceleration(moveTowardVec.scale(0.1 * (double)SPEED_SCALE));
                if (moveTowardVec.dot(this.head.getDirectionVector()) < 0.25 || !this.headIntersectsSuffocatingBlocks()) {
                    this.stage = 1;
                }
            }
            if (this.stage == 1) {
                if (!this.headIntersectsSuffocatingBlocks()) {
                    if (targetedObjectPos.y - this.head.position().y > 30.0) {
                        this.retarget(30.0f);
                    }
                    this.applyAcceleration(new Vec3(0.0, -0.0375, 0.0));
                    if (moveTowardVec.y < 0.0) {
                        moveTowardVec = new Vec3(moveTowardVec.x, 0.0, moveTowardVec.z);
                    }
                    if (this.goal.y - this.head.position().y < 20.0) {
                        this.applyAcceleration(moveTowardVec.scale(0.01));
                    }
                } else if (this.head.position().distanceTo(this.goal) > (double)(4.0f * SPEED_SCALE) && this.goal.y - this.head.position().y >= (double)(20.0f * SPEED_SCALE)) {
                    this.stage = 0;
                } else {
                    this.applyAcceleration(new Vec3(0.0, -0.02 * (double)SPEED_SCALE, 0.0));
                }
            }
        }
        if (this.escaping) {
            this.applyAcceleration(new Vec3(0.0, -0.0375, 0.0));
            this.target = this.head.position().add(this.targetV);
        }
    }

    @Override
    public void tick() {
        if (!this.level().isClientSide()) {
            this.loadSavedSegments();
            if (this.despawnBehavior() == 1) {
                return;
            }
            this.initWorm();
            this.fikBehavior();
            if (this.aggroTargetEntity != null) {
                this.despawnTimer = !(this.aggroTargetEntity instanceof Player) ? ++this.despawnTimer : (((Player)this.aggroTargetEntity).isCreative() ? ++this.despawnTimer : 0);
                if (this.despawnTimer >= (Integer)CommonConfigs.DESPAWN_TIMER.get() * 20) {
                    this.escaping = true;
                }
            }
            if (!this.segments.isEmpty()) {
                BlockPos thumperBPos;
                if (this.head == null && ((Object)((Object)((ChainSegment)((Object)this.segments.get(this.segmentCount - 1))))).getClass() == WormHeadSegment.class) {
                    this.head = (WormHeadSegment)((Object)this.segments.get(this.segmentCount - 1));
                }
                if (this.thumperTarget != null && this.head.isColliding(thumperBPos = BlockPos.containing((double)this.thumperTarget.x, (double)this.thumperTarget.y, (double)this.thumperTarget.z), this.level().getBlockState(thumperBPos))) {
                    this.level().destroyBlock(thumperBPos, false);
                }
                this.wormAIBehavior();
                this.VFXSFXBehavior();
                this.fabrik();
            }
        }
    }

    private void retarget(float yRange) {
        double deltaY;
        double distanceSq;
        double deltaZ;
        double deltaX;
        Vec3 headPos = ((ChainSegment)((Object)this.segments.get(this.segmentCount - 1))).position();
        List<LivingEntity> nearbyEntities = this.level().getEntitiesOfClass(LivingEntity.class, new AABB(headPos.x + 150.0, headPos.y + 150.0, headPos.z + 150.0, headPos.x - 150.0, headPos.y - 150.0, headPos.z - 150.0));
        List<Player> nearbyPlayers = this.level().getNearbyPlayers(TargetingConditions.forNonCombat(), null, new AABB(headPos.x + 150.0, headPos.y + 150.0, headPos.z + 150.0, headPos.x - 150.0, headPos.y - 150.0, headPos.z - 150.0));
        LivingEntity closestEntity = null;
        double closestDistanceSq = Double.MAX_VALUE;
        LivingEntity farthestTooCloseEntity = null;
        double fartestTooCloseDistanceSq = 0.0;
        for (Player entity : nearbyPlayers) {
            if (!BiomeHelper.isDesertBiome((Entity)entity) || this.level().getBrightness(LightLayer.SKY, entity.blockPosition()) <= 0 || entity.isSpectator() || entity.isCreative()) continue;
            deltaX = entity.getX() - headPos.x;
            deltaZ = entity.getZ() - headPos.z;
            distanceSq = deltaX * deltaX + deltaZ * deltaZ;
            deltaY = entity.getY() - headPos.y;
            if (distanceSq >= 400.0 && deltaY <= (double)yRange) {
                if (!(distanceSq < closestDistanceSq)) continue;
                closestDistanceSq = distanceSq;
                closestEntity = entity;
                continue;
            }
            if (!(deltaY <= (double)yRange) || !(distanceSq > fartestTooCloseDistanceSq)) continue;
            fartestTooCloseDistanceSq = distanceSq;
            farthestTooCloseEntity = entity;
        }
        if (closestEntity == null & farthestTooCloseEntity == null) {
            closestDistanceSq = Double.MAX_VALUE;
            fartestTooCloseDistanceSq = 0.0;
            for (LivingEntity entity : nearbyEntities) {
                if (!BiomeHelper.isDesertBiome((Entity)entity) || this.level().getBrightness(LightLayer.SKY, entity.blockPosition()) <= 0) continue;
                deltaX = entity.getX() - headPos.x;
                deltaZ = entity.getZ() - headPos.z;
                distanceSq = deltaX * deltaX + deltaZ * deltaZ;
                deltaY = entity.getY() - headPos.y;
                if (distanceSq >= 400.0 && deltaY <= (double)yRange) {
                    if (!(distanceSq < closestDistanceSq)) continue;
                    closestDistanceSq = distanceSq;
                    closestEntity = entity;
                    continue;
                }
                if (!(deltaY <= (double)yRange) || !(distanceSq > fartestTooCloseDistanceSq)) continue;
                fartestTooCloseDistanceSq = distanceSq;
                farthestTooCloseEntity = entity;
            }
        }
        if (closestEntity == null) {
            closestEntity = farthestTooCloseEntity;
        }
        this.aggroTargetEntity = closestEntity;
        this.noTargetEscapeTimer = closestEntity == null ? ++this.noTargetEscapeTimer : 0;
    }

    private boolean predictBreach(Level level, WormSegment head) {
        Vec3 targetedObjectPos = this.getTargetedObjectPos();
        if (targetedObjectPos != null && targetedObjectPos.y - head.getY() > 20.0) {
            return false;
        }
        Vec3 futurePos = head.position().add(head.getDirectionVector().scale(10.0));
        BlockPos futureBPos = new BlockPos((int)futurePos.x, (int)futurePos.y, (int)futurePos.z);
        return !level.getBlockState(futureBPos).isSuffocating((BlockGetter)level, futureBPos) && !level.getBlockState(futureBPos).is(Blocks.CAVE_AIR);
    }

    private void addWormSegment(float length, Vec3 dirVec, Vec3 scale) {
        if (!this.level().isClientSide()) {
            if (this.segments.isEmpty()) {
                WormSegment chainSegment = new WormSegment((EntityType)ModEntities.WORM_SEGMENT.get(), this.level());
                chainSegment.setLength(length);
                chainSegment.setDirectionVector(dirVec);
                chainSegment.setVisualScale(scale);
                chainSegment.setOwnerEntityUUID(this.getUUID());
                Vec3 pos = this.position();
                chainSegment.moveTo(pos);
                this.segments.add(chainSegment);
                this.segmentsUUIDs.add(chainSegment.getUUID());
                this.level().addFreshEntity((Entity)chainSegment);
            } else {
                WormSegment chainSegment = new WormSegment((EntityType)ModEntities.WORM_SEGMENT.get(), this.level());
                chainSegment.setLength(length);
                chainSegment.setDirectionVector(dirVec);
                chainSegment.setVisualScale(scale);
                chainSegment.setOwnerEntityUUID(this.getUUID());
                Vec3 pos = ((ChainSegment)((Object)this.segments.get(this.segments.size() - 1))).position();
                chainSegment.moveTo(pos);
                this.segments.add(chainSegment);
                this.segmentsUUIDs.add(chainSegment.getUUID());
                this.level().addFreshEntity((Entity)chainSegment);
            }
        }
        ++this.segmentCount;
    }

    private void addHeadSegment(float length, Vec3 dirVec, Vec3 scale) {
        if (!this.level().isClientSide()) {
            if (this.segments.isEmpty()) {
                System.err.println("worm head spawned not as last segment");
                return;
            }
            WormHeadSegment chainSegment = new WormHeadSegment((EntityType)ModEntities.WORM_HEAD_SEGMENT.get(), this.level());
            chainSegment.setLength(length);
            chainSegment.setDirectionVector(dirVec);
            chainSegment.setVisualScale(scale);
            chainSegment.setOwnerEntityUUID(this.getUUID());
            Vec3 pos = ((ChainSegment)((Object)this.segments.get(this.segments.size() - 1))).position().add(dirVec.normalize().scale((double)length));
            chainSegment.moveTo(pos);
            this.segments.add(chainSegment);
            this.segmentsUUIDs.add(chainSegment.getUUID());
            this.level().addFreshEntity((Entity)chainSegment);
        }
        ++this.segmentCount;
    }

    @Override
    public void fabrik() {
        for (int i = 0; Math.abs(this.target.subtract(((ChainSegment)((Object)this.segments.get(this.segmentCount - 1))).position()).length()) > (double)this.tolerance && i <= 10; ++i) {
            this.fabrikForward();
        }
    }

    @Override
    public void applyAcceleration(Vec3 accel) {
        super.applyAcceleration(accel);
        if (this.targetV.length() > (double)SPEED_SCALE) {
            this.targetV = this.targetV.normalize().scale((double)SPEED_SCALE);
        }
    }

    public void blastHit() {
        this.targetV = new Vec3(this.targetV.x * 0.075, this.targetV.y + 1.2, this.targetV.z * 0.075);
        this.sonicBoom();
        ++this.explodedTimes;
        if (this.explodedTimes >= (Integer)CommonConfigs.HEALTH.get()) {
            ItemEntity toothItem = new ItemEntity(this.level(), this.head.getX(), this.head.getY(), this.head.getZ(), new ItemStack((ItemLike)ModItems.WORM_TOOTH.get(), 1));
            this.level().addFreshEntity((Entity)toothItem);
            this.escaping = true;
        }
    }

    public void setAggroTargetEntity(LivingEntity target) {
        this.aggroTargetEntity = target;
    }

    public void remove(Entity.RemovalReason pReason) {
        if (!this.level().isClientSide()) {
            for (int i = 0; i < this.segments.size(); ++i) {
                if (this.segments.get(i) == null) continue;
                ((ChainSegment)((Object)this.segments.get(i))).discard();
            }
        }
        super.remove(pReason);
    }

    private void smokeParticles(Level level, Vec3 pos) {
        ++this.smokeCount;
        WormBreachWorldEvent breachEvent = new WormBreachWorldEvent().setPosition(pos);
        breachEvent.start(level);
        breachEvent.setDirty();
        WorldEventHandler.addWorldEvent((Level)level, (WorldEventInstance)breachEvent);
    }

    private void sinkHole(Level level, Vec3 pos) {
        WormRippleWorldEvent breachEvent = new WormRippleWorldEvent().spawnRipple(pos);
        breachEvent.start(level);
        breachEvent.setDirty();
        WorldEventHandler.addWorldEvent((Level)level, (WorldEventInstance)breachEvent);
    }

    private void sonicBoom() {
        if (this.head == null) {
            return;
        }
        SonicBoomWorldEvent breachEvent = new SonicBoomWorldEvent().spawnRipple(this.head);
        breachEvent.start(this.level());
        breachEvent.setDirty();
        WorldEventHandler.addWorldEvent((Level)this.level(), (WorldEventInstance)breachEvent);
        List<? extends Player> players = this.level().players();
        players.forEach(player -> {
            float dist = player.distanceTo((Entity)this.head);
            if (dist <= 100.0f && player instanceof ServerPlayer serverPlayer) {
                PacketDistributor.sendToPlayer(serverPlayer, (CustomPacketPayload)new ScreenshakePayload(b -> b.setDuration(80).placedAt(this.head.position(), 200.0f).setEasing(Easing.CUBIC_OUT).setStrength(0.85f)), (CustomPacketPayload[])new CustomPacketPayload[0]);
            }
        });
    }

    private Vec3 getTargetedObjectPos() {
        if (this.thumperTarget != null) {
            BlockEntity thumper = this.level().getBlockEntity(BlockPos.containing((double)this.thumperTarget.x, (double)this.thumperTarget.y, (double)this.thumperTarget.z));
            if (thumper == null || thumper.getType() != ModBlockEntities.THUMPER_ENTITY.get()) {
                this.thumperTarget = null;
            }
            return this.thumperTarget;
        }
        if (this.aggroTargetEntity != null) {
            return this.aggroTargetEntity.position();
        }
        return null;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag pCompound) {
        super.readAdditionalSaveData(pCompound);
        this.removed = pCompound.getBoolean("removed");
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag pCompound) {
        super.addAdditionalSaveData(pCompound);
        pCompound.putBoolean("removed", this.removed);
    }
}

