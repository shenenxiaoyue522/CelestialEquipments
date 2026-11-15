package com.xiaoyue.celestial_equipments.content.library.art;

import com.xiaoyue.celestial_core.utils.DelayUtils;
import com.xiaoyue.celestial_equipments.CelestialEquipments;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public class WeaponArts {

    public static List<LivingEntity> around(Player player, double radius) {
        AABB box = player.getBoundingBox().inflate(radius);
        return collect(player, player.level().getEntitiesOfClass(LivingEntity.class, box));
    }

    public static List<LivingEntity> cone(Player player, double range, double degrees) {
        Vec3 eye = player.getEyePosition();
        Vec3 look = player.getLookAngle();
        double min = Math.cos(Math.toRadians(degrees) * 0.5);
        List<LivingEntity> list = new ArrayList<>();
        for (LivingEntity entity : around(player, range)) {
            Vec3 delta = entity.getBoundingBox().getCenter().subtract(eye);
            double length = delta.length();
            if (length > range || length < 1.0E-4) {
                continue;
            }
            if (delta.scale(1.0 / length).dot(look) < min) {
                continue;
            }
            list.add(entity);
        }
        return list;
    }

    private static List<LivingEntity> collect(Player player, List<LivingEntity> source) {
        List<LivingEntity> list = new ArrayList<>();
        for (LivingEntity entity : source) {
            if (entity == player || !entity.isAlive() || entity.isSpectator()) {
                continue;
            }
            if (entity instanceof Player other && other.isCreative()) {
                continue;
            }
            list.add(entity);
        }
        return list;
    }

    public static float damage(Player player, double factor) {
        return (float) (player.getAttributeValue(Attributes.ATTACK_DAMAGE) * factor);
    }

    public static void hurt(Player player, LivingEntity target, float amount) {
        target.hurt(player.damageSources().playerAttack(player), amount);
    }

    public static void hurt(Player player, LivingEntity target, float amount, DamageSource source) {
        target.hurt(source, amount);
    }

    public static void hurt(Player player, List<LivingEntity> targets, float amount) {
        for (LivingEntity target : targets) {
            hurt(player, target, amount);
        }
    }

    public static void knockback(Player player, LivingEntity target, double strength, double up) {
        Vec3 delta = target.position().subtract(player.position());
        delta = new Vec3(delta.x, 0, delta.z);
        if (delta.lengthSqr() < 1.0E-4) {
            delta = player.getLookAngle();
            delta = new Vec3(delta.x, 0, delta.z);
        }
        if (delta.lengthSqr() < 1.0E-4) {
            return;
        }
        delta = delta.normalize().scale(strength);
        target.setDeltaMovement(delta.x, up, delta.z);
        target.hurtMarked = true;
    }

    public static void pushUp(LivingEntity target, double up) {
        Vec3 delta = target.getDeltaMovement();
        target.setDeltaMovement(delta.x, up, delta.z);
        target.hurtMarked = true;
    }

    public static void arc(Level level, Player player, double radius, double degrees, double y, ParticleOptions particle) {
        if (!(level instanceof ServerLevel server)) {
            return;
        }
        Vec3 look = player.getLookAngle();
        Vec3 flat = new Vec3(look.x, 0, look.z);
        if (flat.lengthSqr() < 1.0E-4) {
            return;
        }
        flat = flat.normalize();
        Vec3 eye = player.getEyePosition();
        double base = Math.atan2(flat.z, flat.x);
        int points = Math.max(10, (int) (degrees / 5));
        for (int i = 0; i <= points; i++) {
            double t = (double) i / points;
            double angle = base + Math.toRadians(-degrees * 0.5 + degrees * t);
            double x = eye.x + Math.cos(angle) * radius;
            double z = eye.z + Math.sin(angle) * radius;
            double yy = eye.y + y + Math.sin(t * Math.PI) * 0.4;
            server.sendParticles(particle, x, yy, z, 1, 0, 0, 0, 0);
        }
    }

    public static void ring(Level level, Vec3 center, double radius, double y, ParticleOptions particle, int points) {
        if (!(level instanceof ServerLevel server)) {
            return;
        }
        for (int i = 0; i < points; i++) {
            double angle = Math.PI * 2 * i / points;
            double x = center.x + Math.cos(angle) * radius;
            double z = center.z + Math.sin(angle) * radius;
            server.sendParticles(particle, x, center.y + y, z, 1, 0, 0, 0, 0);
        }
    }

    public static void burst(Level level, Vec3 pos, ParticleOptions particle, int count, double spread, double speed) {
        if (!(level instanceof ServerLevel server)) {
            return;
        }
        server.sendParticles(particle, pos.x, pos.y, pos.z, count, spread, spread, spread, speed);
    }

    public static void sound(Level level, Vec3 pos, SoundEvent sound, float volume, float pitch) {
        level.playSound(null, pos.x, pos.y, pos.z, sound, SoundSource.PLAYERS, volume, pitch);
    }

    public static void onLanding(Player player, String key, Runnable action) {
        Level level = player.level();
        int[] state = {0};
        int[] ticks = {0};
        DelayUtils.schedule(CelestialEquipments.loc(key + "_" + player.getId()), 0, 120, () -> {
            if (state[0] == 2) {
                return;
            }
            if (!player.isAlive() || player.isRemoved() || player.level() != level) {
                state[0] = 2;
                return;
            }
            boolean grounded = player.onGround() || player.isInWater() || player.onClimbable();
            if (!grounded) {
                state[0] = 1;
            }
            ticks[0]++;
            if ((state[0] == 1 && grounded) || (state[0] == 0 && ticks[0] >= 14) || ticks[0] >= 60) {
                state[0] = 2;
                action.run();
            }
        });
    }
}
