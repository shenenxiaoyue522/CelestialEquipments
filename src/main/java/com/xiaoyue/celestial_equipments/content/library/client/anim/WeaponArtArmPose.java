package com.xiaoyue.celestial_equipments.content.library.client.anim;

import com.xiaoyue.celestial_equipments.content.library.art.IWeaponArt;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.Objects;

public class WeaponArtArmPose {

    public static final HumanoidModel.ArmPose POSE =
            HumanoidModel.ArmPose.create("celestial_equipments_weapon_art", false, WeaponArtArmPose::transform);

    public static void init() {
        Objects.requireNonNull(POSE);
    }

    public static HumanoidModel.ArmPose query(LivingEntity entity, InteractionHand hand, ItemStack stack) {
        if (hand != InteractionHand.MAIN_HAND) {
            return null;
        }
        if (!(stack.getItem() instanceof IWeaponArt)) {
            return null;
        }
        if (!(entity instanceof Player)) {
            return null;
        }
        Minecraft mc = Minecraft.getInstance();
        if (entity == mc.player && mc.options.getCameraType().isFirstPerson()) {
            return null;
        }
        return WeaponArtAnimState.sample(entity) == null ? null : POSE;
    }

    private static void transform(HumanoidModel<?> model, LivingEntity entity, HumanoidArm arm) {
        WeaponArtAnimState.Sample sample = WeaponArtAnimState.sample(entity);
        if (sample == null) {
            return;
        }
        WeaponArtClip clip = WeaponArtClips.get(sample.anim());
        if (clip == null) {
            return;
        }
        model.crouching = false;
        model.swimAmount = 0F;
        model.attackTime = 0F;
        clip.apply(model, sample.tick(), sample.anim().duration(), arm == HumanoidArm.LEFT);
    }
}
