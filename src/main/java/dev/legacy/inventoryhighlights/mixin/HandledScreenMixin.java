package dev.legacy.inventoryhighlights.mixin;

import dev.legacy.inventoryhighlights.InventoryHighlights;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractContainerScreen.class)
abstract class HandledScreenMixin {
    @Inject(method = "extractSlot", at = @At("HEAD"))
    private void highlightOwnedSlot(GuiGraphicsExtractor context, Slot slot, int mouseX, int mouseY, CallbackInfo ci) {
        InventoryHighlights.drawPlayerSlot(context, slot);
    }

    // Inventory subclasses give their search fields the first chance to handle typed keys.
    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void openHighlightSettings(KeyEvent input, CallbackInfoReturnable<Boolean> ci) {
        if (InventoryHighlights.openFromInventory((AbstractContainerScreen<?>) (Object) this, input)) {
            ci.setReturnValue(true);
        }
    }
}
