package com.xiaoyue.celestial_equipments.content.entities;

import com.xiaoyue.celestial_equipments.content.items.equipments.misc.Senbonzakura;
import com.xiaoyue.celestial_equipments.content.library.client.SpinningProjectileRenderer;
import com.xiaoyue.celestial_equipments.register.CEEntities;
import com.xiaoyue.celestial_invoker.content.entities.SimpleThrowEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

public class SakuraBladeEntity extends SimpleThrowEntity {
    public SakuraBladeEntity(LivingEntity shooter) {
        super(CEEntities.SAKURA_BLADE.get(), shooter, shooter.level(), ItemStack.EMPTY);
    }

    public SakuraBladeEntity(EntityType<? extends AbstractArrow> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    public void tick() {
        super.tick();
        Entity owner = getOwner();
        if (owner != null && distanceToSqr(owner) > 48 * 48) {
            discard();
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult pResult) {
        if (getOwner() instanceof LivingEntity entity) {
            double damage = entity.getAttributeValue(Attributes.ATTACK_DAMAGE) * Senbonzakura.dmgConfig.floatValue();
            entity.heal((entity.getMaxHealth() - entity.getHealth()) * Senbonzakura.healConfig.floatValue());
            pResult.getEntity().hurt(entity.damageSources().mobProjectile(this, entity), (float) damage);
        }
        discard();
    }

    @Override
    protected void onHitBlock(BlockHitResult pResult) {
        super.onHitBlock(pResult);
        discard();
    }

    @Override
    public boolean isNoGravity() {
        return true;
    }

    public static class Render extends SpinningProjectileRenderer<SakuraBladeEntity> {
        public Render(EntityRendererProvider.Context context) {
            super(context, "senbonzakura_blade", 0.85f, 36);
        }
    }
}
