package com.xiaoyue.celestial_equipments.content.items.equipments.melee;

import com.xiaoyue.celestial_equipments.content.items.generic.UpgradeableMelee;
import com.xiaoyue.celestial_equipments.content.library.type.MeleeType;
import com.xiaoyue.celestial_equipments.utils.CombatUtils;
import com.xiaoyue.celestial_invoker.invoker.config.ConfigHolderEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.DoubleConfigEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.SubscribeTooltip;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipEntry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.List;

public class TsunamiGreatsword extends UpgradeableMelee {

    public TsunamiGreatsword() {
        super(MeleeType.BROAD);
    }

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry dmgConfig = DoubleConfigEntry.defineBigRange("Tsunami Greatsword Wave Damage Factor",
            0.5, "Tsunami Greatsword: Wave damage factor");

    @SubscribeTooltip(id = "tsunami_greatsword")
    public static TooltipEntry tooltip = TooltipEntry.define("On hit, releases a wave that deals %s attack damage to nearby enemies");

    @Override
    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(tooltip.withGray(TooltipEntry.per(dmgConfig.get())));
    }

    @Override
    protected void attacked(ItemStack stack, LivingEntity target, LivingEntity attacker, int lv) {
        if (!(attacker instanceof Player player) || player.level().isClientSide()) {
            return;
        }
        Level level = player.level();
        float damage = CombatUtils.damage(player, dmgConfig.get());
        for (LivingEntity entity : CombatUtils.around(player, 3)) {
            if (entity == target) {
                continue;
            }
            CombatUtils.hurt(player, entity, damage);
            CombatUtils.knockback(player, entity, 0.6, 0.25);
        }
        CombatUtils.ring(level, player.position(), 3, 0.3, ParticleTypes.SPLASH, 20);
        CombatUtils.sound(level, player.position(), SoundEvents.GENERIC_SPLASH, 1f, 0.8f);
    }
}
