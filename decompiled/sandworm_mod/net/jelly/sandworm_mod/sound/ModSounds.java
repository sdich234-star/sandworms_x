/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Registry
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.sounds.SoundEvent
 *  net.neoforged.bus.api.IEventBus
 *  net.neoforged.neoforge.registries.DeferredHolder
 *  net.neoforged.neoforge.registries.DeferredRegister
 */
package net.jelly.sandworm_mod.sound;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create((Registry)BuiltInRegistries.SOUND_EVENT, (String)"sandworm_mod");
    public static final DeferredHolder<SoundEvent, SoundEvent> WORM_WARNING_1 = ModSounds.registerSoundEvents("worm_warning_1");
    public static final DeferredHolder<SoundEvent, SoundEvent> WORM_WARNING_2 = ModSounds.registerSoundEvents("worm_warning_2");
    public static final DeferredHolder<SoundEvent, SoundEvent> WORM_SPAWN = ModSounds.registerSoundEvents("worm_spawn");
    public static final DeferredHolder<SoundEvent, SoundEvent> WORM_BREACH = ModSounds.registerSoundEvents("worm_breach");
    public static final DeferredHolder<SoundEvent, SoundEvent> WORM_LAND = ModSounds.registerSoundEvents("worm_land");
    public static final DeferredHolder<SoundEvent, SoundEvent> WORM_BURROW = ModSounds.registerSoundEvents("worm_burrow");
    public static final DeferredHolder<SoundEvent, SoundEvent> WORM_ROAR = ModSounds.registerSoundEvents("worm_roar");
    public static final DeferredHolder<SoundEvent, SoundEvent> THUMPER = ModSounds.registerSoundEvents("thumper");

    private static DeferredHolder<SoundEvent, SoundEvent> registerSoundEvents(String name) {
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"sandworm_mod", (String)name)));
    }

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}

