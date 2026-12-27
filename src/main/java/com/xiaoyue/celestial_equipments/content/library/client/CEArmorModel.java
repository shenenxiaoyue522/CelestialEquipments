package com.xiaoyue.celestial_equipments.content.library.client;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;

public abstract class CEArmorModel extends HumanoidModel<LivingEntity> {

    protected CEArmorModel(EquipmentSlot slot, ModelPart root) {
        super(root);
        this.body.getChild("chest").visible = slot == EquipmentSlot.CHEST;
        this.body.getChild("waist").visible = slot == EquipmentSlot.LEGS;
        this.rightLeg.getChild("leg_armor_r").visible = slot == EquipmentSlot.LEGS;
        this.leftLeg.getChild("leg_armor_l").visible = slot == EquipmentSlot.LEGS;
        this.rightLeg.getChild("boot_r").visible = slot == EquipmentSlot.FEET;
        this.leftLeg.getChild("boot_l").visible = slot == EquipmentSlot.FEET;
    }
}
