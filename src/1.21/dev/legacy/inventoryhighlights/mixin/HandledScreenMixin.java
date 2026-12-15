package dev.legacy.inventoryhighlights.mixin;

import dev.legacy.inventoryhighlights.InventoryHighlights;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractContainerScreen.class)
abstract class HandledScreenMixin {
    @Inject(method = "renderSlot", at = @At("HEAD"))
    private void highlightOwnedSlot(GuiGraphics context, Slot slot, CallbackInfo ci) {
        InventoryHighlights.drawPlayerSlot(context, slot);
    }

    // Inventory subclasses give their search fields the first chance to handle typed keys.
    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void openHighlightSettings(int keyCode, int scanCode, int modifiers, CallbackInfoReturnable<Boolean> ci) {
        if (InventoryHighlights.openFromInventory((AbstractContainerScreen<?>) (Object) this, keyCode, scanCode, modifiers)) {
            ci.setReturnValue(true);
        }
    }
}
