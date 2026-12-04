package dev.legacy.inventoryhighlights.mixin;

import dev.legacy.inventoryhighlights.InventoryHighlights;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(HandledScreen.class)
abstract class HandledScreenMixin {
    @Inject(method = "drawSlot", at = @At("HEAD"))
    private void highlightOwnedSlot(DrawContext context, Slot slot, int mouseX, int mouseY, CallbackInfo ci) {
        InventoryHighlights.drawPlayerSlot(context, slot);
    }

    // Inventory subclasses give their search fields the first chance to handle typed keys.
    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void openHighlightSettings(KeyInput input, CallbackInfoReturnable<Boolean> ci) {
        if (InventoryHighlights.openFromInventory((HandledScreen<?>) (Object) this, input)) {
            ci.setReturnValue(true);
        }
    }
}
