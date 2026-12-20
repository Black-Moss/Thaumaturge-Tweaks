package com.blackmoss.thaumaturgetweaks.inventoryscan;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.BundleContents;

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
        return contents.itemCopyStream()
                .filter(stack -> !stack.isEmpty())
                .toList();
    }
}
