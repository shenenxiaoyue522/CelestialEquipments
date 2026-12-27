package com.xiaoyue.celestial_equipments.content.entities;

import com.xiaoyue.celestial_core.data.CCDamageTypes;
import com.xiaoyue.celestial_equipments.register.CEEntities;
import com.xiaoyue.celestial_equipments.utils.CombatUtils;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

public class VoiceNoteEntity extends Projectile {

    private static final EntityDataAccessor<Integer> TARGET = SynchedEntityData.defineId(VoiceNoteEntity.class, EntityDataSerializers.INT);
    static final DustParticleOptions CYAN = new DustParticleOptions(new Vector3f(0.15f, 1, 0.86f), 0.8f);
    static final DustParticleOptions PINK = new DustParticleOptions(new Vector3f(1, 0.3f, 0.62f), 0.85f);
    private float damage;

    public VoiceNoteEntity(EntityType<? extends VoiceNoteEntity> type, Level level) {
        super(type, level);
        noPhysics = true;
    }

    public VoiceNoteEntity(LivingEntity owner, Entity target, float damage) {
        this(CEEntities.VOICE_NOTE.get(), owner.level());
        setOwner(owner);
        setPos(target.position());
        entityData.set(TARGET, target.getId());
        this.damage = damage;
    }

    @Override
    protected void defineSynchedData() {
        entityData.define(TARGET, -1);
    }

    @Override
    public void tick() {
        super.tick();
        Entity target = level().getEntity(entityData.get(TARGET));
        if (target == null || !target.isAlive()) {
            if (!level().isClientSide()) discard();
            return;
        }
        setPos(target.position());
        if (target instanceof AbstractArrow arrow) {
            if (arrow.shakeTime > 0 || arrow.onGround() || tickCount > 100) discard();
            else if (level().isClientSide()) trail(arrow);
            return;
        }
        if (target instanceof LivingEntity living && getOwner() instanceof LivingEntity owner) {
            if (level().isClientSide()) {
                orbit(living, owner, 1, 6);
                orbit(living, owner, -1, 12);
            } else if (tickCount == 6 || tickCount == 12) {
                living.hurt(CCDamageTypes.magic(owner), damage);
                CombatUtils.sound(level(), position(), SoundEvents.NOTE_BLOCK_BIT.value(), 0.8f, tickCount == 6 ? 1 : 1.5f);
            }
        }
        if (tickCount >= 12) discard();
    }

    private void trail(AbstractArrow arrow) {
        Vec3 motion = arrow.getDeltaMovement();
        Vec3 right = motion.cross(new Vec3(0, 1, 0)).normalize();
        if (right.lengthSqr() == 0) right = new Vec3(1, 0, 0);
        for (int i = 0; i < 6; i++) {
            double t = i / 6.0;
            double angle = (tickCount + t) * 1.4;
            Vec3 center = position().add(motion.scale(t)).add(0, Math.sin(angle) * 0.16, 0);
            Vec3 offset = right.scale(0.32 + Math.cos(angle) * 0.17);
            particle(center.add(offset), i == 0 && tickCount % 2 == 0);
            particle(center.subtract(offset), i == 0 && tickCount % 2 == 1);
        }
    }

    private void orbit(LivingEntity target, LivingEntity owner, int side, int duration) {
        if (tickCount > duration) return;
        Vec3 center = target.getBoundingBox().getCenter();
        Vec3 right = center.subtract(owner.position()).cross(new Vec3(0, 1, 0)).normalize();
        for (int i = 0; i < 4; i++) {
            double t = (tickCount - i / 4.0) / duration;
            Vec3 offset = right.yRot((float) (Math.PI * t)).scale(side * (1 - t) * 1.6);
            particle(center.add(offset).add(0, Math.sin(t * Math.PI) * 0.7, 0), i == 0 && tickCount % 3 == 1);
        }
    }

    private void particle(Vec3 pos, boolean note) {
        level().addParticle(CYAN, pos.x, pos.y, pos.z, 0, 0, 0);
        if (note) level().addParticle(ParticleTypes.NOTE, pos.x, pos.y, pos.z, 0.75, 0, 0);
    }
}
