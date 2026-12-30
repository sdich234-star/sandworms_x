/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.core.Registry
 *  net.minecraft.core.particles.ParticleType
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.neoforged.bus.api.IEventBus
 *  net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent
 *  net.neoforged.neoforge.registries.DeferredHolder
 *  net.neoforged.neoforge.registries.DeferredRegister
 *  team.lodestar.lodestone.systems.particle.world.type.LodestoneWorldParticleType
 *  team.lodestar.lodestone.systems.particle.world.type.LodestoneWorldParticleType$Factory
 */
package net.jelly.sandworm_mod.registry.client;

import net.minecraft.client.Minecraft;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import team.lodestar.lodestone.systems.particle.world.type.LodestoneWorldParticleType;

public class ParticleRegistry {
    public static DeferredRegister<ParticleType<?>> PARTICLES = DeferredRegister.create((Registry)BuiltInRegistries.PARTICLE_TYPE, (String)"sandworm_mod");
    public static DeferredHolder<ParticleType<?>, LodestoneWorldParticleType> CRINGE_PARTICLE = PARTICLES.register("cringe", LodestoneWorldParticleType::new);

    public static void register(IEventBus eventBus) {
        PARTICLES.register(eventBus);
    }

    public static void registerParticleFactory(RegisterParticleProvidersEvent event) {
        Minecraft.getInstance().particleEngine.register((ParticleType)CRINGE_PARTICLE.get(), LodestoneWorldParticleType.Factory::new);
    }
}

