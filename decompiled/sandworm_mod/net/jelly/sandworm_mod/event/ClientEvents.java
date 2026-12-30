/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.architectury.registry.ReloadListenerRegistry
 *  mod.chloeprime.aaaparticles.client.loader.EffekAssetLoader
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.packs.PackType
 *  net.minecraft.server.packs.resources.PreparableReloadListener
 *  net.neoforged.api.distmarker.Dist
 *  net.neoforged.bus.api.SubscribeEvent
 *  net.neoforged.fml.common.EventBusSubscriber
 *  net.neoforged.fml.common.EventBusSubscriber$Bus
 *  net.neoforged.fml.event.lifecycle.FMLClientSetupEvent
 *  net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent
 *  team.lodestar.lodestone.registry.client.LodestoneWorldEventRenderers
 *  team.lodestar.lodestone.systems.postprocess.PostProcessHandler
 *  team.lodestar.lodestone.systems.postprocess.PostProcessor
 *  team.lodestar.lodestone.systems.worldevent.WorldEventRenderer
 *  team.lodestar.lodestone.systems.worldevent.WorldEventType
 */
package net.jelly.sandworm_mod.event;

import dev.architectury.registry.ReloadListenerRegistry;
import mod.chloeprime.aaaparticles.client.loader.EffekAssetLoader;
import net.jelly.sandworm_mod.registry.client.ParticleRegistry;
import net.jelly.sandworm_mod.registry.common.WorldEventRegistry;
import net.jelly.sandworm_mod.vfx.SonicBoomPostProcessor;
import net.jelly.sandworm_mod.worldevents.WormBreachRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import team.lodestar.lodestone.registry.client.LodestoneWorldEventRenderers;
import team.lodestar.lodestone.systems.postprocess.PostProcessHandler;
import team.lodestar.lodestone.systems.postprocess.PostProcessor;
import team.lodestar.lodestone.systems.worldevent.WorldEventRenderer;
import team.lodestar.lodestone.systems.worldevent.WorldEventType;

public class ClientEvents {

    @EventBusSubscriber(modid="sandworm_mod", value={Dist.CLIENT}, bus=EventBusSubscriber.Bus.MOD)
    public static class ModClientEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            PostProcessHandler.addInstance((PostProcessor)SonicBoomPostProcessor.INSTANCE);
            ReloadListenerRegistry.register((PackType)PackType.CLIENT_RESOURCES, (PreparableReloadListener)new EffekAssetLoader(), (ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"sandworm_mod", (String)"effeks"));
        }

        @SubscribeEvent
        public static void registerParticleFactory(RegisterParticleProvidersEvent event) {
            ParticleRegistry.registerParticleFactory(event);
        }

        @SubscribeEvent
        public static void registerRenderers(FMLClientSetupEvent event) {
            LodestoneWorldEventRenderers.registerRenderer((WorldEventType)((WorldEventType)WorldEventRegistry.WORM_BREACH.get()), (WorldEventRenderer)new WormBreachRenderer());
        }
    }
}

