/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Holder
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.entity.Entity
 */
package net.jelly.sandworm_mod.helper;

import net.jelly.sandworm_mod.registry.common.TagRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;

public class BiomeHelper {
    public static boolean isDesertBiome(ServerLevel level, BlockPos blockPos) {
        Holder thisBiome = level.getBiomeManager().getBiome(blockPos);
        return thisBiome.is(TagRegistry.SANDWORM_SPAWNABLE);
    }

    public static boolean isDesertBiome(Entity entity) {
        return BiomeHelper.isDesertBiome(entity.getServer().getLevel(entity.level().dimension()), entity.blockPosition());
    }
}

