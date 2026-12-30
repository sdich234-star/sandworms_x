/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.protocol.common.custom.CustomPacketPayload
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.targeting.TargetingConditions
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  net.neoforged.neoforge.network.PacketDistributor
 *  team.lodestar.lodestone.network.ScreenshakePayload
 *  team.lodestar.lodestone.systems.easing.Easing
 */
package net.jelly.sandworm_mod.helper;

import java.util.List;
import java.util.Random;
import net.jelly.sandworm_mod.advancements.AdvancementTrigger;
import net.jelly.sandworm_mod.advancements.AdvancementTriggerRegistry;
import net.jelly.sandworm_mod.capabilities.wormsign.ModAttachments;
import net.jelly.sandworm_mod.capabilities.wormsign.WormSign;
import net.jelly.sandworm_mod.entity.IK.worm.WormChainEntity;
import net.jelly.sandworm_mod.entity.ModEntities;
import net.jelly.sandworm_mod.helper.BiomeHelper;
import net.jelly.sandworm_mod.sound.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;
import team.lodestar.lodestone.network.ScreenshakePayload;
import team.lodestar.lodestone.systems.easing.Easing;

public class WarningSpawnHelper {
    public static void warningScreenshake(Player player, double strength, SoundEvent sound, int stage, int wormsign) {
        player.level().playSeededSound(null, player.getX(), player.getY(), player.getZ(), sound, SoundSource.MASTER, 12.5f, 1.0f, 0L);
        WormSign ws = (WormSign)player.getData(ModAttachments.WORM_SIGN.get());
        ws.setStage(stage);
        ws.setWS(wormsign);
        ws.setSignTimer();
        List<Player> nearbyPlayers = player.level().getNearbyPlayers(TargetingConditions.forNonCombat(), null, new AABB(player.position().add(200.0, 500.0, 200.0), player.position().subtract(200.0, 500.0, 200.0)));
        nearbyPlayers.forEach(p -> {
            if (p instanceof ServerPlayer serverPlayer) {
                PacketDistributor.sendToPlayer(serverPlayer, (CustomPacketPayload)new ScreenshakePayload(b -> b.setDuration(410).setEasing(Easing.SINE_IN_OUT).setStrength((float)strength).placedAt(p.position(), Float.MAX_VALUE, Easing.LINEAR)), (CustomPacketPayload[])new CustomPacketPayload[0]);
            }
        });
    }

    public static void thumperWarning(Level level, Vec3 pos) {
        double strength = 0.6;
        level.playSeededSound(null, pos.x, pos.y, pos.z, (SoundEvent)ModSounds.WORM_WARNING_2.get(), SoundSource.MASTER, 12.5f, 1.0f, 0L);
        List<Player> nearbyPlayers = level.getNearbyPlayers(TargetingConditions.forNonCombat(), null, new AABB(pos.add(200.0, 500.0, 200.0), pos.subtract(200.0, 500.0, 200.0)));
        nearbyPlayers.forEach(p -> {
            if (p instanceof ServerPlayer serverPlayer) {
                PacketDistributor.sendToPlayer(serverPlayer, (CustomPacketPayload)new ScreenshakePayload(b -> b.setDuration(410).setEasing(Easing.SINE_IN_OUT).setStrength((float)strength).placedAt(p.position(), Float.MAX_VALUE, Easing.LINEAR)), (CustomPacketPayload[])new CustomPacketPayload[0]);
            }
        });
    }

    private static Vec3 spawnPosOffset() {
        Random random = new Random();
        float xOffset = random.nextInt(100) + 100;
        if (random.nextBoolean()) {
            xOffset *= -1.0f;
        }
        float zOffset = random.nextInt(100) + 100;
        if (random.nextBoolean()) {
            zOffset *= -1.0f;
        }
        float yOffset = -5.0f;
        return new Vec3((double)xOffset, (double)yOffset, (double)zOffset);
    }

    public static void spawnWorm(Player player) {
        if (player.level().isClientSide()) {
            return;
        }
        WormChainEntity sandWorm = new WormChainEntity((EntityType)ModEntities.WORM_CHAIN.get(), player.level());
        Vec3 sandWormSpawnPos = player.position().add(WarningSpawnHelper.spawnPosOffset());
        int spawnChecks = 0;
        while (!BiomeHelper.isDesertBiome(player.getServer().getLevel(player.level().dimension()), new BlockPos((int)sandWormSpawnPos.x, (int)sandWormSpawnPos.y, (int)sandWormSpawnPos.z)) && spawnChecks++ < 100) {
            sandWormSpawnPos = player.position().add(WarningSpawnHelper.spawnPosOffset());
        }
        if (!BiomeHelper.isDesertBiome(player.getServer().getLevel(player.level().dimension()), BlockPos.containing(sandWormSpawnPos))) return;
        sandWorm.moveTo(sandWormSpawnPos);
        sandWorm.setAggroTargetEntity((LivingEntity)player);
        player.level().addFreshEntity((Entity)sandWorm);
        sandWorm.playSound((SoundEvent)ModSounds.WORM_SPAWN.get(), 100.0f, 1.0f);
        if (player instanceof ServerPlayer serverPlayer) {
            AdvancementTriggerRegistry.SHAI_HULUD.get().trigger(serverPlayer);
        }
    }

    public static WormChainEntity spawnWormThumper(Level level, BlockPos bPos) {
        if (level.isClientSide()) {
            return null;
        }
        Vec3 pos = bPos.getCenter();
        WormChainEntity sandWorm = new WormChainEntity((EntityType)ModEntities.WORM_CHAIN.get(), level);
        Vec3 sandWormSpawnPos = pos.add(WarningSpawnHelper.spawnPosOffset());
        int spawnChecks = 0;
        while (!BiomeHelper.isDesertBiome(level.getServer().getLevel(level.dimension()), BlockPos.containing(sandWormSpawnPos)) && spawnChecks++ < 100) {
            sandWormSpawnPos = pos.add(WarningSpawnHelper.spawnPosOffset());
        }
        if (!BiomeHelper.isDesertBiome(level.getServer().getLevel(level.dimension()), BlockPos.containing(sandWormSpawnPos))) return null;
        sandWorm.moveTo(sandWormSpawnPos);
        sandWorm.thumperTarget = pos;
        level.addFreshEntity((Entity)sandWorm);
        sandWorm.playSound((SoundEvent)ModSounds.WORM_SPAWN.get(), 100.0f, 1.0f);
        return sandWorm;
    }
}

