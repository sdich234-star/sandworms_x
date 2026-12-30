/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Holder
 *  net.minecraft.core.Holder$Reference
 *  net.minecraft.core.Registry
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.enchantment.EnchantmentHelper
 *  net.minecraft.world.item.enchantment.Enchantments
 *  net.minecraft.world.level.LightLayer
 *  net.minecraft.world.phys.AABB
 *  net.neoforged.bus.api.SubscribeEvent
 *  net.neoforged.fml.common.EventBusSubscriber
 *  net.neoforged.neoforge.event.entity.living.LivingEvent$LivingJumpEvent
 *  net.neoforged.neoforge.event.tick.PlayerTickEvent$Post
 */
package net.jelly.sandworm_mod.event;

import net.jelly.sandworm_mod.capabilities.wormsign.ModAttachments;
import net.jelly.sandworm_mod.capabilities.wormsign.WormSign;
import net.jelly.sandworm_mod.config.CommonConfigs;
import net.jelly.sandworm_mod.entity.IK.worm.WormChainEntity;
import net.jelly.sandworm_mod.helper.BiomeHelper;
import net.jelly.sandworm_mod.helper.WarningSpawnHelper;
import net.jelly.sandworm_mod.sound.ModSounds;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.phys.AABB;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid="sandworm_mod")
public class WormSignHandler {
    @SubscribeEvent
    public static void tickWS(PlayerTickEvent.Post event) {
        int spawnWorm = (Integer)CommonConfigs.SPAWNWORM_WORMSIGN.get();
        Player player = event.getEntity();
        if (player.level().isClientSide()) {
            return;
        }
        if (!BiomeHelper.isDesertBiome(player.getServer().getLevel(player.level().dimension()), player.blockPosition()) || player.level().getBrightness(LightLayer.SKY, player.blockPosition()) <= 0) {
            WormSign ws = (WormSign)player.getData(ModAttachments.WORM_SIGN.get());
            WormSignHandler.decrementWormSign(1, ws);
            return;
        }
        if (!player.level().getEntitiesOfClass(WormChainEntity.class, new AABB(player.position().add(600.0, 200.0, 600.0), player.position().subtract(600.0, 200.0, 600.0))).isEmpty()) {
            WormSign ws = (WormSign)player.getData(ModAttachments.WORM_SIGN.get());
            ws.setStage(0);
            ws.setStageTimer(0);
            ws.subWS(2 * spawnWorm);
            ws.setMultiplier(0.0);
            ws.setRespawnTimer((Integer)CommonConfigs.RESPAWN_DURATION.get() * 40);
            return;
        }
        int softBoots = WormSignHandler.getSoftBootsLevel(player);
        WormSign ws = (WormSign)player.getData(ModAttachments.WORM_SIGN.get());
        if (!ws.canRespawn()) {
            ws.decrementRespawnTimer();
            return;
        }
        if (ws.getSignTimer() < 200) {
            if (player.isSprinting()) {
                WormSignHandler.incrementWormSign(4 - softBoots, player, ws);
            }
            ws.addThisJumpTime(1);
            ws.addMultiplier(-0.01);
            if (ws.getSignTimer() == 0) {
                WormSignHandler.decrementWormSign(1, ws);
            }
            if (ws.getWS() >= spawnWorm) {
                ws.setWS(0);
                WarningSpawnHelper.spawnWorm(player);
            }
        }
        ws.decrementSignTimer();
    }

    @SubscribeEvent
    public static void onPlayerJump(LivingEvent.LivingJumpEvent event) {
        if (event.getEntity().level().isClientSide()) {
            return;
        }
        LivingEntity livingEntity = event.getEntity();
        if (!(livingEntity instanceof Player)) {
            return;
        }
        Player player = (Player)livingEntity;
        int softBoots = WormSignHandler.getSoftBootsLevel(player);
        if (!BiomeHelper.isDesertBiome(player.getServer().getLevel(player.level().dimension()), player.blockPosition()) || player.level().getBrightness(LightLayer.SKY, player.blockPosition()) <= 0) {
            return;
        }
        WormSign ws = (WormSign)player.getData(ModAttachments.WORM_SIGN.get());
        if (ws.getSignTimer() < 200) {
            float lastJump = ws.getLastJumpTime();
            float thisJump = ws.getThisJumpTime();
            float percentDiff = Math.abs(lastJump - thisJump) / ((lastJump + thisJump) / 2.0f);
            float similarity = 1.0f - percentDiff;
            ws.addMultiplier((double)similarity * 0.7);
            WormSignHandler.incrementWormSign((int)(80.0 * ws.getMultiplier() * (1.0 - (double)softBoots / 16.0)), player, ws);
            ws.setLastJumpTime(ws.getThisJumpTime());
            ws.setThisJumpTime(0);
        }
    }

    private static int getSoftBootsLevel(Player player) {
        try {
            Registry enchReg = player.level().registryAccess().registryOrThrow(Registries.ENCHANTMENT);
            Holder.Reference holder = enchReg.getHolderOrThrow(Enchantments.FEATHER_FALLING);
            return EnchantmentHelper.getEnchantmentLevel((Holder)holder, (LivingEntity)player);
        }
        catch (Exception e) {
            return 0;
        }
    }

    private static void incrementWormSign(int add, Player player, WormSign ws) {
        int spawnWorm = (Integer)CommonConfigs.SPAWNWORM_WORMSIGN.get();
        if (ws.getWS() < spawnWorm / 2 && ws.getWS() + add >= spawnWorm / 2) {
            WarningSpawnHelper.warningScreenshake(player, 0.5, (SoundEvent)ModSounds.WORM_WARNING_1.get(), ws.getStage(), ws.getWS());
            ws.setStage(1);
            ws.setStageTimer(600);
            ws.setSignTimer();
        } else if ((double)ws.getWS() < (double)spawnWorm * 0.8 && (double)(ws.getWS() + add) >= (double)spawnWorm * 0.8) {
            WarningSpawnHelper.warningScreenshake(player, 0.6, (SoundEvent)ModSounds.WORM_WARNING_2.get(), ws.getStage(), ws.getWS());
            ws.setStage(2);
            ws.setStageTimer(600);
            ws.setSignTimer();
        }
        ws.addWS(add);
    }

    private static void decrementWormSign(int decrement, WormSign ws) {
        int spawnWorm = (Integer)CommonConfigs.SPAWNWORM_WORMSIGN.get();
        if (ws.getStage() == 0) {
            ws.subWS(decrement);
            ws.setStageTimer(0);
        } else if (ws.getStage() == 1) {
            if (ws.getWS() - decrement >= spawnWorm / 2) {
                ws.subWS(decrement);
            } else {
                ws.setWS(spawnWorm / 2);
            }
            ws.decrementStageTimer();
            if (ws.dropStage()) {
                ws.setStage(0);
            }
        } else if (ws.getStage() == 2) {
            if ((double)(ws.getWS() - decrement) >= (double)spawnWorm * 0.8) {
                ws.subWS(decrement);
            } else {
                ws.setWS((int)((double)spawnWorm * 0.8));
            }
            ws.decrementStageTimer();
            if (ws.dropStage()) {
                ws.setStage(1);
            }
        }
    }
}

