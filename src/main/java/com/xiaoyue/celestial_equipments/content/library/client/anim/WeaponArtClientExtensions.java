package com.xiaoyue.celestial_equipments.content.library.client.anim;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.xiaoyue.celestial_equipments.content.library.art.IWeaponArt;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import org.jetbrains.annotations.Nullable;

public class WeaponArtClientExtensions implements IClientItemExtensions {

    public static final WeaponArtClientExtensions INSTANCE = new WeaponArtClientExtensions();

    @Nullable
    @Override
    public HumanoidModel.ArmPose getArmPose(LivingEntity entityLiving, InteractionHand hand, ItemStack itemStack) {
        return WeaponArtArmPose.query(entityLiving, hand, itemStack);
    }

    @Override
    public boolean applyForgeHandTransform(PoseStack poseStack, LocalPlayer player, HumanoidArm arm, ItemStack itemInHand,
                                           float partialTick, float equipProcess, float swingProcess) {
        if (arm != player.getMainArm()) {
            return false;
        }
        if (!(itemInHand.getItem() instanceof IWeaponArt)) {
            return false;
        }
        WeaponArtAnimState.Sample sample = WeaponArtAnimState.sample(player);
        if (sample == null) {
            return false;
        }
        WeaponArtViewClip clip = WeaponArtViewClips.get(sample.anim());
        if (clip == null) {
            return false;
        }
        WeaponArtViewClip.Key key = clip.sample(sample.tick());
        int side = arm == HumanoidArm.RIGHT ? 1 : -1;
        poseStack.translate(side * 0.56F, -0.52F + equipProcess * -0.6F, -0.72F);
        poseStack.translate(side * key.x(), key.y(), key.z());
        poseStack.mulPose(Axis.XP.rotationDegrees(key.xRot()));
        poseStack.mulPose(Axis.YP.rotationDegrees(side * key.yRot()));
        poseStack.mulPose(Axis.ZP.rotationDegrees(side * key.zRot()));
        return true;
    }
}
