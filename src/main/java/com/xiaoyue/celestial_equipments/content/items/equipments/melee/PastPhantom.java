package com.xiaoyue.celestial_equipments.content.items.equipments.melee;

import com.xiaoyue.celestial_core.utils.DelayUtils;
import com.xiaoyue.celestial_equipments.CelestialEquipments;
import com.xiaoyue.celestial_equipments.content.items.generic.UpgradeableMelee;
import com.xiaoyue.celestial_equipments.content.library.type.MeleeType;
import com.xiaoyue.celestial_equipments.utils.CombatUtils;
import com.xiaoyue.celestial_invoker.invoker.config.ConfigHolderEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.DoubleConfigEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.SubscribeTooltip;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipHolder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class PastPhantom extends UpgradeableMelee {

    public PastPhantom() {
        super(MeleeType.SMALL);
    }

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry echoConfig = DoubleConfigEntry.defineSmallRange("Past Phantom Echo Damage Factor",
            0.05, "Past Phantom: Echo damage factor per level");

    @SubscribeTooltip(id = "past_phantom")
    public static TooltipHolder tooltips = TooltipHolder.define(
            TooltipEntry.define("After a fully charged attack, a phantom repeats the strike"),
            TooltipEntry.define("Dealing %s attack damage to enemies in front of you"));

    private static double echoFactor(int lv) {
        return Math.min(echoConfig.get() * (lv + 1), 1.0);
    }

    @Override
    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(tooltips.get(0).withGray());
        list.add(tooltips.get(1).withGray(TooltipEntry.per(echoFactor(lv))));
    }

    @Override
    protected void attacked(ItemStack stack, LivingEntity target, LivingEntity attacker, int lv) {
        if (!(attacker instanceof Player player) || player.level().isClientSide()) return;
        Level level = player.level();
        Vec3 center = player.getEyePosition().add(player.getLookAngle().scale(2.5));
        float damage = CombatUtils.damage(player, echoFactor(lv));
        DelayUtils.schedule(CelestialEquipments.loc("past_phantom_echo_" + player.getId()), 6, () -> {
            if (!player.isAlive() || player.isRemoved() || player.level() != level) {
                return;
            }
            AABB box = new AABB(center.x - 2.5, center.y - 1.5, center.z - 2.5, center.x + 2.5, center.y + 1.5, center.z + 2.5);
            for (LivingEntity entity : level.getEntitiesOfClass(LivingEntity.class, box)) {
                if (entity == player || !entity.isAlive() || entity.isSpectator()) {
                    continue;
                }
                if (entity instanceof Player other && other.isCreative()) {
                    continue;
                }
                entity.invulnerableTime = 0;
                CombatUtils.hurt(player, entity, damage);
            }
            CombatUtils.burst(level, center, ParticleTypes.SOUL, 12, 1.2, 0.02);
            CombatUtils.burst(level, center, ParticleTypes.SWEEP_ATTACK, 5, 0.8, 0.0);
            CombatUtils.ring(level, center, 1.6, 0.6, ParticleTypes.END_ROD, 10);
            CombatUtils.sound(level, center, SoundEvents.PHANTOM_SWOOP, 0.8f, 1.2f);
        });
    }
}
