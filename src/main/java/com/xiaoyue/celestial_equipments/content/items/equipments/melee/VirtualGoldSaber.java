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

public class VirtualGoldSaber extends UpgradeableMelee implements IAttackConfig {

    public VirtualGoldSaber() {
        super(MeleeType.GENERIC);
    }

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry chanceConfig = DoubleConfigEntry.defineChance("Virtual Gold Saber Double Damage Chance",
            0.2, "Virtual Gold Saber: Chance to deal double damage");

    @SubscribeTooltip(id = "virtual_gold_saber")
    public static TooltipEntry tooltip = TooltipEntry.define("Attacks have a %s chance to deal double damage");

    @Override
    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(tooltip.withGray(TooltipEntry.per(chanceConfig.get())));
    }

    @Override
    public void onMeleeHurt(ItemStack stack, LivingEntity attacker, AttackCache cache, int lv) {
        if (attacker.getRandom().nextFloat() < chanceConfig.floatValue()) {
            cache.addHurtModifier(DamageModifier.multBase(1f));
        }
    }
}
