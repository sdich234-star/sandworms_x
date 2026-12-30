/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  software.bernie.geckolib.model.GeoModel
 *  software.bernie.geckolib.renderer.GeoItemRenderer
 */
package net.jelly.sandworm_mod.item;

import net.jelly.sandworm_mod.item.ThumperItem;
import net.jelly.sandworm_mod.item.ThumperItemModel;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class ThumperItemRenderer
extends GeoItemRenderer<ThumperItem> {
    public ThumperItemRenderer() {
        super((GeoModel)new ThumperItemModel());
    }
}

