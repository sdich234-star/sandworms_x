/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  net.minecraft.client.renderer.blockentity.BlockEntityRenderers
 *  net.minecraft.client.renderer.entity.EntityRenderers
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.neoforged.api.distmarker.Dist
 *  net.neoforged.bus.api.IEventBus
 *  net.neoforged.bus.api.SubscribeEvent
 *  net.neoforged.fml.ModContainer
 *  net.neoforged.fml.common.EventBusSubscriber
 *  net.neoforged.fml.common.Mod
 *  net.neoforged.fml.config.IConfigSpec
 *  net.neoforged.fml.config.ModConfig$Type
 *  net.neoforged.fml.event.lifecycle.FMLClientSetupEvent
 *  org.slf4j.Logger
 */
package net.jelly.sandworm_mod;

import com.mojang.logging.LogUtils;
import net.jelly.sandworm_mod.advancements.AdvancementTriggerRegistry;
import net.jelly.sandworm_mod.block.ModBlockEntities;
import net.jelly.sandworm_mod.block.ModBlocks;
import net.jelly.sandworm_mod.block.thumper.ThumperRenderer;
import net.jelly.sandworm_mod.capabilities.wormsign.ModAttachments;
import net.jelly.sandworm_mod.config.CommonConfigs;
import net.jelly.sandworm_mod.entity.IK.KinematicChainRenderer;
import net.jelly.sandworm_mod.entity.IK.worm.WormHeadSegmentRenderer;
import net.jelly.sandworm_mod.entity.IK.worm.WormSegmentRenderer;
import net.jelly.sandworm_mod.entity.ModEntities;
import net.jelly.sandworm_mod.item.ModItems;
import net.jelly.sandworm_mod.registry.client.ParticleRegistry;
import net.jelly.sandworm_mod.registry.common.WorldEventRegistry;
import net.jelly.sandworm_mod.sound.ModSounds;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.IConfigSpec;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import org.slf4j.Logger;

@Mod(value="sandworm_mod")
public class SandwormMod {
    public static final String MODID = "sandworm_mod";
    private static final Logger LOGGER = LogUtils.getLogger();

    public SandwormMod(IEventBus modEventBus, ModContainer modContainer) {
        AdvancementTriggerRegistry.register(modEventBus);
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModEntities.register(modEventBus);
        ModSounds.register(modEventBus);
        ParticleRegistry.register(modEventBus);
        ModAttachments.register(modEventBus);
        WorldEventRegistry.register(modEventBus);
        modContainer.registerConfig(ModConfig.Type.COMMON, (IConfigSpec)CommonConfigs.SPEC, "sandwormmod-common.toml");
    }

    @EventBusSubscriber(modid="sandworm_mod", value={Dist.CLIENT})
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            EntityRenderers.register((EntityType)((EntityType)ModEntities.WORM_SEGMENT.get()), WormSegmentRenderer::new);
            EntityRenderers.register((EntityType)((EntityType)ModEntities.WORM_HEAD_SEGMENT.get()), WormHeadSegmentRenderer::new);
            EntityRenderers.register((EntityType)((EntityType)ModEntities.WORM_CHAIN.get()), KinematicChainRenderer::new);
            BlockEntityRenderers.register((BlockEntityType)((BlockEntityType)ModBlockEntities.THUMPER_ENTITY.get()), ThumperRenderer::new);
        }
    }
}

