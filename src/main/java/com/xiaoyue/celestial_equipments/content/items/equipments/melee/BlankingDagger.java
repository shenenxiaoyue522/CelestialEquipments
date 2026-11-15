package com.xiaoyue.celestial_equipments.content.items.equipments.melee;

import com.xiaoyue.celestial_core.utils.EntityUtils;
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
import dev.xkmc.l2damagetracker.contents.attack.AttackCache;
import dev.xkmc.l2damagetracker.contents.attack.DamageModifier;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public class BlankingDagger extends UpgradeableMelee implements IAttackConfig, IWeaponArt {
    public BlankingDagger() {
        super(MeleeType.SMALL);
    }

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry dmgConfig = DoubleConfigEntry.defineSmallRange("Blanking Dagger Damage Bonus",
            0.1, "Blanking Dagger: Increase attack damage when attacking from behind");

    @ConfigHolderEntry(category = "melee")
    public static IntConfigEntry artMomentumConfig = IntConfigEntry.define("Blanking Dagger Art Momentum Cost",
            20, 0, 1000, "Blanking Dagger: Quickdraw momentum cost");

    @ConfigHolderEntry(category = "melee")
    public static IntConfigEntry artCooldownConfig = IntConfigEntry.define("Blanking Dagger Art Cooldown Time",
            6, 1, 1000000, "Blanking Dagger: Quickdraw cooldown time");

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry artDamageConfig = DoubleConfigEntry.defineBigRange("Blanking Dagger Art Damage Factor",
            1.6, "Blanking Dagger: Quickdraw damage factor");

    @SubscribeTooltip(id = "blanking_dagger")
    public static TooltipEntry tooltip = TooltipEntry.define(
            "Increases damage by %s when attacking mobs from behind");

    @SubscribeTooltip(id = "blanking_dagger_art")
    public static TooltipHolder artTooltips = TooltipHolder.define(
            TooltipEntry.define(">Quickdraw"),
            TooltipEntry.define("Dash forward and cut every enemy along the path for %s attack damage"));

    @Override
    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(tooltip.withGray(TooltipEntry.per(dmgConfig.get() * lv)));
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
        return WeaponArtAnim.QUICKDRAW;
    }

    @Override
    public void performArt(Player player, ItemStack stack, InteractionHand hand) {
        Level level = player.level();
        float damage = WeaponArts.damage(player, artDamageConfig.get());
        Vec3 look = player.getLookAngle();
        player.setDeltaMovement(look.x * 1.8, 0.05, look.z * 1.8);
        player.hurtMarked = true;
        Vec3 start = player.position();
        List<LivingEntity> hit = new ArrayList<>();
        for (int i = 1; i <= 6; i++) {
            Vec3 point = start.add(look.scale(i * 0.85));
            AABB box = new AABB(point.x - 1.4, point.y - 1, point.z - 1.4, point.x + 1.4, point.y + 2, point.z + 1.4);
            for (LivingEntity target : level.getEntitiesOfClass(LivingEntity.class, box)) {
                if (target == player || !target.isAlive() || target.isSpectator() || hit.contains(target)) {
                    continue;
                }
                if (target instanceof Player other && other.isCreative()) {
                    continue;
                }
                hit.add(target);
                WeaponArts.hurt(player, target, damage);
            }
            WeaponArts.burst(level, point.add(0, 1, 0), ParticleTypes.SWEEP_ATTACK, 1, 0, 0);
        }
        WeaponArts.sound(level, player.position(), SoundEvents.ENDERMAN_TELEPORT, 1, 1.2f);
        WeaponArts.sound(level, player.position(), SoundEvents.PLAYER_ATTACK_SWEEP, 1, 1.1f);
        player.resetFallDistance();
    }

    @Override
    public void onMeleeHurt(ItemStack stack, LivingEntity attacker, AttackCache cache, int lv) {
        if (EntityUtils.isLookingBehindTarget(cache.getAttackTarget(), attacker.getEyePosition())) {
            cache.addHurtModifier(DamageModifier.multBase(dmgConfig.floatValue() * lv));
        }
    }
}
