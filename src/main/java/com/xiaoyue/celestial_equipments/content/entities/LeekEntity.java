package com.xiaoyue.celestial_equipments.content.entities;

import com.mojang.blaze3d.vertex.PoseStack;
import com.xiaoyue.celestial_core.data.CCDamageTypes;
import com.xiaoyue.celestial_equipments.content.items.equipments.crossbow.FutureVoice;
import com.xiaoyue.celestial_equipments.content.library.client.SpinningProjectileRenderer;
import com.xiaoyue.celestial_equipments.register.CEEntities;
import com.xiaoyue.celestial_equipments.utils.CombatUtils;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class LeekEntity extends AbstractArrow {

    private static final EntityDataAccessor<Boolean> STAGE = SynchedEntityData.defineId(LeekEntity.class, EntityDataSerializers.BOOLEAN);
    private static final int RANGE = 6;
    private static final int DURATION = 78;
    private static final int BEATS = 9;
    private int age;
    private float damage;
    private LivingEntity target;

    public LeekEntity(EntityType<? extends LeekEntity> type, Level level) {
        super(type, level);
    }

    public LeekEntity(LivingEntity shooter) {
        super(CEEntities.LEEK.get(), shooter, shooter.level());
        pickup = Pickup.DISALLOWED;
        setShotFromCrossbow(true);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(STAGE, false);
    }

    @Override
    protected ItemStack getPickupItem() {
        return ItemStack.EMPTY;
    }

    @Override
    protected void onHit(HitResult hit) {
        if (level().isClientSide()) return;
        if (hit instanceof EntityHitResult result && result.getEntity() instanceof LivingEntity living) target = living;
        damage = Mth.ceil(getDeltaMovement().length() * getBaseDamage()) * FutureVoice.dmgConfig.floatValue();
        setPos(target == null ? hit.getLocation() : target.position());
        setDeltaMovement(Vec3.ZERO);
        setNoGravity(true);
        entityData.set(STAGE, true);
        CombatUtils.sound(level(), position(), SoundEvents.NOTE_BLOCK_CHIME.value(), 1, 1.4f);
    }

    @Override
    public void tick() {
        if (!entityData.get(STAGE)) {
            super.tick();
            if (tickCount > 200) discard();
            return;
        }
        if (level().isClientSide()) {
            stageParticles();
        } else if (!(getOwner() instanceof LivingEntity owner) || !owner.isAlive() || owner.level() != level()) {
            discard();
            return;
        } else if (age == 0 || age * BEATS / DURATION != (age - 1) * BEATS / DURATION) {
            for (LivingEntity living : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(RANGE))) {
                if (!canAttack(owner, living)) continue;
                living.hurt(CCDamageTypes.magic(owner), damage);
                CombatUtils.burst(level(), living.getBoundingBox().getCenter(), ParticleTypes.NOTE, 1, 0.2, 0);
            }
            CombatUtils.sound(level(), position(), SoundEvents.NOTE_BLOCK_BIT.value(), 0.7f, 1.2f);
        }
        if (++age >= DURATION) discard();
    }

    private boolean canAttack(LivingEntity owner, LivingEntity living) {
        if (living == owner || !living.isAlive() || living.isSpectator() || distanceToSqr(living) > RANGE * RANGE) return false;
        if (owner.isAlliedTo(living) || living.isAlliedTo(owner)) return false;
        if (living instanceof OwnableEntity pet && pet.getOwnerUUID() != null) return false;
        if (living instanceof Player player && owner instanceof Player shooter && !shooter.canHarmPlayer(player)) return false;
        if (living == target || living instanceof Mob mob && mob.getTarget() == owner) return true;
        return living instanceof Enemy && !(living instanceof NeutralMob);
    }

    private void stageParticles() {
        if (age % 2 != 0) return;
        for (int i = 0; i < 72; i++) {
            double angle = Math.PI * 2 * i / 72;
            double x = getX() + Math.cos(angle) * RANGE;
            double z = getZ() + Math.sin(angle) * RANGE;
            level().addParticle(VoiceNoteEntity.CYAN, x, getY() + 0.06, z, 0, 0, 0);
            if (i % 4 != 0) continue;
            var color = i % 8 == 0 ? VoiceNoteEntity.PINK : VoiceNoteEntity.CYAN;
            int height = 4 + (int) (3 * Math.sin(age * 2 * Math.PI * BEATS / DURATION + angle * 5));
            for (int j = 1; j <= height; j++) {
                level().addParticle(color, x, getY() + j * 0.21, z, 0, 0, 0);
            }
        }
    }

    public static class Render extends SpinningProjectileRenderer<LeekEntity> {

        public Render(EntityRendererProvider.Context context) {
            super(context, "leek", 1.4f, 48);
        }

        @Override
        public void render(LeekEntity entity, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffer, int light) {
            if (entity.entityData.get(STAGE)) return;
            super.render(entity, yaw, partialTick, pose, buffer, light);
        }
    }
}
