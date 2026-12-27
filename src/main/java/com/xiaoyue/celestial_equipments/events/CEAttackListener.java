package com.xiaoyue.celestial_equipments.events;

import com.xiaoyue.celestial_equipments.content.items.curios.*;
import com.xiaoyue.celestial_equipments.content.items.equipments.armor.CelestialWitch;
import com.xiaoyue.celestial_equipments.content.items.equipments.armor.ChasingSummer;
import com.xiaoyue.celestial_equipments.content.items.equipments.armor.MortalShadow;
import com.xiaoyue.celestial_equipments.content.items.equipments.crossbow.FutureVoice;
import com.xiaoyue.celestial_equipments.content.items.generic.GenericArmorItem;
import com.xiaoyue.celestial_equipments.content.items.generic.UpgradeableBow;
import com.xiaoyue.celestial_equipments.content.library.IAttackConfig;
import com.xiaoyue.celestial_equipments.utils.EquipmentUtils;
import com.xiaoyue.celestial_invoker.invoker.config.ConfigHolderEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.DoubleConfigEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.IntConfigEntry;
import dev.xkmc.l2damagetracker.contents.attack.AttackCache;
import dev.xkmc.l2damagetracker.contents.attack.AttackListener;
import dev.xkmc.l2damagetracker.contents.attack.CreateSourceEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;

public class CEAttackListener implements AttackListener {

    @Override
    public void onCreateSource(CreateSourceEvent event) {
        ItemStack stack = event.getDirect() instanceof AbstractArrow arrow
                ? UpgradeableBow.getShotBow(arrow) : event.getAttacker().getMainHandItem();
        if (stack.getItem() instanceof IAttackConfig attack) {
            attack.onCreateSource(stack, event.getAttacker(), event, EquipmentUtils.getLevel(stack));
        }
        CelestialWitch.onCreateSource(event);
    }

    @Override
    public void postAttack(AttackCache cache, LivingAttackEvent event, ItemStack weapon) {
        LivingEntity attacker = cache.getAttacker();
        GaleGrip.onAttack(attacker);
        SoulBelt.onAttacked(attacker, cache);
        CelestialWitch.postAttack(cache);
    }

    @Override
    public void onHurt(AttackCache cache, ItemStack weapon) {
        LivingHurtEvent event = cache.getLivingHurtEvent();
        assert event != null;
        LivingEntity attacker = cache.getAttacker();
        if (attacker == null) return;
        ItemStack stack = attacker.getMainHandItem();
        DamageSource source = event.getSource();
        FutureVoice.onArrowHit(event);
        if (IAttackConfig.isMelee(source) && stack.getItem() instanceof IAttackConfig attack) {
            attack.onMeleeHurt(stack, attacker, cache, EquipmentUtils.getLevel(stack));
        }
        ItemStack useItem = source.getDirectEntity() instanceof AbstractArrow arrow
                ? UpgradeableBow.getShotBow(arrow) : attacker.getUseItem();
        if (IAttackConfig.isProjectile(source) && useItem.getItem() instanceof IAttackConfig attack) {
            attack.onProjectileHurt(useItem, attacker, cache, EquipmentUtils.getLevel(useItem));
        }
        BladebiterGauntlets.onHurtTarget(attacker, source, cache);
        WrathHand.onHurtTarget(attacker, cache);
    }

    @Override
    public void onHurtMaximized(AttackCache cache, ItemStack weapon) {
        LivingHurtEvent event = cache.getLivingHurtEvent();
        assert event != null;
        MortalShadow.onHurt(event, cache.getAttackTarget());
    }

    @ConfigHolderEntry(category = "misc")
    public static DoubleConfigEntry armorExpGetChance = DoubleConfigEntry.defineChance("Armor Exp Get Chance",
            0.5, "The chance of gaining experience when armor takes damage");

    @ConfigHolderEntry(category = "misc")
    public static IntConfigEntry armorExpGet = IntConfigEntry.define("Equipment Max Level", 1, 0, Integer.MAX_VALUE,
            "The value gained when armor gains experience");

    @Override
    public void onDamage(AttackCache cache, ItemStack weapon) {
        LivingEntity entity = cache.getAttackTarget();
        entity.getArmorSlots().forEach((stack) -> {
            if (stack.getItem() instanceof GenericArmorItem armor) {
                if (entity.getRandom().nextDouble() <= armorExpGetChance.get() && armor.isEnabled()) {
                    EquipmentUtils.addExp(stack, armorExpGet.get());
                }
            }
        });
    }

    @Override
    public void onDamageFinalized(AttackCache cache, ItemStack weapon) {
        LivingDamageEvent event = cache.getLivingDamageEvent();
        assert event != null;
        LivingEntity entity = cache.getAttackTarget();
        ChasingSummer.onDamaged(entity, event);
        CursedVisage.onOtherDamaged(entity, event.getSource());
        SoulBelt.onDamaged(entity);
        WrathHand.onDamaged(entity);
    }
}
