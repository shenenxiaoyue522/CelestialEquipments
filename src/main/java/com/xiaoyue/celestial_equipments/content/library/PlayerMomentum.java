package com.xiaoyue.celestial_equipments.content.library;

import dev.xkmc.l2library.capability.player.PlayerCapabilityTemplate;
import dev.xkmc.l2serial.serialization.SerialClass;

@SerialClass
public class PlayerMomentum extends PlayerCapabilityTemplate<PlayerMomentum> {

    @SerialClass.SerialField(toClient = true)
    public int value;

    @SerialClass.SerialField(toClient = true)
    public int max = 100;

    @SerialClass.SerialField
    public int idle;

    @Override
    public void tick() {
        if (player == null || player.level().isClientSide()) {
            return;
        }
        int cap = Momentum.maxConfig.get();
        if (value > cap) {
            value = cap;
        }
        if (value <= 0) {
            value = 0;
            idle = 0;
            return;
        }
        idle++;
        if (idle > Momentum.decayDelayConfig.get() * 20 && idle % 20 == 0) {
            Momentum.set(player, value - Momentum.decayConfig.get());
        }
    }
}
