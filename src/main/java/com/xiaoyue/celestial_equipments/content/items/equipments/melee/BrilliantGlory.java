package com.xiaoyue.celestial_equipments.content.items.equipments.melee;

import com.google.common.collect.Multimap;
import com.xiaoyue.celestial_core.utils.EntityUtils;
import com.xiaoyue.celestial_core.utils.ItemUtils;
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
import dev.xkmc.l2damagetracker.init.L2DamageTracker;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.List;

public class BrilliantGlory extends UpgradeableMelee implements IAttackConfig, IWeaponArt {
    public BrilliantGlory() {
        super(MeleeType.BROAD);
    }

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry critDmgConfig = DoubleConfigEntry.defineSmallRange("Brilliant Glory Crit Damage Bonus",
            0.2, "Brilliant Glory: The health recovered when killing the target");

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry effectDmgConfig = DoubleConfigEntry.defineFromZero("Brilliant Glory Effect Damage Bonus",
            0.05, 10, "Brilliant Glory: Improve the attack according to the positive effect");

    @ConfigHolderEntry(category = "melee")
    public static IntConfigEntry artMomentumConfig = IntConfigEntry.define("Brilliant Glory Art Momentum Cost",
            25, 0, 1000, "Brilliant Glory: War Cry momentum cost");

    @ConfigHolderEntry(category = "melee")
    public static IntConfigEntry artCooldownConfig = IntConfigEntry.define("Brilliant Glory Art Cooldown Time",
            20, 1, 1000000, "Brilliant Glory: War Cry cooldown time");

    @ConfigHolderEntry(category = "melee")
    public static IntConfigEntry artDurationConfig = IntConfigEntry.define("Brilliant Glory Art Duration",
            10, 1, 1000, "Brilliant Glory: War Cry effect duration in seconds");

    @SubscribeTooltip(id = "brilliant_glory")
    public static TooltipEntry tooltip = TooltipEntry.define(
            "Increases damage by %s for every 1 positive effect you have when attacking");

    @SubscribeTooltip(id = "brilliant_glory_art")
    public static TooltipHolder artTooltips = TooltipHolder.define(
            TooltipEntry.define(">War Cry"),
            TooltipEntry.define("Grants you and nearby allies %s seconds of %s and %s"));

    @Override
    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(tooltip.withGray(TooltipEntry.per(effectDmgConfig.get() * lv)));
        list.add(artTooltips.get(0).withGray().append(IWeaponArt.ART_HINT.withGray()));
        list.add(artTooltips.get(1).withGray(TooltipEntry.num(artDurationConfig.get()),
                TooltipEntry.eff(MobEffects.DAMAGE_BOOST), TooltipEntry.eff(MobEffects.DAMAGE_RESISTANCE)));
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
        return WeaponArtAnim.WAR_CRY;
    }

    @Override
    public void performArt(Player player, ItemStack stack, InteractionHand hand) {
        Level level = player.level();
        int duration = artDurationConfig.get() * 20;
        cry(player, duration);
        for (LivingEntity entity : WeaponArts.around(player, 8)) {
            if (entity instanceof Player) {
                cry(entity, duration);
            }
        }
        WeaponArts.ring(level, player.position(), 3, 0.2, ParticleTypes.TOTEM_OF_UNDYING, 20);
        WeaponArts.ring(level, player.position(), 6, 1.2, ParticleTypes.END_ROD, 28);
        WeaponArts.sound(level, player.position(), SoundEvents.RAVAGER_ROAR, 1, 1.2f);
    }

    private static void cry(LivingEntity entity, int duration) {
        EntityUtils.addEct(entity, MobEffects.DAMAGE_BOOST, duration, 1);
        EntityUtils.addEct(entity, MobEffects.DAMAGE_RESISTANCE, duration, 0);
    }

    @Override
    protected void modify(EquipmentSlot slot, ItemStack stack, int lv, boolean selected, Multimap<Attribute, AttributeModifier> modify) {
        if (selected && lv >= 3) {
            modify.put(L2DamageTracker.CRIT_DMG.get(), ItemUtils.addMod("brilliant_glory", critDmgConfig.get(), 0));
        }
    }

    @Override
    public void onMeleeHurt(ItemStack stack, LivingEntity attacker, AttackCache cache, int lv) {
        float toAdd = effectDmgConfig.floatValue() * lv * EntityUtils.getBeneficialEffect(attacker);
        cache.addHurtModifier(DamageModifier.multBase(toAdd));
    }
}
