package com.xiaoyue.celestial_equipments.utils;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public class CombatUtils {

    public static List<LivingEntity> around(Player player, double radius) {
        AABB box = player.getBoundingBox().inflate(radius);
        return collect(player, player.level().getEntitiesOfClass(LivingEntity.class, box));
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
}
