package com.blackmoss.thaumaturgetweaks.inventoryscan;

import com.blackmoss.thaumaturgetweaks.compat.create.CreateToolboxCompat;
import com.blackmoss.thaumaturgetweaks.config.ThaumaturgeTweaksServerConfig;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.ModList;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class InventoryItemContents {
    public static List<ItemStack> contents(ItemStack container) {
        Objects.requireNonNull(container, "container");
        List<ItemStack> result = new ArrayList<>();
        collect(container, result, 0);
        return result;
    }

    private static void collect(ItemStack container, List<ItemStack> result, int depth) {
        for (ItemStack stack : directContents(container)) {
            if (stack.isEmpty()) {
                continue;
            }
            if (depth < ThaumaturgeTweaksServerConfig.INVENTORY_SCAN_DEPTH.getAsInt() && !directContents(stack).isEmpty()) {
                collect(stack, result, depth + 1);
            }
            result.add(stack);
        }
    }

    private static List<ItemStack> directContents(ItemStack stack) {
        List<ItemStack> inner = ItemContainerHandler.contents(stack);
        if (!inner.isEmpty()) {
            return inner;
        }
        inner = BundleHandler.contents(stack);
        if (!inner.isEmpty()) {
            return inner;
        }
        if (ModList.get().isLoaded("create")) {
            inner = CreateToolboxCompat.contents(stack);
            if (!inner.isEmpty()) {
                return inner;
            }
        }
        return List.of();
    }
}
