package com.xiaoyue.celestial_equipments.content.library.network;

import com.xiaoyue.celestial_equipments.CelestialEquipments;
import com.xiaoyue.celestial_equipments.content.container.CEForgeTableMenu;
import dev.xkmc.l2serial.network.SerialPacketBase;
import dev.xkmc.l2serial.serialization.SerialClass;
import net.minecraft.client.Minecraft;
import net.minecraft.core.NonNullList;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.network.NetworkEvent;

@SerialClass
public class CEFMenuSyncResponsePayload extends SerialPacketBase {

    @SerialClass.SerialField
    public int containerId;

    @SerialClass.SerialField
    public ItemStack[] items;

    @Deprecated
    public CEFMenuSyncResponsePayload() {
    }

    public CEFMenuSyncResponsePayload(int containerId, NonNullList<ItemStack> items) {
        this.containerId = containerId;
        this.items = items.toArray(new ItemStack[0]);
    }

    @Override
    public void handle(NetworkEvent.Context ctx) {
        ctx.enqueueWork(() -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player != null && mc.player.containerMenu instanceof CEForgeTableMenu menu && menu.containerId == containerId) {
                for (int i = 0; i < items.length && i < menu.slots.size(); i++) {
                    menu.slots.get(i).set(items[i]);
                }
            }
        });
        ctx.setPacketHandled(true);
    }

    public void sendTo(ServerPlayer player) {
        CelestialEquipments.HANDLER.toClientPlayer(this, player);
    }
}
