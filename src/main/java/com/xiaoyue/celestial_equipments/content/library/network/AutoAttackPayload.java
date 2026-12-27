package com.xiaoyue.celestial_equipments.content.library.network;

import com.xiaoyue.celestial_equipments.content.items.curios.TalosBracer;
import dev.xkmc.l2serial.network.SerialPacketBase;
import dev.xkmc.l2serial.serialization.SerialClass;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

@SerialClass
public class AutoAttackPayload extends SerialPacketBase {

    @Override
    public void handle(NetworkEvent.Context ctx) {
        ServerPlayer player = ctx.getSender();
        if (player != null) ctx.enqueueWork(() -> TalosBracer.tryAttack(player));
        ctx.setPacketHandled(true);
    }
}
