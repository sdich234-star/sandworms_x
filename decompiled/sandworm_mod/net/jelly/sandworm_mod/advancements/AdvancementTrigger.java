/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  net.minecraft.advancements.critereon.ContextAwarePredicate
 *  net.minecraft.advancements.critereon.EntityPredicate
 *  net.minecraft.advancements.critereon.SimpleCriterionTrigger
 *  net.minecraft.advancements.critereon.SimpleCriterionTrigger$SimpleInstance
 *  net.minecraft.server.level.ServerPlayer
 */
package net.jelly.sandworm_mod.advancements;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;
import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.server.level.ServerPlayer;

public class AdvancementTrigger
extends SimpleCriterionTrigger<AdvancementTrigger.TriggerInstance> {
    public Codec<AdvancementTrigger.TriggerInstance> codec() {
        return AdvancementTrigger.TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, instance -> true);
    }

    public static record TriggerInstance(Optional<ContextAwarePredicate> player) implements SimpleCriterionTrigger.SimpleInstance
    {
        public static final Codec<TriggerInstance> CODEC = RecordCodecBuilder.<AdvancementTrigger.TriggerInstance>create(inst -> inst.group(EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player").forGetter(AdvancementTrigger.TriggerInstance::player)).apply(inst, AdvancementTrigger.TriggerInstance::new));
    }
}

