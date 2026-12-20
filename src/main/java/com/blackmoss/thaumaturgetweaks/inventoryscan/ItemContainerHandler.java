package com.blackmoss.thaumaturgetweaks.inventoryscan;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;

import java.util.List;
import java.util.Objects;

public final class ItemContainerHandler {
    public static List<ItemStack> contents(ItemStack stack) {
        Objects.requireNonNull(stack, "stack");
        if (!(stack.getItem() instanceof BlockItem)) {
            return List.of();
        }
        ItemContainerContents contents = stack.get(DataComponents.CONTAINER);
        if (contents == null) {
            return List.of();
        }
        return contents.nonEmptyItemCopyStream().toList();
    }
}
