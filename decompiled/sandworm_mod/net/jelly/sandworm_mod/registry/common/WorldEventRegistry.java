/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.neoforged.bus.api.IEventBus
 *  net.neoforged.neoforge.registries.DeferredHolder
 *  net.neoforged.neoforge.registries.DeferredRegister
 *  team.lodestar.lodestone.registry.common.LodestoneWorldEventTypes
 *  team.lodestar.lodestone.systems.worldevent.WorldEventType
 */
package net.jelly.sandworm_mod.registry.common;

import net.jelly.sandworm_mod.worldevents.WormBreachWorldEvent;
import net.jelly.sandworm_mod.worldevents.WormRippleWorldEvent;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import team.lodestar.lodestone.registry.common.LodestoneWorldEventTypes;
import team.lodestar.lodestone.systems.worldevent.WorldEventType;

public class WorldEventRegistry {
    public static final DeferredRegister<WorldEventType> WORLD_EVENT_TYPES = LodestoneWorldEventTypes.createRegistry((String)"sandworm_mod");
    public static final DeferredHolder<WorldEventType, WorldEventType> WORM_BREACH = WORLD_EVENT_TYPES.register("worm_breach", () -> new WorldEventType(ResourceLocation.fromNamespaceAndPath((String)"sandworm_mod", (String)"worm_breach"), WormBreachWorldEvent::new, true));
    public static final DeferredHolder<WorldEventType, WorldEventType> WORM_RIPPLE = WORLD_EVENT_TYPES.register("worm_ripple", () -> new WorldEventType(ResourceLocation.fromNamespaceAndPath((String)"sandworm_mod", (String)"worm_ripple"), WormRippleWorldEvent::new));

    public static void register(IEventBus eventBus) {
        WORLD_EVENT_TYPES.register(eventBus);
    }
}

