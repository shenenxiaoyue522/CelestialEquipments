package com.xiaoyue.celestial_equipments.content.library.art;

import com.xiaoyue.celestial_equipments.content.library.ICelestialEquip;
import com.xiaoyue.celestial_equipments.content.library.Momentum;
import com.xiaoyue.celestial_equipments.content.library.network.WeaponArtAnimPayload;
import com.xiaoyue.celestial_invoker.invoker.tooltip.SubscribeTooltip;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipEntry;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public interface IWeaponArt extends ICelestialEquip {

    @SubscribeTooltip(id = "weapon_art_hint")
    TooltipEntry ART_HINT = TooltipEntry.define("(SHIFT + RIGHT-CLICK)");

    @SubscribeTooltip(id = "weapon_art_charge_hint")
    TooltipEntry CHARGE_HINT = TooltipEntry.define("(HOLD RIGHT-CLICK)");

    int artMomentumCost();

    int artCooldownSeconds();

    WeaponArtAnim weaponArtAnim();

    void performArt(Player player, ItemStack stack, InteractionHand hand);

    default boolean canPerformArt(Player player, ItemStack stack) {
        return true;
    }

    @Override
    default int momentumCost() {
        return artMomentumCost();
    }

    default InteractionResultHolder<ItemStack> useWeaponArt(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (hand != InteractionHand.MAIN_HAND) {
            return InteractionResultHolder.pass(stack);
        }
        if (level.isClientSide()) {
            return InteractionResultHolder.success(stack);
        }
        if (!cooldownReady(player) || !canPerformArt(player, stack)) {
            return InteractionResultHolder.fail(stack);
        }
        if (!Momentum.spend(player, artMomentumCost())) {
            Momentum.warnNotEnough(player);
            return InteractionResultHolder.fail(stack);
        }
        performArt(player, stack, hand);
        broadcastAnim(player);
        addCooldown(player, artCooldownSeconds() * 20);
        player.swing(hand, true);
        return InteractionResultHolder.success(stack);
    }

    default void broadcastAnim(Player player) {
        broadcastAnim(player, weaponArtAnim());
    }

    default void broadcastAnim(Player player, WeaponArtAnim anim) {
        int id = anim == null ? -1 : anim.ordinal();
        for (Player target : player.level().players()) {
            if (target instanceof ServerPlayer server && target.distanceToSqr(player) <= 64 * 64) {
                new WeaponArtAnimPayload(player.getId(), id).sendTo(server);
            }
        }
    }
}
