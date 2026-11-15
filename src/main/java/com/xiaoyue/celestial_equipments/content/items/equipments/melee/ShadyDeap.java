package com.xiaoyue.celestial_equipments.content.items.equipments.melee;

import com.xiaoyue.celestial_core.utils.DelayUtils;
import com.xiaoyue.celestial_core.utils.EntityUtils;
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
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class ShadyDeap extends UpgradeableMelee implements IAttackConfig, IWeaponArt {

    public ShadyDeap() {
        super(MeleeType.SMALL);
    }

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry dmgConfig = DoubleConfigEntry.defineSmallRange("Shady Deap Damage Bonus", 0.07,
            "Shady Deap: Increase the attack on targets without armor");

    @ConfigHolderEntry(category = "melee")
    public static IntConfigEntry artMomentumConfig = IntConfigEntry.define("Shady Deap Art Momentum Cost",
            20, 0, 1000, "Shady Deap: Shadow Flurry momentum cost");

    @ConfigHolderEntry(category = "melee")
    public static IntConfigEntry artCooldownConfig = IntConfigEntry.define("Shady Deap Art Cooldown Time",
            8, 1, 1000000, "Shady Deap: Shadow Flurry cooldown time");

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry artDamageConfig = DoubleConfigEntry.defineBigRange("Shady Deap Art Damage Factor",
            0.6, "Shady Deap: Shadow Flurry damage factor per hit");

    @SubscribeTooltip(id = "shady_deap")
    public static TooltipEntry tooltip = TooltipEntry.define("Increases damage from unarmored creatures by %s");

    @SubscribeTooltip(id = "shady_deap_art")
    public static TooltipHolder artTooltips = TooltipHolder.define(
            TooltipEntry.define(">Shadow Flurry"),
            TooltipEntry.define("Rapidly thrust forward, striking enemies in front three times for %s attack damage each hit"));

    @Override
    public float getSpeed(int lv) {
        return -0.2f;
    }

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
        return WeaponArtAnim.RAPID_THRUST;
    }

    @Override
    public void performArt(Player player, ItemStack stack, InteractionHand hand) {
        Level level = player.level();
        float damage = WeaponArts.damage(player, artDamageConfig.get());
        int[] count = {0};
        DelayUtils.schedule(CelestialEquipments.loc("shady_deap_art_" + player.getId()), 7, 3, () -> {
            if (!player.isAlive() || player.isRemoved() || player.level() != level) {
                return;
            }
            thrust(player, damage, count[0]++);
        });
    }

    private void thrust(Player player, float damage, int index) {
        Level level = player.level();
        Vec3 look = player.getLookAngle();
        Vec3 flat = new Vec3(look.x, 0, look.z);
        if (flat.lengthSqr() > 1.0E-4) {
            flat = flat.normalize().scale(0.16);
            player.setDeltaMovement(flat.x, player.getDeltaMovement().y(), flat.z);
            player.hurtMarked = true;
        }
        for (LivingEntity target : WeaponArts.cone(player, 3.6, 90)) {
            target.invulnerableTime = 0;
            WeaponArts.hurt(player, target, damage);
        }
        Vec3 tip = player.getEyePosition().add(look.scale(1.5));
        WeaponArts.burst(level, tip, ParticleTypes.CRIT, 6, 0.15, 0.05);
        WeaponArts.sound(level, player.position(), SoundEvents.PLAYER_ATTACK_CRIT, 0.6f, 1.1f + index * 0.12f);
    }

    @Override
    public void onMeleeHurt(ItemStack stack, LivingEntity attacker, AttackCache cache, int lv) {
        if (EntityUtils.nullArmor(cache.getAttackTarget())) {
            cache.addHurtModifier(DamageModifier.multBase(dmgConfig.floatValue() * lv));
        }
    }
}
