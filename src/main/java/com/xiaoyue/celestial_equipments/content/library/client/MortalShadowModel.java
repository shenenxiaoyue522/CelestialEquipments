package com.xiaoyue.celestial_equipments.content.library.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;

public class MortalShadowModel extends HumanoidModel<LivingEntity> {

    private final EquipmentSlot slot;
    private final ModelPart chest;
    private final ModelPart waist;
    private final ModelPart rightLegArmor;
    private final ModelPart leftLegArmor;
    private final ModelPart rightBoot;
    private final ModelPart leftBoot;

    public MortalShadowModel(EquipmentSlot slot, ModelPart root) {
        super(root);
        this.slot = slot;
        this.chest = this.body.getChild("chest");
        this.waist = this.body.getChild("waist");
        this.rightLegArmor = this.rightLeg.getChild("leg_armor_r");
        this.leftLegArmor = this.leftLeg.getChild("leg_armor_l");
        this.rightBoot = this.rightLeg.getChild("boot_r");
        this.leftBoot = this.leftLeg.getChild("boot_l");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.6F, -8.7F, -4.6F, 9.2F, 9.3F, 9.2F, new CubeDeformation(0.0F))
                .texOffs(71, 0).addBox(4.6F, -3.7F, -4.6F, 1.0F, 5.3F, 9.2F, new CubeDeformation(0.0F))
                .texOffs(94, 0).addBox(-5.6F, -3.7F, -4.6F, 1.0F, 5.3F, 9.2F, new CubeDeformation(0.0F))
                .texOffs(58, 38).addBox(-3.6F, -9.7F, -4.6F, 7.2F, 1.0F, 9.2F, new CubeDeformation(0.0F)), PartPose.ZERO);

        head.addOrReplaceChild("horn_r_root", CubeListBuilder.create()
                .texOffs(8, 72).addBox(-1.175F, -2.5762F, -1.275F, 2.35F, 2.8962F, 2.55F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-4.08F, -6.8F, 0.35F, -0.2771F, 0.0F, -0.5734F));
        head.addOrReplaceChild("horn_r_lower", CubeListBuilder.create()
                .texOffs(24, 72).addBox(-0.95F, -2.4696F, -1.0F, 1.9F, 2.9796F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-5.32F, -8.72F, 1.0F, -0.4711F, 0.0F, -0.4946F));
        head.addOrReplaceChild("horn_r_upper", CubeListBuilder.create()
                .texOffs(40, 72).addBox(-0.675F, -2.1321F, -0.775F, 1.35F, 2.6421F, 1.55F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-6.28F, -10.5F, 2.03F, -0.6768F, 0.0F, -0.187F));
        head.addOrReplaceChild("horn_r_tip", CubeListBuilder.create()
                .texOffs(56, 72).addBox(-0.37F, -1.8374F, -0.5F, 0.74F, 2.3474F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-6.56F, -11.98F, 3.24F, -0.8579F, 0.0F, 0.3218F));
        head.addOrReplaceChild("horn_l_root", CubeListBuilder.create()
                .texOffs(8, 84).addBox(-1.175F, -2.5762F, -1.275F, 2.35F, 2.8962F, 2.55F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(4.08F, -6.8F, 0.35F, -0.2771F, 0.0F, 0.5734F));
        head.addOrReplaceChild("horn_l_lower", CubeListBuilder.create()
                .texOffs(24, 84).addBox(-0.95F, -2.4696F, -1.0F, 1.9F, 2.9796F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(5.32F, -8.72F, 1.0F, -0.4711F, 0.0F, 0.4946F));
        head.addOrReplaceChild("horn_l_upper", CubeListBuilder.create()
                .texOffs(40, 84).addBox(-0.675F, -2.1321F, -0.775F, 1.35F, 2.6421F, 1.55F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(6.28F, -10.5F, 2.03F, -0.6768F, 0.0F, 0.187F));
        head.addOrReplaceChild("horn_l_tip", CubeListBuilder.create()
                .texOffs(56, 84).addBox(-0.37F, -1.8374F, -0.5F, 0.74F, 2.3474F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(6.56F, -11.98F, 3.24F, -0.8579F, 0.0F, -0.3218F));

        partdefinition.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition chest = body.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(39, 0).addBox(-4.6F, -0.3F, -2.8F, 9.2F, 13.1F, 5.6F, new CubeDeformation(0.0F))
                .texOffs(91, 52).addBox(-3.9F, -1.3F, -2.7F, 2.0F, 1.1F, 5.4F, new CubeDeformation(0.0F))
                .texOffs(108, 52).addBox(1.9F, -1.3F, -2.7F, 2.0F, 1.1F, 5.4F, new CubeDeformation(0.0F)), PartPose.ZERO);
        PartDefinition waist = body.addOrReplaceChild("waist", CubeListBuilder.create()
                .texOffs(38, 52).addBox(-4.5F, 9.1F, -2.5F, 9.0F, 3.6F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(0, 52).addBox(1.7F, 8.3F, -2.596F, 3.7F, 3.9F, 5.188F, new CubeDeformation(0.0F)), PartPose.ZERO);

        PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(22, 38).addBox(-1.1F, -3.3F, -2.7F, 2.2F, 6.2F, 5.4F, new CubeDeformation(0.0F))
                .texOffs(93, 38).addBox(-3.5F, -2.5F, -2.6F, 2.4F, 5.4F, 5.2F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, 2.0F, 0.0F));
        PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(40, 38).addBox(-1.1F, -3.3F, -2.7F, 2.2F, 6.2F, 5.4F, new CubeDeformation(0.0F))
                .texOffs(111, 38).addBox(1.1F, -2.5F, -2.6F, 2.4F, 5.4F, 5.2F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, 2.0F, 0.0F));

        PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(-1.9F, 12.0F, 0.0F));
        PartDefinition leg_armor_r = right_leg.addOrReplaceChild("leg_armor_r", CubeListBuilder.create()
                .texOffs(0, 21).addBox(-2.3F, -0.3F, -2.4F, 4.6F, 10.1F, 4.8F, new CubeDeformation(0.0F))
                .texOffs(68, 52).addBox(-2.6F, -2.7F, -2.7F, 4.9F, 7.9F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(20, 52).addBox(-2.6F, 1.3F, -2.6F, 2.4F, 3.9F, 5.2F, new CubeDeformation(0.0F)), PartPose.ZERO);
        PartDefinition boot_r = right_leg.addOrReplaceChild("boot_r", CubeListBuilder.create()
                .texOffs(102, 21).addBox(-2.4F, 5.8F, -2.5F, 4.8F, 6.5F, 5.0F, new CubeDeformation(0.0F)), PartPose.ZERO);

        PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(1.9F, 12.0F, 0.0F));
        PartDefinition leg_armor_l = left_leg.addOrReplaceChild("leg_armor_l", CubeListBuilder.create()
                .texOffs(21, 21).addBox(-2.3F, -0.3F, -2.4F, 4.6F, 10.1F, 4.8F, new CubeDeformation(0.0F))
                .texOffs(80, 52).addBox(-1.5F, -2.7F, -2.7F, 4.5F, 7.9F, 0.0F, new CubeDeformation(0.0F)), PartPose.ZERO);
        PartDefinition boot_l = left_leg.addOrReplaceChild("boot_l", CubeListBuilder.create()
                .texOffs(0, 38).addBox(-2.4F, 5.8F, -2.5F, 4.8F, 6.5F, 5.0F, new CubeDeformation(0.0F)), PartPose.ZERO);

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void renderToBuffer(PoseStack pPoseStack, VertexConsumer pBuffer, int pPackedLight, int pPackedOverlay, float pRed, float pGreen, float pBlue, float pAlpha) {
        boolean headSlot = this.slot == EquipmentSlot.HEAD;
        boolean chestSlot = this.slot == EquipmentSlot.CHEST;
        boolean legsSlot = this.slot == EquipmentSlot.LEGS;
        boolean feetSlot = this.slot == EquipmentSlot.FEET;
        this.head.visible = headSlot;
        this.hat.visible = false;
        this.body.visible = chestSlot || legsSlot;
        this.chest.visible = chestSlot;
        this.waist.visible = legsSlot;
        this.rightArm.visible = chestSlot;
        this.leftArm.visible = chestSlot;
        this.rightLeg.visible = legsSlot || feetSlot;
        this.leftLeg.visible = legsSlot || feetSlot;
        this.rightLegArmor.visible = legsSlot;
        this.leftLegArmor.visible = legsSlot;
        this.rightBoot.visible = feetSlot;
        this.leftBoot.visible = feetSlot;
        super.renderToBuffer(pPoseStack, pBuffer, pPackedLight, pPackedOverlay, pRed, pGreen, pBlue, pAlpha);
    }
}
