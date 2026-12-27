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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class FallenSakura extends UpgradeableMelee {

    public FallenSakura() {
        super(MeleeType.BROAD);
    }

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry sweepReachConfig = DoubleConfigEntry.defineSmallRange("Fallen Sakura Sweep Reach Bonus",
            0.5, "Fallen Sakura: Sweep reach bonus");

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry petalDamageConfig = DoubleConfigEntry.defineBigRange("Fallen Sakura Petal Damage Factor",
            0.6, "Fallen Sakura: Petal burst damage factor");

    @SubscribeTooltip(id = "fallen_sakura")
    public static TooltipEntry tooltip = TooltipEntry.define(
            "When you kill an enemy, scattered petals deal %s attack damage to nearby enemies");

    @Override
    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(sweepBonusTooltip.withGray(TooltipEntry.per(sweepReachConfig.get())));
        list.add(tooltip.withGray(TooltipEntry.per(petalDamageConfig.get())));
    }

    @Override
    public @NotNull AABB getSweepHitBox(@NotNull ItemStack stack, @NotNull Player player, @NotNull Entity target) {
        double toAdd = 1f + sweepReachConfig.get();
        return target.getBoundingBox().inflate(toAdd, 0.25f, toAdd);
    }

    @Override
    protected void attacked(ItemStack stack, LivingEntity target, LivingEntity attacker, int lv) {
        if (!(attacker instanceof Player player) || player.level().isClientSide() || !target.isDeadOrDying()) {
            return;
        }
        Level level = player.level();
        float damage = CombatUtils.damage(player, petalDamageConfig.get());
        for (LivingEntity entity : CombatUtils.around(player, 4)) {
            CombatUtils.hurt(player, entity, damage);
        }
        CombatUtils.burst(level, target.position().add(0, 0.8, 0), ParticleTypes.CHERRY_LEAVES, 24, 1.2, 0.02);
        CombatUtils.ring(level, player.position(), 3.2, 0.2, ParticleTypes.CHERRY_LEAVES, 14);
        CombatUtils.sound(level, player.position(), SoundEvents.AZALEA_LEAVES_BREAK, 1f, 1.4f);
    }
}
