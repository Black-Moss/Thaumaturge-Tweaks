package com.blackmoss.thaumaturgetweaks.mixin.client;

import com.blackmoss.thaumaturgetweaks.inventoryscan.InventoryItemContents;
import com.leclowndu93150.thaumaturge.api.research.scan.ScannedStack;
import com.leclowndu93150.thaumaturge.api.research.scan.ScanTarget;
import com.leclowndu93150.thaumaturge.api.research.scan.ScanningManager;
import com.leclowndu93150.thaumaturge.client.item.InventoryScanHandler;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import javax.annotation.Nullable;

@Mixin(InventoryScanHandler.class)
public abstract class InventoryScanHandlerMixin {
    @Redirect(
            method = "onClientTick(Lnet/neoforged/neoforge/client/event/ClientTickEvent$Post;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/leclowndu93150/thaumaturge/api/research/scan/ScanningManager;isStillScannable(Lnet/minecraft/world/entity/player/Player;Lcom/leclowndu93150/thaumaturge/api/research/scan/ScanTarget;)Z"))
    private static boolean thaumaturgetweaks$allowContainerItemContentsScan(Player player, @Nullable ScanTarget target) {
        if (target != null && ScanningManager.isStillScannable(player, target)) {
            return true;
        }
        if (!(target instanceof ScannedStack(var stack))) {
            return false;
        }
        for (ItemStack content : InventoryItemContents.contents(stack)) {
            if (ScanningManager.isStillScannable(player, ScanTarget.stack(content))) {
                return true;
            }
        }
        return false;
    }
}
