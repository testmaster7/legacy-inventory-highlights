package dev.legacy.inventoryhighlights;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShieldItem;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.slot.Slot;
import org.lwjgl.glfw.GLFW;

public final class InventoryHighlights implements ClientModInitializer {
    static final String ID = "legacy_inventory_highlights";
    static final HighlightColors COLORS = new HighlightColors();
    private static KeyBinding settingsKey;

    @Override
    public void onInitializeClient() {
        COLORS.load();
        settingsKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.legacy_inventory_highlights.settings", InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_Y, KeyBinding.Category.INVENTORY));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (settingsKey.wasPressed()) {
                if (client.currentScreen == null && client.player != null) {
                    client.setScreen(new HighlightSettingsScreen(null));
                }
            }
        });

    }

    public static boolean openFromInventory(HandledScreen<?> screen, KeyInput input) {
        if (!settingsKey.matchesKey(input) || !screen.getScreenHandler().getCursorStack().isEmpty()) return false;
        if (screen instanceof InventoryScreen inventory) {
            if (!inventory.getScreenHandler().getCraftingInput().isEmpty()) return false;
        } else if (!(screen instanceof CreativeInventoryScreen creative && creative.isInventoryTabSelected())) {
            return false;
        }
        MinecraftClient.getInstance().setScreen(new HighlightSettingsScreen(screen));
        return true;
    }

    public static void drawPlayerSlot(DrawContext context, Slot slot) {
        var player = MinecraftClient.getInstance().player;
        if (player == null || slot.inventory != player.getInventory()) return;
        ItemStack stack = slot.getStack();
        if (stack.isEmpty()) return;
        if (stack.getItem() instanceof AxeItem || stack.isIn(ItemTags.AXES)) {
            drawHighlight(context, slot.x, slot.y, COLORS.axe);
        } else if (stack.getItem() instanceof ShieldItem) {
            drawHighlight(context, slot.x, slot.y, COLORS.shield);
        }
    }

    static void drawHighlight(DrawContext context, int x, int y, int rgb) {
        context.fill(x, y, x + 16, y + 16, 0x52000000 | rgb);
        context.drawStrokedRectangle(x, y, 16, 16, 0xE0000000 | rgb);
    }
}
