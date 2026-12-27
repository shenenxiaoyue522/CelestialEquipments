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
import net.minecraft.world.entity.MobType;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class PrismarineEdge extends UpgradeableMelee implements IAttackConfig {

    public PrismarineEdge() {
        super(MeleeType.GENERIC);
    }

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry dmgConfig = DoubleConfigEntry.defineSmallRange("Prismarine Edge Aquatic Damage Bonus",
            0.25, "Prismarine Edge: Damage bonus against aquatic creatures");

    @SubscribeTooltip(id = "prismarine_edge")
    public static TooltipEntry tooltip = TooltipEntry.define("Deals %s more damage to aquatic creatures");

    @Override
    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(tooltip.withGray(TooltipEntry.per(dmgConfig.get() * (lv + 1))));
    }

    @Override
    public void onMeleeHurt(ItemStack stack, LivingEntity attacker, AttackCache cache, int lv) {
        LivingEntity target = cache.getAttackTarget();
        if (target.getMobType() == MobType.WATER) {
            cache.addHurtModifier(DamageModifier.multBase(dmgConfig.floatValue() * (lv + 1)));
        }
    }
}
