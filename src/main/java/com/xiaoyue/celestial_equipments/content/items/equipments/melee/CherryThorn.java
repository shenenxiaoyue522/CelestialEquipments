package com.xiaoyue.celestial_equipments.content.items.equipments.melee;

import com.xiaoyue.celestial_equipments.content.items.generic.UpgradeableMelee;
import com.xiaoyue.celestial_equipments.content.library.IAttackConfig;
import com.xiaoyue.celestial_equipments.content.library.type.MeleeType;
import com.xiaoyue.celestial_invoker.invoker.config.ConfigHolderEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.DoubleConfigEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.SubscribeTooltip;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipEntry;
import dev.xkmc.l2damagetracker.contents.attack.AttackCache;
import dev.xkmc.l2damagetracker.contents.attack.DamageModifier;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class CherryThorn extends UpgradeableMelee implements IAttackConfig {

    public CherryThorn() {
        super(MeleeType.SMALL);
    }

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry executeConfig = DoubleConfigEntry.defineSmallRange("Cherry Thorn Missing Health Damage Bonus",
            0.1, "Cherry Thorn: Damage bonus based on the target's missing health");

    @SubscribeTooltip(id = "cherry_thorn")
    public static TooltipEntry tooltip = TooltipEntry.define(
            "Deals up to %s more damage against wounded targets");

    @Override
    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(tooltip.withGray(TooltipEntry.per(executeConfig.get() * (lv + 1))));
    }

    @Override
    public void onMeleeHurt(ItemStack stack, LivingEntity attacker, AttackCache cache, int lv) {
        LivingEntity target = cache.getAttackTarget();
        if (target.getMaxHealth() <= 0) {
            return;
        }
        float missing = 1f - Math.max(0f, target.getHealth()) / target.getMaxHealth();
        cache.addHurtModifier(DamageModifier.multBase(executeConfig.floatValue() * (lv + 1) * missing));
    }
}
