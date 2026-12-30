/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.component.CustomData
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  net.neoforged.bus.api.SubscribeEvent
 *  net.neoforged.fml.common.EventBusSubscriber
 *  net.neoforged.neoforge.common.brewing.IBrewingRecipe
 *  net.neoforged.neoforge.event.RegisterCommandsEvent
 *  net.neoforged.neoforge.event.brewing.PlayerBrewedPotionEvent
 *  net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent
 *  net.neoforged.neoforge.event.level.ExplosionEvent$Detonate
 */
package net.jelly.sandworm_mod.event;

import java.util.List;
import net.jelly.sandworm_mod.advancements.AdvancementTrigger;
import net.jelly.sandworm_mod.advancements.AdvancementTriggerRegistry;
import net.jelly.sandworm_mod.brewing.WormToothBrewing;
import net.jelly.sandworm_mod.config.CommonConfigs;
import net.jelly.sandworm_mod.entity.IK.worm.WormChainEntity;
import net.jelly.sandworm_mod.entity.IK.worm.WormHeadSegment;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.brewing.IBrewingRecipe;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.brewing.PlayerBrewedPotionEvent;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;
import net.neoforged.neoforge.event.level.ExplosionEvent;

@EventBusSubscriber(modid="sandworm_mod")
public class ForgeEventHandler {
    @SubscribeEvent
    public static void RegisterModCommands(RegisterCommandsEvent event) {
    }

    @SubscribeEvent
    public static void registerBrewingRecipes(RegisterBrewingRecipesEvent event) {
        event.getBuilder().addRecipe((IBrewingRecipe)new WormToothBrewing());
    }

    @SubscribeEvent
    public static void onExplosion(ExplosionEvent.Detonate event) {
        if (event.getLevel().isClientSide()) {
            return;
        }
        Vec3 pos = event.getExplosion().center();
        List<WormHeadSegment> hitHeads = event.getLevel().getEntitiesOfClass(WormHeadSegment.class, new AABB(pos.x + 5.0, pos.y + 5.0, pos.z + 5.0, pos.x - 5.0, pos.y - 5.0, pos.z - 5.0));
        if (!hitHeads.isEmpty()) {
            hitHeads.forEach(head -> {
                LivingEntity sourcePlayer;
                WormChainEntity wormChain = head.getOwner();
                if (wormChain != null) {
                    wormChain.blastHit();
                }
                if ((sourcePlayer = event.getExplosion().getIndirectSourceEntity()) == null) {
                    Vec3 explosionPos = event.getExplosion().center();
                    sourcePlayer = event.getLevel().getNearestPlayer(explosionPos.x, explosionPos.y, explosionPos.z, 100.0, true);
                }
                if (sourcePlayer instanceof Player) {
                    ((AdvancementTrigger)((Object)((Object)AdvancementTriggerRegistry.FIRST_BLAST.get()))).trigger((ServerPlayer)sourcePlayer);
                    if (wormChain != null && wormChain.explodedTimes >= (Integer)CommonConfigs.HEALTH.get()) {
                        ((AdvancementTrigger)((Object)((Object)AdvancementTriggerRegistry.SANDWORM_FLEE.get()))).trigger((ServerPlayer)sourcePlayer);
                    }
                }
            });
        }
    }

    @SubscribeEvent
    public static void brewPotion(PlayerBrewedPotionEvent event) {
        if (event.getEntity().level().isClientSide()) {
            return;
        }
        CustomData customData = (CustomData)event.getStack().get(DataComponents.CUSTOM_DATA);
        if (customData != null && customData.contains("duneElixir")) {
            ((AdvancementTrigger)((Object)AdvancementTriggerRegistry.DUNE_ELIXIR.get())).trigger((ServerPlayer)event.getEntity());
        }
    }
}

