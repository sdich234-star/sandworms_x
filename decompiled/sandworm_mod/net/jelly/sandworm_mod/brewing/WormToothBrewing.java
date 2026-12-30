/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ChatFormatting
 *  net.minecraft.core.component.DataComponentType
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.alchemy.PotionContents
 *  net.minecraft.world.item.component.CustomData
 *  net.neoforged.neoforge.common.brewing.IBrewingRecipe
 */
package net.jelly.sandworm_mod.brewing;

import java.util.ArrayList;
import java.util.Optional;
import net.jelly.sandworm_mod.item.ModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.CustomData;
import net.neoforged.neoforge.common.brewing.IBrewingRecipe;

public class WormToothBrewing
implements IBrewingRecipe {
    public boolean isInput(ItemStack input) {
        PotionContents contents = (PotionContents)input.get(DataComponents.POTION_CONTENTS);
        if (contents == null) {
            return false;
        }
        CustomData customData = (CustomData)input.get(DataComponents.CUSTOM_DATA);
        boolean isDuneElixir = customData != null && customData.contains("duneElixir");
        return contents.potion().isPresent() || !contents.customEffects().isEmpty() || isDuneElixir;
    }

    public boolean isIngredient(ItemStack ingredient) {
        return ingredient.is((Item)ModItems.WORM_TOOTH.get());
    }

    public ItemStack getOutput(ItemStack input, ItemStack ingredient) {
        PotionContents contents = (PotionContents)input.get(DataComponents.POTION_CONTENTS);
        if (contents == null) {
            return input.copy();
        }
        ArrayList newEffects = new ArrayList();
        contents.getAllEffects().forEach(effect -> newEffects.add(new MobEffectInstance(effect.getEffect(), effect.getDuration(), effect.getAmplifier() + 1, effect.isAmbient(), effect.isVisible(), effect.showIcon())));
        if (newEffects.isEmpty()) {
            return input.copy();
        }
        ItemStack result = input.copy();
        PotionContents newContents = new PotionContents(Optional.empty(), contents.customColor(), newEffects);
        result.set(DataComponents.POTION_CONTENTS, (Object)newContents);
        CustomData.update((DataComponentType)DataComponents.CUSTOM_DATA, (ItemStack)result, tag -> tag.putBoolean("duneElixir", true));
        result.set(DataComponents.CUSTOM_NAME, (Object)result.getHoverName().copy().withStyle(style -> style.withItalic(Boolean.valueOf(false)).withColor(ChatFormatting.YELLOW)));
        return result;
    }
}

