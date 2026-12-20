package com.blackmoss.thaumaturgetweaks.inventoryscan;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.BundleContents;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class BundleHandler {
    public static List<ItemStack> contents(ItemStack bundle) {
        Objects.requireNonNull(bundle, "bundle");
        if (!bundle.is(Items.BUNDLE)) {
            return List.of();
        }
        BundleContents contents = bundle.get(DataComponents.BUNDLE_CONTENTS);
        if (contents == null) {
            return List.of();
        }
        List<ItemStack> result = new ArrayList<>();
        for (ItemStack stack : contents.items()) {
            if (!stack.isEmpty()) {
                result.add(stack);
            }
        }
        return result;
    }
}
