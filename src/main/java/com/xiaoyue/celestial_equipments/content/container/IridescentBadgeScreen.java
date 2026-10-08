package com.xiaoyue.celestial_equipments.content.container;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;

public class IridescentBadgeScreen extends AbstractContainerScreen<IridescentBadgeMenu> {

    private static final int BORDER = 0xFF000000;
    private static final int PANEL = 0xFFC6C6C6;
    private static final int HIGHLIGHT = 0xFFFFFFFF;
    private static final int SHADOW = 0xFF555555;
    private static final int SLOT_DARK = 0xFF373737;
    private static final int SLOT_LIGHT = 0xFFFFFFFF;
    private static final int SLOT_FILL = 0xFF8B8B8B;

    public IridescentBadgeScreen(IridescentBadgeMenu menu, Inventory inv, Component title) {
        super(menu, inv, title);
        this.imageWidth = 176;
        this.imageHeight = IridescentBadgeMenu.INV_Y + 58 + 18 + 8;
        this.inventoryLabelY = this.imageHeight - 94;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(guiGraphics);
        renderBg(guiGraphics, partialTick, mouseX, mouseY);
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        renderTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        int x = leftPos;
        int y = topPos;
        int right = x + imageWidth;
        int bottom = y + imageHeight;
        guiGraphics.fill(x - 1, y - 1, right + 1, bottom + 1, BORDER);
        guiGraphics.fill(x, y, right, bottom, HIGHLIGHT);
        guiGraphics.fill(x + 2, y + 2, right - 2, bottom - 2, PANEL);
        guiGraphics.fill(right - 2, y + 2, right, bottom - 2, SHADOW);
        guiGraphics.fill(x + 2, bottom - 2, right - 2, bottom, SHADOW);
        int line = y + IridescentBadgeMenu.INV_Y - 12;
        guiGraphics.fill(x + 7, line, right - 7, line + 1, SHADOW);
        for (Slot slot : menu.slots) {
            drawSlot(guiGraphics, x + slot.x - 1, y + slot.y - 1);
        }
    }

    private static void drawSlot(GuiGraphics guiGraphics, int x, int y) {
        guiGraphics.fill(x, y, x + 18, y + 1, SLOT_DARK);
        guiGraphics.fill(x, y + 1, x + 1, y + 18, SLOT_DARK);
        guiGraphics.fill(x + 1, y + 1, x + 18, y + 18, SLOT_LIGHT);
        guiGraphics.fill(x + 1, y + 1, x + 17, y + 17, SLOT_FILL);
        guiGraphics.fill(x + 17, y, x + 18, y + 1, SLOT_FILL);
        guiGraphics.fill(x, y + 17, x + 1, y + 18, SLOT_FILL);
    }
}
