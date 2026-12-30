/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.jelly.sandworm_mod.block.thumper;

import net.jelly.sandworm_mod.block.ThumperBlockEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class ThumperModel
extends GeoModel<ThumperBlockEntity> {
    public ResourceLocation getModelResource(ThumperBlockEntity thumperBlockEntity) {
        return ResourceLocation.fromNamespaceAndPath((String)"sandworm_mod", (String)"geo/thumper.geo.json");
    }

    public ResourceLocation getTextureResource(ThumperBlockEntity thumperBlockEntity) {
        return ResourceLocation.fromNamespaceAndPath((String)"minecraft", (String)"textures/block/piston_side.png");
    }

    public ResourceLocation getAnimationResource(ThumperBlockEntity thumperBlockEntity) {
        return ResourceLocation.fromNamespaceAndPath((String)"sandworm_mod", (String)"animations/thumper.animation.json");
    }
}

