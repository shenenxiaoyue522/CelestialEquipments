package com.xiaoyue.celestial_equipments.content.items.equipments.crossbow;

import com.xiaoyue.celestial_equipments.content.items.generic.UpgradeableCrossbow;
import com.xiaoyue.celestial_equipments.utils.EquipmentUtils;
import com.xiaoyue.celestial_invoker.invoker.config.ConfigHolderEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.DoubleConfigEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.SubscribeTooltip;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipHolder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class SonicCrossbow extends UpgradeableCrossbow {
    public SonicCrossbow() {
        super(new Properties().durability(4000));
    }

    @ConfigHolderEntry(category = "crossbow")
    public static DoubleConfigEntry dmgConfig = DoubleConfigEntry.defineBigRange("Sonic Crossbow Sonic Damage Factor", 1.6,
            "The extent to which base damage affects sonic boom damage");

    @SubscribeTooltip(id = "sonic_crossbow")
    public static TooltipHolder tooltips = TooltipHolder.define(
            TooltipEntry.define("Fires an additional sonic boom when firing to attack the creature in front of you"),
            TooltipEntry.define("The sonic boom deals %s of the crossbow's base damage"));

    @Override
    public float getAttack(int lv) {
        return 1 + lv * 1.5f;
    }

    @Override
    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(tooltips.get(0).withGray());
        list.add(tooltips.get(1).withGray(TooltipEntry.per(dmgConfig.get())));
    }

    @Override
    protected void onConfigShoot(LivingEntity shooter, InteractionHand hand, ItemStack crossbow, ItemStack ammo,
                                 Projectile projectile, @Nullable AbstractArrow arrow, int lv) {
        if (shooter.level() instanceof ServerLevel level && shooter instanceof Player) {
            shoot(level, shooter, crossbow, shooter.getEyePosition(), shooter.getLookAngle());
        }
    }

    public void shoot(ServerLevel level, LivingEntity shooter, ItemStack stack, Vec3 src, Vec3 dir) {
        for (int i = 1; i < 17; ++i) {
            Vec3 vec33 = src.add(dir.scale(i));
            level.sendParticles(ParticleTypes.SONIC_BOOM, vec33.x, vec33.y, vec33.z, 1, 0, 0.0D, 0.0D, 0.0D);
        }
        Vec3 end = src.add(dir.scale(17));
        float damage = getAttack(EquipmentUtils.getLevel(stack)) * dmgConfig.floatValue();
        for (var e : level.getEntitiesOfClass(LivingEntity.class, new AABB(src, end).inflate(1))) {
            if (e == shooter || !e.isAlive() || e.isSpectator()) continue;
            AABB box = e.getBoundingBox().inflate(1);
            if (!box.contains(src) && box.clip(src, end).isEmpty()) continue;
            e.hurt(level.damageSources().sonicBoom(shooter), damage);
            double push = 1 - e.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE);
            e.push(dir.x * 2.5 * push, dir.y * 0.5 * push, dir.z * 2.5 * push);
        }
        shooter.playSound(SoundEvents.WARDEN_SONIC_BOOM, 3.0F, 1.0F);
        stack.hurtAndBreak(1, shooter, e -> e.broadcastBreakEvent(e.getUsedItemHand()));
    }
}
