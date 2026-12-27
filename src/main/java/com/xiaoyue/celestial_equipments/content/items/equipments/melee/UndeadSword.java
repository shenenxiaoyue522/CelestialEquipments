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

public class UndeadSword extends UpgradeableMelee implements IAttackConfig {
    public UndeadSword() {
        super(MeleeType.GENERIC);
    }

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry dmgConfig = DoubleConfigEntry.defineSmallRange("Undead Sword Damage Bonus", 0.05,
            "Undead Sword: Increase the attack according to the loss of life");

    @SubscribeTooltip(id = "undead_sword")
    public static TooltipEntry tooltip = TooltipEntry.define("Damage is increased by %s for every 1 less life on attack");

    @Override
    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(tooltip.withGray(TooltipEntry.per(dmgConfig.get() * (lv + 1))));
    }

    @Override
    public void onMeleeHurt(ItemStack stack, LivingEntity attacker, AttackCache cache, int lv) {
        float missHp = attacker.getMaxHealth() - attacker.getHealth();
        float toAdd = missHp * dmgConfig.floatValue() * (lv + 1);
        cache.addHurtModifier(DamageModifier.multBase(toAdd));
    }
}
