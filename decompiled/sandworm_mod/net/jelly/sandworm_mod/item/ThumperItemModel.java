/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.jelly.sandworm_mod.item;

import net.jelly.sandworm_mod.item.ThumperItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class ThumperItemModel
extends GeoModel<ThumperItem> {
    public ResourceLocation getModelResource(ThumperItem thumperItem) {
        return ResourceLocation.fromNamespaceAndPath((String)"sandworm_mod", (String)"geo/thumper.geo.json");
    }

    public ResourceLocation getTextureResource(ThumperItem thumperItem) {
        return ResourceLocation.fromNamespaceAndPath((String)"minecraft", (String)"textures/block/piston_side.png");
    }

    public ResourceLocation getAnimationResource(ThumperItem thumperItem) {
        return ResourceLocation.fromNamespaceAndPath((String)"sandworm_mod", (String)"animations/thumper.animation.json");
    }
}

