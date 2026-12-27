package com.xiaoyue.celestial_equipments.content.library.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.xiaoyue.celestial_equipments.CelestialEquipments;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.projectile.Projectile;

public class SpinningProjectileRenderer<T extends Projectile> extends EntityRenderer<T> {

    private final ResourceLocation texture;
    private final float size;
    private final float speed;

    public SpinningProjectileRenderer(EntityRendererProvider.Context context, String name, float size, float speed) {
        super(context);
        this.texture = CelestialEquipments.loc("textures/entity/" + name + ".png");
        this.size = size;
        this.speed = speed;
    }

    @Override
    public void render(T entity, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffer, int light) {
        pose.pushPose();
        pose.mulPose(entityRenderDispatcher.cameraOrientation());
        pose.mulPose(Axis.ZP.rotationDegrees((entity.tickCount + partialTick) * speed));
        VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(texture));
        vertex(pose.last(), consumer, light, 0, 0);
        vertex(pose.last(), consumer, light, 0, 1);
        vertex(pose.last(), consumer, light, 1, 1);
        vertex(pose.last(), consumer, light, 1, 0);
        pose.popPose();
    }

    private void vertex(PoseStack.Pose pose, VertexConsumer consumer, int light, int u, int v) {
        consumer.vertex(pose.pose(), (u - 0.5f) * size, (0.5f - v) * size, 0)
                .color(255, 255, 255, 255).uv(u, v).overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(light).normal(pose.normal(), 0, 0, 1).endVertex();
    }

    @Override
    public ResourceLocation getTextureLocation(T entity) {
        return texture;
    }
}
