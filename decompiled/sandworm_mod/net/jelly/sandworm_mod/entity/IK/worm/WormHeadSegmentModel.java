/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.jelly.sandworm_mod.entity.IK.worm;

import net.jelly.sandworm_mod.entity.IK.worm.WormHeadSegment;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class WormHeadSegmentModel
extends GeoModel<WormHeadSegment> {
    public ResourceLocation getModelResource(WormHeadSegment wormHeadSegment) {
        return ResourceLocation.fromNamespaceAndPath((String)"sandworm_mod", (String)"geo/worm_segment_head.geo.json");
    }

    public ResourceLocation getTextureResource(WormHeadSegment wormHeadSegment) {
        return ResourceLocation.fromNamespaceAndPath((String)"sandworm_mod", (String)"textures/entity/worm_head_segment_texture.png");
    }

    public ResourceLocation getAnimationResource(WormHeadSegment wormHeadSegment) {
        return ResourceLocation.fromNamespaceAndPath((String)"sandworm_mod", (String)"animations/no_animation.json");
    }
}

