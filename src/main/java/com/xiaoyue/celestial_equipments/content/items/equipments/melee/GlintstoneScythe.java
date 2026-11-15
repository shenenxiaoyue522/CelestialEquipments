package com.xiaoyue.celestial_equipments.content.items.equipments.melee;

import com.xiaoyue.celestial_core.utils.DelayUtils;
import com.xiaoyue.celestial_equipments.CelestialEquipments;
import com.xiaoyue.celestial_equipments.content.items.generic.UpgradeableMelee;
import com.xiaoyue.celestial_equipments.content.library.Momentum;
import com.xiaoyue.celestial_equipments.content.library.art.IWeaponArt;
import com.xiaoyue.celestial_equipments.content.library.art.WeaponArtAnim;
import com.xiaoyue.celestial_equipments.content.library.art.WeaponArts;
import com.xiaoyue.celestial_equipments.content.library.type.MeleeType;
import com.xiaoyue.celestial_invoker.invoker.config.ConfigHolderEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.DoubleConfigEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.IntConfigEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.SubscribeTooltip;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class GlintstoneScythe extends UpgradeableMelee implements IWeaponArt {

    public GlintstoneScythe() {
        super(MeleeType.GENERIC);
    }

    @ConfigHolderEntry(category = "melee")
    public static IntConfigEntry cooldownAcceleratedConfig = IntConfigEntry.define("Glintstone Scythe Cooldown Accelerated",
            1, 1, 100, "Glintstone Scythe: Each attack reduces the cooldown");

    @ConfigHolderEntry(category = "melee")
    public static IntConfigEntry artMomentumConfig = IntConfigEntry.define("Glintstone Scythe Art Momentum Cost",
            25, 0, 1000, "Glintstone Scythe: Charged Slash momentum cost");

    @ConfigHolderEntry(category = "melee")
    public static IntConfigEntry artCooldownConfig = IntConfigEntry.define("Glintstone Scythe Art Cooldown Time",
            8, 1, 1000000, "Glintstone Scythe: Charged Slash cooldown time");

    @ConfigHolderEntry(category = "melee")
    public static IntConfigEntry artChargeConfig = IntConfigEntry.define("Glintstone Scythe Art Charge Time",
            40, 10, 100, "Glintstone Scythe: Ticks of holding right-click to fully charge the slash");

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry artDamageConfig = DoubleConfigEntry.defineBigRange("Glintstone Scythe Art Damage Factor",
            1.4, "Glintstone Scythe: Charged Slash damage factor at full charge");

    @SubscribeTooltip(id = "glintstone_scythe")
    public static TooltipEntry tooltip = TooltipEntry.define(
            "Glintstone Scythe: Each attack reduces the cooldown of all items by %s tick");

    @SubscribeTooltip(id = "glintstone_scythe_art")
    public static TooltipHolder artTooltips = TooltipHolder.define(
            TooltipEntry.define(">Glintstone Slash"),
            TooltipEntry.define("Hold right-click to charge, then release to cleave all enemies in front in a 180-degree arc"),
            TooltipEntry.define("Dealing up to %s attack damage and knocking them back"));

    @Override
    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(tooltip.withGray(TooltipEntry.num(cooldownAcceleratedConfig.get())));
        list.add(artTooltips.get(0).withGray().append(IWeaponArt.CHARGE_HINT.withGray()));
        list.add(artTooltips.get(1).withGray());
        list.add(artTooltips.get(2).withGray(TooltipEntry.per(artDamageConfig.get() * 1.5f)));
        list.add(momentumCostTooltip.withGray(TooltipEntry.num(this.momentumCost())));
        list.add(cooldownTooltip.withGray(TooltipEntry.num(artCooldownSeconds())));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (hand != InteractionHand.MAIN_HAND || player.isShiftKeyDown() || !cooldownReady(player) || !canPerformArt(player, stack)) {
            return InteractionResultHolder.pass(stack);
        }
        if (!level.isClientSide()) {
            if (!hasMomentum(player)) {
                Momentum.warnNotEnough(player);
                return InteractionResultHolder.fail(stack);
            }
            broadcastAnim(player, WeaponArtAnim.CHARGE_WINDUP);
        }
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(stack);
    }

    @Override
    public InteractionResultHolder<ItemStack> useWeaponArt(Level level, Player player, InteractionHand hand) {
        return InteractionResultHolder.pass(player.getItemInHand(hand));
    }

    @Override
    public int getUseDuration(ItemStack stack) {
        return 72000;
    }

    @Override
    public void onUseTick(Level level, LivingEntity entity, ItemStack stack, int remaining) {
        if (level.isClientSide() || !(entity instanceof Player player)) {
            return;
        }
        int full = artChargeConfig.get();
        int raw = 72000 - remaining;
        int charge = Math.min(raw, full);
        if (charge % 2 == 0) {
            double angle = charge * 0.55;
            double x = Math.cos(angle) * 1.2;
            double z = Math.sin(angle) * 1.2;
            Vec3 center = player.position().add(0, 0.9, 0);
            WeaponArts.burst(level, center.add(x, 0, z), ParticleTypes.END_ROD, 1, 0, 0);
            WeaponArts.burst(level, center.add(-x, 0, -z), ParticleTypes.END_ROD, 1, 0, 0);
        }
        if (raw <= full && charge > 0 && charge % 10 == 0) {
            WeaponArts.sound(level, player.position(), SoundEvents.AMETHYST_BLOCK_CHIME, 0.5f, 0.8f + 0.6f * charge / full);
        }
        if (raw == full) {
            WeaponArts.ring(level, player.position(), 1.8, 1, ParticleTypes.ELECTRIC_SPARK, 16);
            WeaponArts.sound(level, player.position(), SoundEvents.AMETHYST_BLOCK_RESONATE, 0.8f, 1.2f);
        }
    }

    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity entity, int timeLeft) {
        if (level.isClientSide() || !(entity instanceof Player player)) {
            return;
        }
        int full = artChargeConfig.get();
        int charge = Math.min(72000 - timeLeft, full);
        if (charge < 8 || !cooldownReady(player) || !canPerformArt(player, stack)) {
            broadcastAnim(player, null);
            return;
        }
        if (!Momentum.spend(player, artMomentumCost())) {
            Momentum.warnNotEnough(player);
            broadcastAnim(player, null);
            return;
        }
        float factor = 0.6f + 0.9f * charge / full;
        float damage = WeaponArts.damage(player, artDamageConfig.get() * factor);
        broadcastAnim(player, WeaponArtAnim.CHARGED_SLASH);
        addCooldown(player, artCooldownSeconds() * 20);
        DelayUtils.schedule(CelestialEquipments.loc("glintstone_scythe_slash_" + player.getId()), 5, () -> {
            if (!player.isAlive() || player.isRemoved() || player.level() != level) {
                return;
            }
            slash(player, damage);
        });
    }

    @Override
    public void onStopUsing(ItemStack stack, LivingEntity entity, int count) {
        if (entity.level().isClientSide() || !(entity instanceof Player player)) {
            return;
        }
        if (!cooldownReady(player)) {
            return;
        }
        broadcastAnim(player, null);
    }

    @Override
    public int artMomentumCost() {
        return artMomentumConfig.get();
    }

    @Override
    public int artCooldownSeconds() {
        return artCooldownConfig.get();
    }

    @Override
    public WeaponArtAnim weaponArtAnim() {
        return WeaponArtAnim.CHARGED_SLASH;
    }

    @Override
    public void performArt(Player player, ItemStack stack, InteractionHand hand) {
        slash(player, WeaponArts.damage(player, artDamageConfig.get() * 1.5f));
    }

    private void slash(Player player, float damage) {
        Level level = player.level();
        for (LivingEntity target : WeaponArts.cone(player, 5, 180)) {
            WeaponArts.hurt(player, target, damage);
            WeaponArts.knockback(player, target, 0.9, 0.3);
        }
        WeaponArts.arc(level, player, 4, 180, 0.6, ParticleTypes.ELECTRIC_SPARK);
        WeaponArts.arc(level, player, 3.2, 180, 1.0, ParticleTypes.END_ROD);
        WeaponArts.burst(level, player.getEyePosition().add(player.getLookAngle().scale(2.5)), ParticleTypes.SWEEP_ATTACK, 6, 0.6, 0.02);
        WeaponArts.sound(level, player.position(), SoundEvents.PLAYER_ATTACK_SWEEP, 1, 0.8f);
        WeaponArts.sound(level, player.position(), SoundEvents.AMETHYST_BLOCK_CHIME, 1, 0.6f);
        player.resetFallDistance();
    }

    @Override
    protected void attacked(ItemStack stack, LivingEntity target, LivingEntity attacker, int lv) {
        if (attacker instanceof Player player) {
            for (int i = 0; i < cooldownAcceleratedConfig.get() * lv; i++) {
                player.getCooldowns().tick();
            }
        }
    }

    @Override
    public boolean canAttackBlock(BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer) {
        return true;
    }
}
