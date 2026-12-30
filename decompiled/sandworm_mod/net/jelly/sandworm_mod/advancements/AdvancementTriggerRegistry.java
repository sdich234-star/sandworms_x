/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.advancements.CriterionTrigger
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.resources.ResourceKey
 *  net.neoforged.bus.api.IEventBus
 *  net.neoforged.neoforge.registries.DeferredHolder
 *  net.neoforged.neoforge.registries.DeferredRegister
 */
package net.jelly.sandworm_mod.advancements;

import net.jelly.sandworm_mod.advancements.AdvancementTrigger;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class AdvancementTriggerRegistry {
    public static final DeferredRegister<CriterionTrigger<?>> TRIGGERS = DeferredRegister.create((ResourceKey)Registries.TRIGGER_TYPE, (String)"sandworm_mod");
    public static final DeferredHolder<CriterionTrigger<?>, AdvancementTrigger> THUMPER = TRIGGERS.register("thumper", AdvancementTrigger::new);
    public static final DeferredHolder<CriterionTrigger<?>, AdvancementTrigger> SHAI_HULUD = TRIGGERS.register("shai_hulud", AdvancementTrigger::new);
    public static final DeferredHolder<CriterionTrigger<?>, AdvancementTrigger> FIRST_BLAST = TRIGGERS.register("first_blast", AdvancementTrigger::new);
    public static final DeferredHolder<CriterionTrigger<?>, AdvancementTrigger> SANDWORM_FLEE = TRIGGERS.register("sandworm_flee", AdvancementTrigger::new);
    public static final DeferredHolder<CriterionTrigger<?>, AdvancementTrigger> DUNE_ELIXIR = TRIGGERS.register("dune_elixir", AdvancementTrigger::new);

    public static void register(IEventBus eventBus) {
        TRIGGERS.register(eventBus);
    }
}

