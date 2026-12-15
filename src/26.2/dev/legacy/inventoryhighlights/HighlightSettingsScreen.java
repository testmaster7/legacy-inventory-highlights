package dev.legacy.inventoryhighlights;

import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import com.mojang.blaze3d.platform.InputConstants;

import java.awt.Color;

final class HighlightSettingsScreen extends Screen {
    private static final Identifier WHEEL = Identifier.fromNamespaceAndPath(InventoryHighlights.ID, "textures/gui/color_wheel.png");
    private static final int TEXTURE_SIZE = 128;
    private static final int BAR_WIDTH = 10;
    private static final double TURN = Math.PI * 2;
    private enum Drag { NONE, WHEEL, BRIGHTNESS }

    private final Screen parent;
    private final HighlightColors colors = InventoryHighlights.COLORS;
    private final int originalAxe = colors.axe;
    private final int originalShield = colors.shield;
    private final float[] axeHsv = toHsv(originalAxe);
    private final float[] shieldHsv = toHsv(originalShield);
    private ItemStack axeIcon;
    private ItemStack shieldIcon;
    private boolean editingAxe = true;
    private Button axeButton, shieldButton;
    private Drag drag = Drag.NONE;
    private int left, top, panelWidth, panelHeight, radius, cx, cy, barX;

    HighlightSettingsScreen(Screen parent) {
        super(Component.translatable("screen.legacy_inventory_highlights.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        // 26.3 binds item components only after the world registries are available.
        if (minecraft.level != null) {
            axeIcon = new ItemStack(Items.IRON_AXE);
            shieldIcon = new ItemStack(Items.SHIELD);
        }
        radius = Math.clamp(Math.min((height - 88) / 2, (width - 156) / 2), 24, 46);
        int bodyHeight = Math.max(78, radius * 2);
        panelWidth = 144 + radius * 2;
        panelHeight = 34 + bodyHeight + 40;
        left = (width - panelWidth) / 2;
        top = (height - panelHeight) / 2;
        cx = left + 110 + radius;
        cy = top + 34 + bodyHeight / 2;
        barX = cx + radius + 9;
        drag = Drag.NONE;
        axeButton = addRenderableWidget(Button.builder(Component.translatable("screen.legacy_inventory_highlights.axe"),
                button -> select(true)).bounds(left + 36, top + 36, 62, 20).build());
        shieldButton = addRenderableWidget(Button.builder(Component.translatable("item.minecraft.shield"),
                button -> select(false)).bounds(left + 36, top + 62, 62, 20).build());
        select(editingAxe);
        addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> onClose())
                .bounds(left + (panelWidth - 82) / 2, top + panelHeight - 29, 82, 20).build());
    }

    private void select(boolean axe) {
        editingAxe = axe;
        axeButton.active = !axe;
        shieldButton.active = axe;
    }

