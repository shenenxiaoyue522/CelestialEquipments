package com.xiaoyue.celestial_equipments.content.items.equipments.bow;

import com.xiaoyue.celestial_core.data.CCLangData;
import com.xiaoyue.celestial_core.utils.CCUtils;
import com.xiaoyue.celestial_core.utils.EntityUtils;
import com.xiaoyue.celestial_equipments.content.items.generic.UpgradeableBow;
import com.xiaoyue.celestial_equipments.content.library.type.BowType;
import com.xiaoyue.celestial_invoker.invoker.config.ConfigHolderEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.DoubleConfigEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.SubscribeTooltip;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipEntry;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.List;

public class BrightProphecy extends UpgradeableBow {
    public BrightProphecy() {
        super(6000, BowType.LONG_BOW);
    }

    @ConfigHolderEntry(category = "bow")
    public static DoubleConfigEntry dmgConfig = DoubleConfigEntry.defineSmallRange("Bright Prophecy Damage Bonus", 0.02,
            "Bright Prophecy: Damage increases with light level");

    @SubscribeTooltip(id = "bright_prophecy")
    public static TooltipEntry tooltip = TooltipEntry.define(
            "Each point of light level increases damage by %s");

    @Override
    public float getAttack(int lv) {
        return 1f;
    }

    @Override
    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(tooltip.withGray(TooltipEntry.per(dmgConfig.get() * (lv + 1))));
        list.add(drawingEffectTooltip.withGray(CCLangData.eff(MobEffects.NIGHT_VISION)));
    }

    @Override
    public void onUseTick(Level pLevel, LivingEntity pLivingEntity, ItemStack pStack, int pRemainingUseDuration) {
        EntityUtils.addEct(pLivingEntity, MobEffects.NIGHT_VISION, 100);
    }

    @Override
    protected void onConfigShoot(ItemStack bow, Player shooter, ArrowItem arrowItem, AbstractArrow arrow, float pull, int lv) {
        int light = CCUtils.getLight(shooter.level(), shooter.getOnPos());
        float toAdd = light * dmgConfig.floatValue() * (lv + 1);
        this.mulArrowBaseDamage(arrow, toAdd);
    }
}
