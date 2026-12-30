/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.jelly.sandworm_mod.entity.IK.worm;

import net.jelly.sandworm_mod.entity.IK.worm.WormSegment;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class WormSegmentModel
extends GeoModel<WormSegment> {
    public ResourceLocation getModelResource(WormSegment wormSegment) {
        return ResourceLocation.fromNamespaceAndPath((String)"sandworm_mod", (String)"geo/worm_segment.geo.json");
    }

    public ResourceLocation getTextureResource(WormSegment wormSegment) {
        return ResourceLocation.fromNamespaceAndPath((String)"sandworm_mod", (String)"textures/entity/worm_segment_texture.png");
    }

    public ResourceLocation getAnimationResource(WormSegment wormSegment) {
        return ResourceLocation.fromNamespaceAndPath((String)"sandworm_mod", (String)"animations/no_animation.json");
    }
}

