/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Registry
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityType$Builder
 *  net.minecraft.world.entity.MobCategory
 *  net.neoforged.bus.api.IEventBus
 *  net.neoforged.neoforge.registries.DeferredHolder
 *  net.neoforged.neoforge.registries.DeferredRegister
 */
package net.jelly.sandworm_mod.entity;

import net.jelly.sandworm_mod.entity.IK.worm.WormChainEntity;
import net.jelly.sandworm_mod.entity.IK.worm.WormHeadSegment;
import net.jelly.sandworm_mod.entity.IK.worm.WormSegment;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create((Registry)BuiltInRegistries.ENTITY_TYPE, (String)"sandworm_mod");
    public static final DeferredHolder<EntityType<?>, EntityType<WormSegment>> WORM_SEGMENT = ENTITY_TYPES.register("worm_segment", () -> EntityType.Builder.of(WormSegment::new, (MobCategory)MobCategory.MISC).sized(22.5f, 22.5f).clientTrackingRange(400).build("worm_segment"));
    public static final DeferredHolder<EntityType<?>, EntityType<WormHeadSegment>> WORM_HEAD_SEGMENT = ENTITY_TYPES.register("worm_head_segment", () -> EntityType.Builder.of(WormHeadSegment::new, (MobCategory)MobCategory.MISC).sized(22.5f, 22.5f).clientTrackingRange(400).build("worm_head_segment"));
    public static final DeferredHolder<EntityType<?>, EntityType<WormChainEntity>> WORM_CHAIN = ENTITY_TYPES.register("worm_chain", () -> EntityType.Builder.of(WormChainEntity::new, (MobCategory)MobCategory.MISC).sized(0.5f, 0.5f).build("worm_chain"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}

