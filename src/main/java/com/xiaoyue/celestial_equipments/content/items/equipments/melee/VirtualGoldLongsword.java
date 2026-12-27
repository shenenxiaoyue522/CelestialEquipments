package com.xiaoyue.celestial_equipments.content.items.equipments.melee;

import com.xiaoyue.celestial_equipments.content.items.generic.UpgradeableMelee;
import com.xiaoyue.celestial_equipments.content.library.IAttackConfig;
import com.xiaoyue.celestial_equipments.content.library.type.MeleeType;
import com.xiaoyue.celestial_invoker.invoker.config.ConfigHolderEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.DoubleConfigEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.SubscribeTooltip;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipEntry;
import dev.xkmc.l2damagetracker.contents.attack.CreateSourceEvent;
import dev.xkmc.l2damagetracker.contents.damage.DefaultDamageState;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class VirtualGoldLongsword extends UpgradeableMelee implements IAttackConfig {

    public VirtualGoldLongsword() {
        super(MeleeType.GENERIC);
    }

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry chanceConfig = DoubleConfigEntry.defineChance("Virtual Gold Longsword Armor Pierce Chance",
            0.25, "Virtual Gold Longsword: Chance to ignore armor");

    @SubscribeTooltip(id = "virtual_gold_longsword")
    public static TooltipEntry tooltip = TooltipEntry.define("Attacks have a %s chance to ignore armor");

    @Override
    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(tooltip.withGray(TooltipEntry.per(chanceConfig.get())));
    }

    @Override
    public void onCreateSource(ItemStack stack, LivingEntity attacker, CreateSourceEvent event, int lv) {
        if (event.getDirect() != null && event.getDirect().is(event.getAttacker())
                && attacker.getRandom().nextFloat() < chanceConfig.floatValue()) {
            event.enable(DefaultDamageState.BYPASS_ARMOR);
        }
    }
}
