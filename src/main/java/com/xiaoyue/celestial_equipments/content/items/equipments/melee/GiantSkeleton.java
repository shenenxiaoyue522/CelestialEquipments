package com.xiaoyue.celestial_equipments.content.items.equipments.melee;

import com.google.common.collect.Multimap;
import com.xiaoyue.celestial_equipments.CelestialEquipments;
import com.xiaoyue.celestial_equipments.content.items.generic.UpgradeableMelee;
import com.xiaoyue.celestial_equipments.content.library.IAttackConfig;
import com.xiaoyue.celestial_equipments.content.library.art.IWeaponArt;
import com.xiaoyue.celestial_equipments.content.library.art.WeaponArtAnim;
import com.xiaoyue.celestial_equipments.content.library.art.WeaponArts;
import com.xiaoyue.celestial_equipments.content.library.type.MeleeType;
import com.xiaoyue.celestial_invoker.content.common.entry.AttributeAdder;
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
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeMod;

import java.util.List;

public class GiantSkeleton extends UpgradeableMelee implements IAttackConfig, IWeaponArt {
    public GiantSkeleton() {
        super(MeleeType.BROAD);
    }

    @ConfigHolderEntry(category = "melee")
    public static IntConfigEntry reachConfig = IntConfigEntry.define("Giant Skeleton Entity Reach Bonus", 2, 1, 100,
            "Giant Skeleton: Entity reach bonus");

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry dmgConfig = DoubleConfigEntry.defineFromZero("Giant Skeleton Damage Factor", 0.005,
            1, "Giant Skeleton: Increase the attack according to the maximum life of the target");

    @ConfigHolderEntry(category = "melee")
    public static IntConfigEntry artMomentumConfig = IntConfigEntry.define("Giant Skeleton Art Momentum Cost",
            25, 0, 1000, "Giant Skeleton: Mountain Breaker momentum cost");

    @ConfigHolderEntry(category = "melee")
    public static IntConfigEntry artCooldownConfig = IntConfigEntry.define("Giant Skeleton Art Cooldown Time",
            9, 1, 1000000, "Giant Skeleton: Mountain Breaker cooldown time");

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry artDamageConfig = DoubleConfigEntry.defineBigRange("Giant Skeleton Art Damage Factor",
            1.3, "Giant Skeleton: Mountain Breaker damage factor");

    @SubscribeTooltip(id = "giant_skeleton")
    public static TooltipEntry tooltip = TooltipEntry.define(
            "Increases the target's %s maximum health damage when attacking with full force");

    @SubscribeTooltip(id = "giant_skeleton_art")
    public static TooltipHolder artTooltips = TooltipHolder.define(
            TooltipEntry.define(">Mountain Breaker"),
            TooltipEntry.define("Leap and stomp the ground, dealing %s attack damage to nearby enemies and launching them up"));

    @Override
    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(tooltip.withGray(TooltipEntry.per(dmgConfig.get() * (float)lv)));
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
        return WeaponArtAnim.GROUND_SLAM;
    }

    @Override
    public void performArt(Player player, ItemStack stack, InteractionHand hand) {
        Level level = player.level();
        Vec3 look = player.getLookAngle();
        player.setDeltaMovement(look.x * 0.5, 0.5, look.z * 0.5);
        player.hurtMarked = true;
        WeaponArts.sound(level, player.position(), SoundEvents.GENERIC_EXPLODE, 0.6f, 1.4f);
        WeaponArts.onLanding(player, "giant_skeleton_art", () -> {
            float damage = WeaponArts.damage(player, artDamageConfig.get());
            for (LivingEntity target : WeaponArts.around(player, 5)) {
                WeaponArts.hurt(player, target, damage);
                WeaponArts.pushUp(target, 0.6);
            }
            WeaponArts.ring(level, player.position(), 5, 0.15, ParticleTypes.EXPLOSION, 18);
            WeaponArts.ring(level, player.position(), 3.5, 0.4, ParticleTypes.CRIT, 24);
            WeaponArts.sound(level, player.position(), SoundEvents.ANVIL_LAND, 1.3f, 0.6f);
            player.resetFallDistance();
        });
    }

    @Override
    protected void modify(EquipmentSlot slot, ItemStack stack, int lv, boolean selected, Multimap<Attribute, AttributeModifier> modify) {
        if (selected && lv >= 3) {
            AttributeAdder.builder().attr(ForgeMod.ENTITY_REACH.get())
                    .nameWithUUID(CelestialEquipments.loc("giant_skeleton")).value(reachConfig.get()).toMap(modify);
        }
    }

    @Override
    public void onMeleeHurt(ItemStack stack, LivingEntity attacker, AttackCache cache, int lv) {
        float toAdd = dmgConfig.floatValue() * lv * cache.getAttackTarget().getMaxHealth();
        cache.addHurtModifier(DamageModifier.add(toAdd));
    }
}
