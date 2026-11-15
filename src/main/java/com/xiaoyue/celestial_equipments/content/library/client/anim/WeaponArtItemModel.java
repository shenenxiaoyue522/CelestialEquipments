package com.xiaoyue.celestial_equipments.content.library.client.anim;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.model.data.ModelData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class WeaponArtItemModel implements BakedModel {

    private final BakedModel base;
    private final float grip;
    private final ItemOverrides overrides;

    private WeaponArtItemModel(BakedModel base, float grip, ItemOverrides overrides) {
        this.base = base;
        this.grip = grip;
        this.overrides = overrides;
    }

    public static BakedModel wrap(BakedModel base) {
        return new WeaponArtItemModel(base, 0, new Overrides(base));
    }

    private static BakedModel animated(BakedModel base, float grip) {
        return new WeaponArtItemModel(base, grip, base.getOverrides());
    }

    @Override
    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, RandomSource rand) {
        return base.getQuads(state, side, rand);
    }

    @Override
    public @NotNull List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, @NotNull RandomSource rand, @NotNull ModelData data, @Nullable RenderType renderType) {
        return base.getQuads(state, side, rand, data, renderType);
    }

    @Override
    public boolean useAmbientOcclusion() {
        return base.useAmbientOcclusion();
    }

    @Override
    public boolean isGui3d() {
        return base.isGui3d();
    }

    @Override
    public boolean usesBlockLight() {
        return base.usesBlockLight();
    }

    @Override
    public boolean isCustomRenderer() {
        return base.isCustomRenderer();
    }

    @Override
    public TextureAtlasSprite getParticleIcon() {
        return base.getParticleIcon();
    }

    @Override
    public TextureAtlasSprite getParticleIcon(@NotNull ModelData data) {
        return base.getParticleIcon(data);
    }

    @Override
    public ItemOverrides getOverrides() {
        return overrides;
    }

    @Override
    @SuppressWarnings("deprecation")
    public ItemTransforms getTransforms() {
        return base.getTransforms();
    }

    @Override
    public List<RenderType> getRenderTypes(ItemStack stack, boolean fabulous) {
        return base.getRenderTypes(stack, fabulous);
    }

    @Override
    public List<BakedModel> getRenderPasses(ItemStack stack, boolean fabulous) {
        return base.getRenderPasses(stack, fabulous);
    }

    @Override
    public BakedModel applyTransform(ItemDisplayContext context, PoseStack poseStack, boolean leftHand) {
        BakedModel model = base.applyTransform(context, poseStack, leftHand);
        if (grip != 0) {
            if (context == ItemDisplayContext.THIRD_PERSON_RIGHT_HAND) {
                poseStack.mulPose(Axis.ZP.rotationDegrees(grip));
            } else if (context == ItemDisplayContext.THIRD_PERSON_LEFT_HAND) {
                poseStack.mulPose(Axis.ZP.rotationDegrees(-grip));
            }
        }
        return model;
    }

    private static class Overrides extends ItemOverrides {

        private final BakedModel base;

        private Overrides(BakedModel base) {
            this.base = base;
        }

        @Nullable
        @Override
        public BakedModel resolve(BakedModel model, ItemStack stack, @Nullable ClientLevel level, @Nullable LivingEntity entity, int seed) {
            if (entity instanceof Player player && player.getMainHandItem() == stack) {
                WeaponArtAnimState.Sample sample = WeaponArtAnimState.sample(player);
                if (sample != null) {
                    float grip = WeaponArtGrips.offset(sample.anim(), sample.tick());
                    if (grip != 0) {
                        return animated(base, grip);
                    }
                }
            }
            return model;
        }
    }
}
