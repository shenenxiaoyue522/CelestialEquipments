package com.xiaoyue.celestial_equipments.events;

import com.xiaoyue.celestial_equipments.content.library.ICelestialEquip;
import com.xiaoyue.celestial_equipments.content.library.Momentum;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

import static com.xiaoyue.celestial_equipments.CelestialEquipments.MODID;

@EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
public class MomentumHud {

    @SubscribeEvent
    public static void render(RenderGuiEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.options.hideGui || mc.player.isSpectator()) {
            return;
        }
        int value = Momentum.get(mc.player);
        boolean holdsSkill = mc.player.getMainHandItem().getItem() instanceof ICelestialEquip gear && gear.momentumCost() > 0;
        if (value <= 0 && !holdsSkill) {
            return;
        }
        int max = Momentum.getMax(mc.player);
        GuiGraphics gui = event.getGuiGraphics();
        int width = 100;
        int x = gui.guiWidth() / 2 - width / 2;
        int y = gui.guiHeight() - 55;
        int filled = Math.round((float) width * value / max);
        gui.fill(x - 1, y - 1, x + width + 1, y + 7, 0x90000000);
        gui.fill(x, y, x + width, y + 6, 0xFF1E1E1E);
        gui.fill(x, y, x + filled, y + 6, value >= max ? 0xFFFFB300 : 0xFFE0B84D);
        for (int i = 1; i < 4; i++) {
            int tick = x + width * i / 4;
            gui.fill(tick, y, tick + 1, y + 6, 0x60000000);
        }
        String text = Component.translatable("hud.celestial_equipments.momentum").getString() + " " + value + "/" + max;
        gui.drawString(mc.font, text, x + width / 2 - mc.font.width(text) / 2, y - 10, 0xFFE0B84D, true);
    }
}
