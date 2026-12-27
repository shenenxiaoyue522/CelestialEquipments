package com.xiaoyue.celestial_equipments.content.items.equipments.melee;

import com.xiaoyue.celestial_equipments.content.items.generic.UpgradeableMelee;
import com.xiaoyue.celestial_equipments.content.library.type.MeleeType;
import com.xiaoyue.celestial_invoker.invoker.config.ConfigHolderEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.DoubleConfigEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.SubscribeTooltip;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipEntry;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class SakuraEdge extends UpgradeableMelee {

    public SakuraEdge() {
        super(MeleeType.GENERIC);
    }

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry speedConfig = DoubleConfigEntry.defineSmallRange("Sakura Edge Attack Speed Bonus",
            0.1, "Sakura Edge: Attack speed bonus");

    @SubscribeTooltip(id = "sakura_edge")
    public static TooltipEntry tooltip = TooltipEntry.define("Increases attack speed by %s");

    @Override
    public float getSpeed(int lv) {
        return speedConfig.floatValue();
    }

    @Override
    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(tooltip.withGray(TooltipEntry.num(speedConfig.get())));
    }
}
