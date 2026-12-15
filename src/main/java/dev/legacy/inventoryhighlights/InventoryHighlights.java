package dev.legacy.inventoryhighlights;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.KeyMapping;
import com.mojang.blaze3d.platform.InputConstants;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.inventory.Slot;
import com.mojang.blaze3d.platform.InputConstants;

public final class InventoryHighlights implements ClientModInitializer {
    static final String ID = "legacy_inventory_highlights";
    static final HighlightColors COLORS = new HighlightColors();
    private static KeyMapping settingsKey;

    @Override
    public void onInitializeClient() {
        COLORS.load();
        settingsKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.legacy_inventory_highlights.settings", InputConstants.Type.KEYBOARD,
                InputConstants.KEY_Y, KeyMapping.Category.INVENTORY));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (settingsKey.consumeClick()) {
                if (client.gui.screen() == null && client.player != null) {
                    client.gui.setScreen(new HighlightSettingsScreen(null));
                }
            }
        });

    }

    public static boolean openFromInventory(AbstractContainerScreen<?> screen, KeyEvent input) {
        if (!settingsKey.matches(input) || !screen.getMenu().getCarried().isEmpty()) return false;
        if (screen instanceof InventoryScreen inventory) {
            if (!inventory.getMenu().getCraftSlots().isEmpty()) return false;
        } else if (!(screen instanceof CreativeModeInventoryScreen creative && creative.isInventoryOpen())) {
            return false;
        }
        Minecraft.getInstance().gui.setScreen(new HighlightSettingsScreen(screen));
        return true;
    }

    public static void drawPlayerSlot(GuiGraphicsExtractor context, Slot slot) {
        var player = Minecraft.getInstance().player;
        if (player == null || slot.container != player.getInventory()) return;
        ItemStack stack = slot.getItem();
        if (stack.isEmpty()) return;
        if (stack.is(ItemTags.AXES)) {
            drawHighlight(context, slot.x, slot.y, COLORS.axe);
        } else if (stack.getItem() instanceof ShieldItem) {
            drawHighlight(context, slot.x, slot.y, COLORS.shield);
        }
    }

    static void drawHighlight(GuiGraphicsExtractor context, int x, int y, int rgb) {
        context.fill(x, y, x + 16, y + 16, 0x52000000 | rgb);
        context.outline(x, y, 16, 16, 0xE0000000 | rgb);
    }
}
