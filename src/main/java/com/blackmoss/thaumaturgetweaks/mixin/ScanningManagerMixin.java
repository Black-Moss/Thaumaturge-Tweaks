package com.blackmoss.thaumaturgetweaks.mixin;

import com.blackmoss.thaumaturgetweaks.inventoryscan.InventoryItemContents;
import com.leclowndu93150.thaumaturge.api.research.scan.ScannedStack;
import com.leclowndu93150.thaumaturge.api.research.scan.ScanTarget;
import com.leclowndu93150.thaumaturge.api.research.scan.ScanningManager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.ArrayList;
import java.util.List;

@Mixin(ScanningManager.class)
public abstract class ScanningManagerMixin {
    @ModifyVariable(
            method = "scan(Lnet/minecraft/world/entity/player/Player;Lcom/leclowndu93150/thaumaturge/api/research/scan/ScanTarget;)V",
            at = @At("STORE"),
            name = "contents")
    private static List<ItemStack> thaumaturgetweaks$addContainerItemContents(
            List<ItemStack> contents,
            Player player,
            ScanTarget target) {
        if (!(target instanceof ScannedStack(var stack))) {
            return contents;
        }
        List<ItemStack> extra = InventoryItemContents.contents(stack);
        if (extra.isEmpty()) {
            return contents;
        }
        List<ItemStack> combined = contents == null ? new ArrayList<>() : new ArrayList<>(contents);
        combined.addAll(extra);
        return combined;
    }
}
