package com.xiaoyue.celestial_equipments.content.library;

import com.xiaoyue.celestial_equipments.CelestialEquipments;
import com.xiaoyue.celestial_invoker.invoker.config.ConfigHolderEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.IntConfigEntry;
import dev.xkmc.l2library.capability.player.PlayerCapabilityHolder;
import dev.xkmc.l2library.capability.player.PlayerCapabilityNetworkHandler;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;

public class Momentum {

    public static final Capability<PlayerMomentum> CAPABILITY = CapabilityManager.get(new CapabilityToken<>() {
    });

    public static final PlayerCapabilityHolder<PlayerMomentum> HOLDER = new PlayerCapabilityHolder<>(
            CelestialEquipments.loc("momentum"), CAPABILITY, PlayerMomentum.class,
            PlayerMomentum::new, PlayerCapabilityNetworkHandler::new);

    @ConfigHolderEntry(category = "misc")
    public static IntConfigEntry maxConfig = IntConfigEntry.define("Momentum Max Amount",
            100, 10, 1000, "Maximum amount of momentum");

    @ConfigHolderEntry(category = "misc")
    public static IntConfigEntry hitGainConfig = IntConfigEntry.define("Momentum Gain Per Hit",
            4, 0, 1000, "Momentum gained per hit");

    @ConfigHolderEntry(category = "misc")
    public static IntConfigEntry critGainConfig = IntConfigEntry.define("Momentum Gain Per Critical Hit",
            8, 0, 1000, "Momentum gained per critical or backstab hit");

    @ConfigHolderEntry(category = "misc")
    public static IntConfigEntry killGainConfig = IntConfigEntry.define("Momentum Gain Per Kill",
            15, 0, 1000, "Momentum gained per kill");

    @ConfigHolderEntry(category = "misc")
    public static IntConfigEntry hurtLossConfig = IntConfigEntry.define("Momentum Loss On Hurt",
            25, 0, 1000, "Momentum lost when taking damage");

    @ConfigHolderEntry(category = "misc")
    public static IntConfigEntry decayDelayConfig = IntConfigEntry.define("Momentum Decay Delay",
            5, 1, 1000, "Seconds without gaining momentum before decay starts");

    @ConfigHolderEntry(category = "misc")
    public static IntConfigEntry decayConfig = IntConfigEntry.define("Momentum Decay Per Second",
            10, 0, 1000, "Momentum lost per second after the decay delay");

    public static PlayerMomentum state(Player player) {
        return HOLDER.get(player);
    }

    public static int get(Player player) {
        return state(player).value;
    }

    public static int getMax(Player player) {
        return state(player).max;
    }

    public static int max() {
        return maxConfig.get();
    }

    public static void set(Player player, int value) {
        PlayerMomentum state = state(player);
        int val = Mth.clamp(value, 0, max());
        if (state.value == val) {
            return;
        }
        state.value = val;
        sync(player, state);
    }

    public static void add(Player player, int amount) {
        if (amount == 0) {
            return;
        }
        PlayerMomentum state = state(player);
        if (amount > 0) {
            state.idle = 0;
        }
        set(player, state.value + amount);
    }

    public static boolean spend(Player player, int amount) {
        int cur = get(player);
        if (cur < amount) {
            return false;
        }
        set(player, cur - amount);
        return true;
    }

    public static void clear(Player player) {
        PlayerMomentum state = state(player);
        state.idle = 0;
        set(player, 0);
    }

    public static void reset(ServerPlayer player) {
        PlayerMomentum state = state(player);
        state.value = 0;
        state.idle = 0;
        sync(player, state);
    }

    private static void sync(Player player, PlayerMomentum state) {
        if (player instanceof ServerPlayer serverPlayer) {
            state.max = max();
            HOLDER.network.toClientSyncAll(serverPlayer);
        }
    }

    public static void onHit(Player attacker, LivingEntity target) {
        if (attacker.level().isClientSide() || target == null) {
            return;
        }
        add(attacker, isCrit(attacker) || isBackstab(attacker, target) ? critGainConfig.get() : hitGainConfig.get());
    }

    public static void onKill(Player player) {
        add(player, killGainConfig.get());
    }

    public static void onHurt(Player player) {
        add(player, -hurtLossConfig.get());
    }

    private static boolean isCrit(Player player) {
        return player.fallDistance > 0.0F && !player.onGround() && !player.onClimbable()
                && !player.isInWater() && !player.hasEffect(MobEffects.BLINDNESS)
                && !player.isPassenger() && !player.isSprinting();
    }

    private static boolean isBackstab(Player player, LivingEntity target) {
        Vec3 toAttacker = player.position().subtract(target.position());
        Vec3 look = target.getLookAngle();
        double len = Math.sqrt(toAttacker.x * toAttacker.x + toAttacker.z * toAttacker.z);
        double lookLen = Math.sqrt(look.x * look.x + look.z * look.z);
        if (len < 0.1 || lookLen < 0.1) {
            return false;
        }
        double dot = (toAttacker.x / len) * (look.x / lookLen) + (toAttacker.z / len) * (look.z / lookLen);
        return dot < -0.5;
    }

    public static void warnNotEnough(Player player) {
        player.displayClientMessage(Component.translatable("message.celestial_equipments.not_enough_momentum"), true);
    }
}
