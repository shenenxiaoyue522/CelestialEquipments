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

public class RiptideBlade extends UpgradeableMelee {

    public RiptideBlade() {
        super(MeleeType.GENERIC);
    }

    @ConfigHolderEntry(category = "melee")
    public static IntConfigEntry slowConfig = IntConfigEntry.define("Riptide Blade Slowness Duration",
            3, 1, 30, "Riptide Blade: Slowness duration in seconds");

    @SubscribeTooltip(id = "riptide_blade")
    public static TooltipEntry tooltip = TooltipEntry.define("On hit, knocks the target back and inflicts Slowness for %s seconds");

    @Override
    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(tooltip.withGray(TooltipEntry.num(slowConfig.get())));
    }

    @Override
    protected void attacked(ItemStack stack, LivingEntity target, LivingEntity attacker, int lv) {
        if (!(attacker instanceof Player player) || player.level().isClientSide()) {
            return;
        }
        CombatUtils.knockback(player, target, 0.9, 0.15);
        EntityUtils.addEct(target, MobEffects.MOVEMENT_SLOWDOWN, slowConfig.get() * 20);
        Level level = player.level();
        CombatUtils.burst(level, target.position().add(0, 0.8, 0), ParticleTypes.SPLASH, 16, 0.5, 0.05);
        CombatUtils.sound(level, target.position(), SoundEvents.GENERIC_SPLASH, 0.8f, 1.6f);
    }
}
