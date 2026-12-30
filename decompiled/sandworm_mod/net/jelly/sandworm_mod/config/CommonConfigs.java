/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.neoforged.neoforge.common.ModConfigSpec
 *  net.neoforged.neoforge.common.ModConfigSpec$Builder
 *  net.neoforged.neoforge.common.ModConfigSpec$DoubleValue
 *  net.neoforged.neoforge.common.ModConfigSpec$IntValue
 */
package net.jelly.sandworm_mod.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class CommonConfigs {
    public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.IntValue SPAWNWORM_WORMSIGN;
    public static final ModConfigSpec.IntValue HEALTH;
    public static final ModConfigSpec.IntValue RESPAWN_DURATION;
    public static final ModConfigSpec.IntValue DESPAWN_TIMER;
    public static final ModConfigSpec.DoubleValue DAMAGE_SCALE;
    public static final ModConfigSpec.DoubleValue HEAD_MULTIPLIER;

    static {
        BUILDER.push("Desert Behemoths: Sandworms! Config");
        SPAWNWORM_WORMSIGN = BUILDER.comment("Value at which sandworm will spawn. Higher values mean the worm will take longer to spawn. Default 4000.").defineInRange("Max Wormsign", 4000, 1000, 100000);
        RESPAWN_DURATION = BUILDER.comment("Seconds after leaving a worm's range until another one can spawn. Default 120.").defineInRange("Respawn Duration", 120, 10, 216000);
        DESPAWN_TIMER = BUILDER.comment("Time til despawn in seconds when not targeting a survival player. Default 3 minutes.").defineInRange("Despawn Duration", 180, 30, 216000);
        HEALTH = BUILDER.comment("Number of explosions the worm's head can handle before dropping a tooth and running away. Default 3").defineInRange("Health", 3, 1, 100);
        DAMAGE_SCALE = BUILDER.comment("Value the damage dealt by the worm is scaled by. Default 1.0.").defineInRange("Damage Multiplier", 1.0, 0.01, 100.0);
        HEAD_MULTIPLIER = BUILDER.comment("Multiplier for damage dealt by the head of the worm compared to a body segment. Default 2.0 (head deals double damage).").defineInRange("Head Multiplier", 2.0, 0.01, 100.0);
        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}

