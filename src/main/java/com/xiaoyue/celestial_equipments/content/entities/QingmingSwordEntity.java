package com.xiaoyue.celestial_equipments.content.entities;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.xiaoyue.celestial_equipments.register.CEEntities;
import com.xiaoyue.celestial_equipments.utils.CombatUtils;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class QingmingSwordEntity extends Projectile {

    private static final EntityDataAccessor<ItemStack> SWORD = SynchedEntityData.defineId(QingmingSwordEntity.class, EntityDataSerializers.ITEM_STACK);
    private static final int RANGE = 12;

    private Mob target;
    private float slot;
    private boolean returning;
    private float damage;
    private int nextAttack;
    private long expireTime;

    public QingmingSwordEntity(EntityType<? extends QingmingSwordEntity> type, Level level) {
        super(type, level);
        noPhysics = true;
    }

    public QingmingSwordEntity(Player player, ItemStack sword, float damage, int index, int count, int time) {
        this(CEEntities.QINGMING_SWORD.get(), player.level());
        setOwner(player);
        entityData.set(SWORD, sword);
        this.damage = damage;
        slot = index - (count - 1) * 0.5f;
        nextAttack = 1 + index * 10;
        expireTime = level().getGameTime() + time;
        followPlayer(player);
    }

    @Override
    protected void defineSynchedData() {
        entityData.define(SWORD, ItemStack.EMPTY);
    }

    private void followPlayer(Player player) {
        float spread = slot * 26;
        float angle = spread * Mth.DEG_TO_RAD;
        double bob = Math.sin(tickCount * 0.1 + angle) * 0.04;
        double side = Math.sin(angle) * 1.06 + slot * 0.14;
        Vec3 offset = new Vec3(side, Math.cos(angle) * 1.06 - 0.94 + bob, -0.68);
        Vec3 pos = player.getEyePosition().add(offset.yRot(-player.yBodyRot * Mth.DEG_TO_RAD));
        if (returning) {
            Vec3 delta = pos.subtract(position());
            double dist = delta.lengthSqr();
            if (dist > 1 && dist <= RANGE * RANGE) {
                setPos(position().add(delta.normalize()));
                return;
            }
            returning = false;
        }
        setPos(pos);
        setRot(player.yBodyRot - 90, spread - 90);
    }

    private boolean canAttack(Player player, Mob mob) {
        if (!mob.isAlive() || !mob.isAttackable() || mob.level() != level() || player.isAlliedTo(mob) || mob.isAlliedTo(player)) return false;
        if (mob instanceof OwnableEntity pet && pet.getOwnerUUID() != null) return false;
        if (mob.getTarget() != player && (!(mob instanceof Enemy) || mob instanceof NeutralMob)) return false;
        return player.distanceToSqr(mob) <= RANGE * RANGE && player.hasLineOfSight(mob);
    }

    private Mob findTarget(Player player) {
        Mob nearest = null;
        for (Mob mob : level().getEntitiesOfClass(Mob.class, player.getBoundingBox().inflate(RANGE))) {
            if (!canAttack(player, mob)) continue;
            if (nearest == null || distanceToSqr(mob) < distanceToSqr(nearest)) nearest = mob;
        }
        return nearest;
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide()) {
            level().addParticle(ParticleTypes.GLOW, getX(), getY(), getZ(), 0, 0, 0);
            return;
        }
        if (!(getOwner() instanceof Player player) || !player.isAlive() || player.isSpectator()
                || player.level() != level() || level().getGameTime() >= expireTime) {
            discard();
            return;
        }
        if (target != null && !canAttack(player, target)) target = null;
        if (target == null && tickCount >= nextAttack) {
            target = findTarget(player);
            nextAttack = tickCount + 5;
        }
        if (target == null) {
            followPlayer(player);
            return;
        }
        returning = true;
        Vec3 center = target.getBoundingBox().getCenter();
        Vec3 delta = center.subtract(position());
        setRot((float) Math.toDegrees(Math.atan2(-delta.x, delta.z)),
                (float) -Math.toDegrees(Math.atan2(delta.y, delta.horizontalDistance())));
        if (delta.lengthSqr() > 1) {
            setPos(position().add(delta.normalize()));
            return;
        }
        if (target.invulnerableTime > 10) return;
        if (target.hurt(damageSources().indirectMagic(this, player), damage)) {
            CombatUtils.burst(level(), center, ParticleTypes.SWEEP_ATTACK, 1, 0, 0);
            CombatUtils.sound(level(), center, SoundEvents.PLAYER_ATTACK_SWEEP, 0.6f, 1.4f);
        }
        target = null;
        nextAttack = tickCount + 30;
    }

    public static class Render extends EntityRenderer<QingmingSwordEntity> {

        private final ItemRenderer renderer;

        public Render(EntityRendererProvider.Context context) {
            super(context);
            renderer = context.getItemRenderer();
        }

        @Override
        public void render(QingmingSwordEntity entity, float yaw, float partialTick, PoseStack pose,
                           MultiBufferSource buffer, int light) {
            pose.pushPose();
            pose.mulPose(Axis.YP.rotationDegrees(-90 - Mth.rotLerp(partialTick, entity.yRotO, entity.getYRot())));
            pose.mulPose(Axis.ZP.rotationDegrees(-45 - Mth.rotLerp(partialTick, entity.xRotO, entity.getXRot())));
            renderer.renderStatic(entity.entityData.get(SWORD), ItemDisplayContext.NONE, light, OverlayTexture.NO_OVERLAY,
                    pose, buffer, entity.level(), entity.getId());
            pose.popPose();
            super.render(entity, yaw, partialTick, pose, buffer, light);
        }

        @Override
        public ResourceLocation getTextureLocation(QingmingSwordEntity entity) {
            return TextureAtlas.LOCATION_BLOCKS;
        }
    }
}
