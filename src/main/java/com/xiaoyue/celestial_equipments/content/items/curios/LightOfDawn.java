package com.xiaoyue.celestial_equipments.content.items.curios;

import com.xiaoyue.celestial_core.utils.EntityUtils;
import com.xiaoyue.celestial_equipments.CelestialEquipments;
import com.xiaoyue.celestial_equipments.content.items.generic.SimpleCurioItem;
import com.xiaoyue.celestial_equipments.data.CEModConfig;
import com.xiaoyue.celestial_equipments.data.CETagGen;
import com.xiaoyue.celestial_equipments.register.CEItems;
import com.xiaoyue.celestial_equipments.utils.EquipmentUtils;
import com.xiaoyue.celestial_invoker.content.entities.AirBladeEntity;
import com.xiaoyue.celestial_invoker.content.generic.item.api.IAirBladeUser;
import com.xiaoyue.celestial_invoker.invoker.config.ConfigHolderEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.DoubleConfigEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.SubscribeTooltip;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipHolder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class LightOfDawn extends SimpleCurioItem implements IAirBladeUser {
    public LightOfDawn(Properties properties) {
        super(properties);
    }

    @ConfigHolderEntry(category = "curios")
    public static DoubleConfigEntry dmgConfig = DoubleConfigEntry.defineFromMinUsable("Light Of Dawn Damage Factor",
            0.45, 1000, "Light Of Dawn: Damage dealt by the Blade is based on your attack damage");

    @SubscribeTooltip(id = "light_of_dawn")
    public static TooltipHolder tooltips = TooltipHolder.define(
            TooltipEntry.define("When swinging a fully charged upgradeable melee weapon"),
            TooltipEntry.define("Additionally launches a Radiant Blade forward"),
            TooltipEntry.define("The Air Blade deals %s of your attack damage"));

    @Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> list, TooltipFlag pIsAdvanced) {
        list.add(tooltips.get(0).withGray());
        list.add(tooltips.get(1).withGray());
        list.add(tooltips.get(2).withGray(TooltipEntry.per(dmgConfig.get())));
    }

    public static void onLeftClick(Player player) {
        if (player.level().isClientSide() || !player.isAlive() || player.isSpectator()) return;
        ItemStack stack = player.getMainHandItem();
        if (!stack.is(CETagGen.UPGRADEABLE_MELEE) || !EntityUtils.isFullCharged(player)) return;
        var dawn = CEItems.LIGHT_OF_DAWN.get();
        if (!CEModConfig.enabled(dawn) || !EquipmentUtils.hasCurio(player, dawn)) return;
        AirBladeEntity blade = new AirBladeEntity(player.level());
        blade.setUser(dawn);
        float damage = (float) player.getAttributeValue(Attributes.ATTACK_DAMAGE) * dmgConfig.floatValue();
        float zr = (float) (player.getRandom().nextDouble() * 360f);
        blade.setData(player, damage, 100, zr, stack);
        blade.shootFromRotation(player, player.getXRot(), player.getYRot(), 0, 1.5f, 0);
        if (player.level().addFreshEntity(blade)) {
            player.level().playSound(null, player.getOnPos(), SoundEvents.SHULKER_SHOOT, SoundSource.PLAYERS);
            player.resetAttackStrengthTicker();
        }
    }

    @Override
    public boolean isGlow() {
        return true;
    }

    @Override
    public ResourceLocation getTexture(AirBladeEntity blade) {
        return CelestialEquipments.loc("textures/entity/radiant_blade.png");
    }
}