    private static float[] toHsv(int rgb) {
        return Color.RGBtoHSB(rgb >> 16 & 255, rgb >> 8 & 255, rgb & 255, null);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor context, int mouseX, int mouseY, float delta) {
        context.fill(left, top, left + panelWidth, top + panelHeight, 0xFA201E27);
        context.outline(left, top, panelWidth, panelHeight, 0xFF615A6B);
        context.text(font, title, left + 13, top + 12, 0xFFF7F4FB, false);
        context.fill(left + 12, top + 27, left + panelWidth - 12, top + 28, 0xFF49424F);

        int selectedY = top + (editingAxe ? 38 : 64);
        int selectedColor = editingAxe ? colors.axe : colors.shield;
        context.fill(left + 9, selectedY, left + 11, selectedY + 16, 0xFF000000 | selectedColor);
        drawPreview(context, top + 38, axeIcon, colors.axe);
        drawPreview(context, top + 64, shieldIcon, colors.shield);
        context.text(font, HighlightColors.hex(selectedColor), left + 15, top + 92, 0xFFE4E0E9, false);

        float[] hsv = editingAxe ? axeHsv : shieldHsv;
        int gray = Math.round(hsv[2] * 255);
        int tint = 0xFF000000 | gray * 0x010101;
        context.blit(RenderPipelines.GUI_TEXTURED, WHEEL, cx - radius, cy - radius, 0, 0,
                radius * 2, radius * 2, TEXTURE_SIZE, TEXTURE_SIZE, TEXTURE_SIZE, TEXTURE_SIZE, tint);
        int markerX = cx + (int) Math.round(Math.cos(hsv[0] * TURN) * hsv[1] * radius);
        int markerY = cy + (int) Math.round(Math.sin(hsv[0] * TURN) * hsv[1] * radius);
        context.outline(markerX - 3, markerY - 3, 7, 7, 0xFF17141B);
        context.outline(markerX - 2, markerY - 2, 5, 5, 0xFFFFFFFF);

        int barTop = cy - radius;
        context.fillGradient(barX, barTop, barX + BAR_WIDTH, cy + radius,
                Color.HSBtoRGB(hsv[0], hsv[1], 1), 0xFF000000);
        int barMarker = barTop + Math.round((1 - hsv[2]) * (2 * radius - 1));
        context.fill(barX - 2, barMarker - 1, barX + BAR_WIDTH + 2, barMarker + 2, 0xFF17141B);
        context.fill(barX - 1, barMarker, barX + BAR_WIDTH + 1, barMarker + 1, 0xFFFFFFFF);
        super.extractRenderState(context, mouseX, mouseY, delta);
    }

    private void drawPreview(GuiGraphicsExtractor context, int y, ItemStack icon, int rgb) {
        int x = left + 15;
        context.fill(x, y, x + 16, y + 16, 0xFF888888);
        InventoryHighlights.drawHighlight(context, x, y, rgb);
        if (minecraft.level != null && icon != null) context.item(icon, x, y);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent click, boolean doubled) {
        if (click.button() == InputConstants.MOUSE_BUTTON_LEFT) {
            if (Math.hypot(click.x() - cx, click.y() - cy) <= radius) {
                drag = Drag.WHEEL;
            } else if (click.x() >= barX - 2 && click.x() <= barX + BAR_WIDTH + 2
                    && click.y() >= cy - radius && click.y() < cy + radius) {
                drag = Drag.BRIGHTNESS;
            }
            if (drag != Drag.NONE) {
                updateColor(click.x(), click.y());
                return true;
            }
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent click, double dx, double dy) {
        if (drag == Drag.NONE || click.button() != InputConstants.MOUSE_BUTTON_LEFT) return super.mouseDragged(click, dx, dy);
        updateColor(click.x(), click.y());
        return true;
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent click) {
        if (click.button() == InputConstants.MOUSE_BUTTON_LEFT && drag != Drag.NONE) {
            drag = Drag.NONE;
            return true;
        }
        return super.mouseReleased(click);
    }

    private void updateColor(double x, double y) {
        float[] hsv = editingAxe ? axeHsv : shieldHsv;
        if (drag == Drag.WHEEL) {
            double dx = x - cx, dy = y - cy;
            hsv[0] = (float) ((Math.atan2(dy, dx) / TURN + 1) % 1);
            hsv[1] = (float) Math.min(1, Math.hypot(dx, dy) / radius);
        } else {
            hsv[2] = (float) (1 - Math.clamp((y - cy + radius) / (radius * 2 - 1), 0, 1));
        }
        int rgb = Color.HSBtoRGB(hsv[0], hsv[1], hsv[2]) & 0xFFFFFF;
        if (editingAxe) colors.axe = rgb;
        else colors.shield = rgb;
    }

    @Override
    public void onClose() {
        minecraft.gui.setScreen(minecraft.player == null ? null : parent);
    }

    @Override
    public void removed() {
        if (colors.axe != originalAxe || colors.shield != originalShield) colors.save();
        super.removed();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
