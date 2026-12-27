package com.xiaoyue.celestial_equipments.content.items.equipments.arrow;

import com.xiaoyue.celestial_core.data.CCDamageTypes;
import com.xiaoyue.celestial_core.utils.DelayUtils;
import com.xiaoyue.celestial_equipments.CelestialEquipments;
import com.xiaoyue.celestial_equipments.content.items.generic.GenericArrowItem;
import com.xiaoyue.celestial_invoker.content.entities.GenericArrowEntity;
import com.xiaoyue.celestial_invoker.content.generic.builder.ArrowDataBuilder;
import com.xiaoyue.celestial_invoker.invoker.config.ConfigHolderEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.DoubleConfigEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.SubscribeTooltip;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipHolder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;

import java.util.List;

public class VirtualGoldArrow extends GenericArrowItem {
    public VirtualGoldArrow(Properties properties) {
        super(properties.rarity(Rarity.EPIC).fireResistant(), new ArrowDataBuilder()
                .damage(6.0).hitEntity(VirtualGoldArrow::onHitEntity));
    }

    @ConfigHolderEntry(category = "arrow")
    public static DoubleConfigEntry baseDmgConfig = DoubleConfigEntry.defineSmallRange(
            "Virtual Gold Arrow Base Damage Factor", 0.05, "Virtual Gold Arrow: Base damage factor");

    @ConfigHolderEntry(category = "arrow")
    public static DoubleConfigEntry inFireDmgConfig = DoubleConfigEntry.defineFromMinUsable(
            "Virtual Gold Arrow Damage Factor In Fire", 0.1, 100, "Virtual Gold Arrow: Damage factor when burning");

    @SubscribeTooltip(id = "virtual_gold_arrow")
    public static TooltipHolder tooltips = TooltipHolder.define(
            TooltipEntry.define("When the target is hit, it deals 1 magic damage equal to %s of arrow damage every 1 second, for a total of 10 times"),
            TooltipEntry.define("If the target is burning, the damage becomes %s"));

    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(tooltips.get(0).withGray(TooltipEntry.per(baseDmgConfig.get())));
        list.add(tooltips.get(1).withGray(TooltipEntry.per(inFireDmgConfig.get())));
    }

    private static void onHitEntity(GenericArrowEntity arrow, Entity target) {
        var level = arrow.level();
        if (level.isClientSide() || !(arrow.getOwner() instanceof LivingEntity owner)) return;
        double factor = target.isOnFire() ? inFireDmgConfig.get() : baseDmgConfig.get();
        float damage = (float) (arrow.getBaseDamage() * factor);
        var id = CelestialEquipments.loc("virtual_gold_arrow_" + owner.getId() + "_" + target.getId());
        DelayUtils.schedule(id, 20, 10, () -> {
            if (!owner.isAlive() || !target.isAlive() || owner.level() != level || target.level() != level) return;
            target.hurt(CCDamageTypes.magic(owner), damage);
        });
    }
}
