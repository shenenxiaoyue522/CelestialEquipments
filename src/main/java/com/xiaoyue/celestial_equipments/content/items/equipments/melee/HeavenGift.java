package com.xiaoyue.celestial_equipments.content.items.equipments.melee;

import com.xiaoyue.celestial_core.data.CCDamageTypes;
import com.xiaoyue.celestial_core.utils.DelayUtils;
import com.xiaoyue.celestial_equipments.CelestialEquipments;
import com.xiaoyue.celestial_equipments.content.items.generic.UpgradeableMelee;
import com.xiaoyue.celestial_equipments.content.library.IAttackConfig;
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
import dev.xkmc.l2damagetracker.contents.attack.CreateSourceEvent;
import dev.xkmc.l2damagetracker.contents.damage.DefaultDamageState;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class HeavenGift extends UpgradeableMelee implements IAttackConfig, IWeaponArt {
    public HeavenGift() {
        super(MeleeType.BROAD);
    }

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry sweepReachConfig = DoubleConfigEntry.defineSmallRange("Heaven Gift Sweep Reach Bonus",
            0.5, "Heaven Gift: Sweep reach bonus");

    @ConfigHolderEntry(category = "melee")
    public static IntConfigEntry artMomentumConfig = IntConfigEntry.define("Heaven Gift Art Momentum Cost",
            30, 0, 1000, "Heaven Gift: Lion's Claw momentum cost");

    @ConfigHolderEntry(category = "melee")
    public static IntConfigEntry artCooldownConfig = IntConfigEntry.define("Heaven Gift Art Cooldown Time",
            12, 1, 1000000, "Heaven Gift: Lion's Claw cooldown time");

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry artDamageConfig = DoubleConfigEntry.defineBigRange("Heaven Gift Art Damage Factor",
            1.6, "Heaven Gift: Lion's Claw damage factor");

    @SubscribeTooltip(id = "heaven_gift")
    public static TooltipEntry tooltip = TooltipEntry.define("Damage pierces through armor when attacking with full force");

    @SubscribeTooltip(id = "heaven_gift_art")
    public static TooltipHolder artTooltips = TooltipHolder.define(
            TooltipEntry.define(">Lion's Claw"),
            TooltipEntry.define("Leap forward and slam the ground, dealing %s attack damage as magic damage to nearby enemies"));

    @Override
    public float getAttack(int lv) {
        return 0.2f * lv;
    }

    @Override
    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(tooltip.withGray());
        list.add(sweepBonusTooltip.withGray(TooltipEntry.per(sweepReachConfig.get())));
        list.add(artTooltips.get(0).withGray().append(IWeaponArt.ART_HINT.withGray()));
        list.add(artTooltips.get(1).withGray(TooltipEntry.per(artDamageConfig.get())));
        list.add(momentumCostTooltip.withGray(TooltipEntry.num(this.momentumCost())));
        list.add(cooldownTooltip.withGray(TooltipEntry.num(artCooldownConfig.get())));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (player.isShiftKeyDown()) {
            return useWeaponArt(level, player, hand);
        }
        return InteractionResultHolder.pass(player.getItemInHand(hand));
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
        return WeaponArtAnim.LIONS_CLAW;
    }

    @Override
    public void performArt(Player player, ItemStack stack, InteractionHand hand) {
        Level level = player.level();
        Vec3 look = player.getLookAngle();
        player.setDeltaMovement(look.x * 1.1, 0.55, look.z * 1.1);
        player.hurtMarked = true;
        WeaponArts.sound(level, player.position(), SoundEvents.FIREWORK_ROCKET_LAUNCH, 1, 0.8f);
        DelayUtils.schedule(CelestialEquipments.loc("heaven_gift_art_trail_" + player.getId()), 2, 3, () -> {
            if (!player.isAlive() || player.level() != level) {
                return;
            }
            WeaponArts.burst(level, player.position().add(0, 0.4, 0), ParticleTypes.CRIT, 8, 0.35, 0.05);
        });
        WeaponArts.onLanding(player, "heaven_gift_art_slam", () -> {
            float damage = WeaponArts.damage(player, artDamageConfig.get());
            for (LivingEntity target : WeaponArts.around(player, 4.5)) {
                target.hurt(CCDamageTypes.magic(player), damage);
                WeaponArts.knockback(player, target, 0.6, 0.35);
            }
            WeaponArts.ring(level, player.position(), 4.5, 0.15, ParticleTypes.EXPLOSION, 16);
            WeaponArts.burst(level, player.position(), ParticleTypes.CRIT, 24, 1.2, 0.2);
            WeaponArts.sound(level, player.position(), SoundEvents.ANVIL_LAND, 1.2f, 0.7f);
            player.resetFallDistance();
        });
    }

    @Override
    public @NotNull AABB getSweepHitBox(@NotNull ItemStack stack, @NotNull Player player, @NotNull Entity target) {
        double toAdd = (double) 1f + sweepReachConfig.get();
        return target.getBoundingBox().inflate(1f * toAdd, 0.25f, 1f * toAdd);
    }

    @Override
    public void onCreateSource(ItemStack stack, LivingEntity attacker, CreateSourceEvent event, int lv) {
        if (lv > 0 && event.getDirect() != null && event.getDirect().is(event.getAttacker())) {
            event.enable(DefaultDamageState.BYPASS_ARMOR);
        }
    }
}
