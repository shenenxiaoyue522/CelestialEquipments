package com.xiaoyue.celestial_equipments.content.items.equipments.melee;

import com.xiaoyue.celestial_core.utils.EntityUtils;
import com.xiaoyue.celestial_equipments.content.items.generic.UpgradeableMelee;
import com.xiaoyue.celestial_equipments.content.library.type.MeleeType;
import com.xiaoyue.celestial_invoker.invoker.config.ConfigHolderEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.IntConfigEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.SubscribeTooltip;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipEntry;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class PetalReaper extends UpgradeableMelee {

    public PetalReaper() {
        super(MeleeType.BROAD);
    }

    @ConfigHolderEntry(category = "melee")
    public static IntConfigEntry witherDurationConfig = IntConfigEntry.define("Petal Reaper Wither Duration",
            4, 1, 60, "Petal Reaper: Wither duration in seconds");

    @SubscribeTooltip(id = "petal_reaper")
    public static TooltipEntry tooltip = TooltipEntry.define("On hit, inflicts Wither for %s seconds");

    @Override
    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(tooltip.withGray(TooltipEntry.num(witherDurationConfig.get())));
    }

    @Override
    protected void attacked(ItemStack stack, LivingEntity target, LivingEntity attacker, int lv) {
        EntityUtils.addEct(target, MobEffects.WITHER, witherDurationConfig.get() * 20);
    }
}
