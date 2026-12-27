package com.xiaoyue.celestial_equipments.content.library.client;

import com.xiaoyue.celestial_equipments.content.items.equipments.misc.QingmingSwordCase;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public record QingmingSwordTooltip(QingmingSwordCase.SwordTooltip tooltip) implements ClientTooltipComponent {

    private static final ResourceLocation TEXTURE = new ResourceLocation("textures/gui/container/bundle.png");

    @Override
    public int getHeight() {
        return 26;
    }

    @Override
    public int getWidth(Font font) {
        return tooltip.swords().size() * 18 + 2;
    }

    @Override
    public void renderImage(Font font, int x, int y, GuiGraphics gui) {
        int width = getWidth(font);
        gui.fill(x, y, x + width, y + 22, 0xFF183B42);
        for (int i = 0; i < tooltip.swords().size(); i++) {
            int left = x + 1 + i * 18;
            gui.blit(TEXTURE, left, y + 1, 0, 0, 18, 20, 128, 128);
            ItemStack sword = tooltip.swords().get(i);
            if (sword.isEmpty()) continue;
            gui.renderItem(sword, left + 1, y + 2, i);
            gui.renderItemDecorations(font, sword, left + 1, y + 2);
            if (i == 0) AbstractContainerScreen.renderSlotHighlight(gui, left + 1, y + 2, 0);
        }
    }
}
