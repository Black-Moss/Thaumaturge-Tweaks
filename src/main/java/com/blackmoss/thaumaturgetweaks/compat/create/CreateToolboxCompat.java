package com.blackmoss.thaumaturgetweaks.compat.create;

import com.simibubi.create.AllDataComponents;
import com.simibubi.create.content.equipment.toolbox.ToolboxInventory;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public final class CreateToolboxCompat {
    public static List<ItemStack> contents(ItemStack stack) {
        ToolboxInventory inventory = stack.get(AllDataComponents.TOOLBOX_INVENTORY);
        if (inventory == null) {
            return List.of();
        }
        List<ItemStack> result = new ArrayList<>();
        for (int slot = 0; slot < inventory.getSlots(); slot++) {
            ItemStack item = inventory.getStackInSlot(slot);
            if (!item.isEmpty()) {
                result.add(item);
            }
        }
        return result;
    }
}
