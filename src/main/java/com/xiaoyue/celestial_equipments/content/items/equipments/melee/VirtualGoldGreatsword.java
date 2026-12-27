package com.xiaoyue.celestial_equipments.content.items.equipments.melee;

import com.xiaoyue.celestial_core.utils.EntityUtils;
import com.xiaoyue.celestial_equipments.content.items.generic.UpgradeableMelee;
import com.xiaoyue.celestial_equipments.content.library.type.MeleeType;
import com.xiaoyue.celestial_equipments.utils.CombatUtils;
import com.xiaoyue.celestial_invoker.invoker.config.ConfigHolderEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.IntConfigEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.SubscribeTooltip;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipEntry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.List;

public class VirtualGoldGreatsword extends UpgradeableMelee {

    public VirtualGoldGreatsword() {
        super(MeleeType.BROAD);
    }

    @ConfigHolderEntry(category = "melee")
    public static IntConfigEntry absorptionConfig = IntConfigEntry.define("Virtual Gold Greatsword Absorption Duration",
            10, 1, 60, "Virtual Gold Greatsword: Absorption duration in seconds");

    @SubscribeTooltip(id = "virtual_gold_greatsword")
    public static TooltipEntry tooltip = TooltipEntry.define("Killing a target grants Absorption for %s seconds");

    @Override
    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(tooltip.withGray(TooltipEntry.num(absorptionConfig.get())));
    }

    @Override
    protected void attacked(ItemStack stack, LivingEntity target, LivingEntity attacker, int lv) {
        if (!(attacker instanceof Player player) || player.level().isClientSide() || !target.isDeadOrDying()) {
            return;
        }
        EntityUtils.addEct(player, MobEffects.ABSORPTION, absorptionConfig.get() * 20);
        Level level = player.level();
        CombatUtils.burst(level, player.position().add(0, 1, 0), ParticleTypes.CRIT, 20, 0.6, 0.1);
        CombatUtils.sound(level, player.position(), SoundEvents.ARMOR_EQUIP_GOLD, 1f, 1.2f);
    }
}
