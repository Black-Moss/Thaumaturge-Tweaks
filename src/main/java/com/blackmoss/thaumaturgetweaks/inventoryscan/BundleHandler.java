package com.blackmoss.thaumaturgetweaks.inventoryscan;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.BundleContents;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class BundleHandler {
    private static final int MAX_DEPTH = 4;

    private BundleHandler() {}

    public static List<ItemStack> contents(ItemStack bundle) {
        Objects.requireNonNull(bundle, "bundle");
        if (!bundle.is(Items.BUNDLE)) {
            return List.of();
        }
        List<ItemStack> result = new ArrayList<>();
        collect(bundle, result, 0);
        return result;
    }

    private static void collect(ItemStack bundle, List<ItemStack> result, int depth) {
        BundleContents contents = bundle.get(DataComponents.BUNDLE_CONTENTS);
        if (contents == null) {
            return;
        }
        for (ItemStack stack : contents.items()) {
            if (stack.isEmpty()) {
                continue;
            }
            if (stack.is(Items.BUNDLE) && depth < MAX_DEPTH) {
                collect(stack, result, depth + 1);
            }
            result.add(stack);
        }
    }
}
