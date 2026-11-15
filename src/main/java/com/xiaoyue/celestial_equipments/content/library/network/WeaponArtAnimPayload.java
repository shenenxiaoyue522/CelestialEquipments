package com.xiaoyue.celestial_equipments.content.library.network;

import com.xiaoyue.celestial_equipments.CelestialEquipments;
import com.xiaoyue.celestial_equipments.content.library.client.anim.WeaponArtAnimState;
import dev.xkmc.l2serial.network.SerialPacketBase;
import dev.xkmc.l2serial.serialization.SerialClass;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

@SerialClass
public class WeaponArtAnimPayload extends SerialPacketBase {

    @SerialClass.SerialField
    public int entityId;

    @SerialClass.SerialField
    public int anim;

    @Deprecated
    public WeaponArtAnimPayload() {
    }

    public WeaponArtAnimPayload(int entityId, int anim) {
        this.entityId = entityId;
        this.anim = anim;
    }

    @Override
    public void handle(NetworkEvent.Context ctx) {
        ctx.enqueueWork(() -> WeaponArtAnimState.play(entityId, anim));
        ctx.setPacketHandled(true);
    }

    public void sendTo(ServerPlayer player) {
        CelestialEquipments.HANDLER.toClientPlayer(this, player);
    }
}
