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

public class VirtualGoldDagger extends UpgradeableMelee implements IAttackConfig {

    public VirtualGoldDagger() {
        super(MeleeType.SMALL);
    }

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry dmgConfig = DoubleConfigEntry.defineSmallRange("Virtual Gold Dagger Hunter Damage Bonus",
            0.2, "Virtual Gold Dagger: Damage bonus against targets with more health than you");

    @SubscribeTooltip(id = "virtual_gold_dagger")
    public static TooltipEntry tooltip = TooltipEntry.define("Deals %s more damage to targets with more health than you");

    @Override
    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(tooltip.withGray(TooltipEntry.per(dmgConfig.get() * (lv + 1))));
    }

    @Override
    public void onMeleeHurt(ItemStack stack, LivingEntity attacker, AttackCache cache, int lv) {
        LivingEntity target = cache.getAttackTarget();
        if (target.getHealth() > attacker.getHealth()) {
            cache.addHurtModifier(DamageModifier.multBase(dmgConfig.floatValue() * (lv + 1)));
        }
    }
}
