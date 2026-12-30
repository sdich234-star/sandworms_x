/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.entity.ai.targeting.TargetingConditions
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.phys.AABB
 *  software.bernie.geckolib.animatable.GeoAnimatable
 *  software.bernie.geckolib.animatable.GeoBlockEntity
 *  software.bernie.geckolib.animatable.instance.AnimatableInstanceCache
 *  software.bernie.geckolib.animatable.instance.SingletonAnimatableInstanceCache
 *  software.bernie.geckolib.animation.AnimatableManager$ControllerRegistrar
 *  software.bernie.geckolib.animation.AnimationController
 *  software.bernie.geckolib.animation.AnimationState
 *  software.bernie.geckolib.animation.PlayState
 *  software.bernie.geckolib.animation.RawAnimation
 */
package net.jelly.sandworm_mod.block;

import net.jelly.sandworm_mod.advancements.AdvancementTrigger;
import net.jelly.sandworm_mod.advancements.AdvancementTriggerRegistry;
import net.jelly.sandworm_mod.block.ModBlockEntities;
import net.jelly.sandworm_mod.block.ThumperBlock;
import net.jelly.sandworm_mod.config.CommonConfigs;
import net.jelly.sandworm_mod.entity.IK.worm.WormChainEntity;
import net.jelly.sandworm_mod.helper.BiomeHelper;
import net.jelly.sandworm_mod.helper.WarningSpawnHelper;
import net.jelly.sandworm_mod.sound.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.AABB;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.animatable.GeoBlockEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animatable.instance.SingletonAnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.animation.RawAnimation;

public class ThumperBlockEntity
extends BlockEntity
implements GeoBlockEntity {
    private AnimatableInstanceCache cache = new SingletonAnimatableInstanceCache((GeoAnimatable)this);
    private boolean thumping = false;
    private int wormSign = 0;
    private int pauseTicks = 0;
    private int soundTimer = 50;
    private boolean startAnimation = false;

    public ThumperBlockEntity(BlockPos pPos, BlockState pBlockState) {
        super((BlockEntityType)ModBlockEntities.THUMPER_ENTITY.get(), pPos, pBlockState);
    }

    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {
        controllerRegistrar.add(new AnimationController((GeoAnimatable)this, "controller", 0, this::predicate));
    }

    private <T extends GeoAnimatable> PlayState predicate(AnimationState<T> tAnimationState) {
        if (this.startAnimation) {
            tAnimationState.getController().setAnimation(RawAnimation.begin().thenPlay("thump"));
        } else {
            tAnimationState.getController().setAnimation(RawAnimation.begin().thenWait(2));
        }
        return PlayState.CONTINUE;
    }

    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    public static void tick(Level level, BlockPos blockPos, BlockState blockState, ThumperBlockEntity e) {
        e.thumping = (Boolean)blockState.getValue((Property)ThumperBlock.THUMPING);
        if (e.thumping) {
            if (e.soundTimer == 40) {
                e.startAnimation = false;
            } else if (e.soundTimer == 52) {
                level.playSound(null, blockPos, (SoundEvent)ModSounds.THUMPER.get(), SoundSource.BLOCKS, 7.0f, 1.0f);
            }
            if (e.soundTimer >= 55) {
                e.startAnimation = true;
                e.soundTimer = 0;
            } else {
                ++e.soundTimer;
            }
        } else {
            e.soundTimer = 39;
        }
        if (level.isClientSide()) {
            return;
        }
        if (!level.getBlockState(blockPos.below()).isSolid()) {
            level.destroyBlock(blockPos, true);
        }
        if (e.pauseTicks > 0) {
            --e.pauseTicks;
            return;
        }
        if (!level.getEntitiesOfClass(WormChainEntity.class, new AABB(blockPos.getCenter().add(600.0, 200.0, 600.0), blockPos.getCenter().subtract(600.0, 200.0, 600.0))).isEmpty()) {
            e.wormSign = 0;
            return;
        }
        if (e.thumping && BiomeHelper.isDesertBiome((ServerLevel)level, blockPos)) {
            ++e.wormSign;
        } else {
            if (e.wormSign > 0) {
                --e.wormSign;
            }
            return;
        }
        if (e.thumping && e.wormSign == (Integer)CommonConfigs.SPAWNWORM_WORMSIGN.get() / 20) {
            e.pauseTicks = 500;
            ++e.wormSign;
            WarningSpawnHelper.thumperWarning(level, blockPos.getCenter());
        } else if (e.wormSign >= (Integer)CommonConfigs.SPAWNWORM_WORMSIGN.get() / 10) {
            e.wormSign = 0;
            e.pauseTicks = 500;
            WarningSpawnHelper.spawnWormThumper(level, blockPos);
            level.getNearbyPlayers(TargetingConditions.forNonCombat(), null, new AABB((double)(blockPos.getX() - 50), (double)(blockPos.getY() - 200), (double)(blockPos.getZ() - 50), (double)(blockPos.getX() + 50), (double)(blockPos.getY() + 200), (double)(blockPos.getZ() + 50))).forEach(player -> ((AdvancementTrigger)((Object)((Object)AdvancementTriggerRegistry.THUMPER.get()))).trigger((ServerPlayer)player));
        }
    }
}

