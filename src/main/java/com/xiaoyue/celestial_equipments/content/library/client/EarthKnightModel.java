package com.xiaoyue.celestial_equipments.content.library.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;

public class EarthKnightModel extends HumanoidModel<LivingEntity> {

    private final EquipmentSlot slot;
    private final ModelPart chest;
    private final ModelPart hip;
    private final ModelPart leftUpper;
    private final ModelPart rightUpper;
    private final ModelPart leftBoot;
    private final ModelPart rightBoot;

    public EarthKnightModel(EquipmentSlot slot, ModelPart root) {
        super(root);
        this.slot = slot;
        this.chest = this.body.getChild("chest");
        this.hip = this.body.getChild("hip");
        this.leftUpper = this.leftLeg.getChild("upper_l");
        this.rightUpper = this.rightLeg.getChild("upper_r");
        this.leftBoot = this.leftLeg.getChild("boot_l");
        this.rightBoot = this.rightLeg.getChild("boot_r");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        partdefinition.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(2, 2).addBox(-4.6F, -8.6F, -4.6F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(68, 58).addBox(-5.25F, -4.81F, -4.86F, 4.0F, 5.75F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(80, 58).addBox(1.25F, -4.81F, -4.86F, 4.0F, 5.75F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(2, 47).addBox(-5.5F, -11.45F, -4.78F, 11.0F, 7.6F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(3, 72).addBox(-1.42F, -10.93F, -4.66F, 2.84F, 3.18F, 1.84F, new CubeDeformation(0.0F))
                .texOffs(16, 72).addBox(-5.41F, -11.25F, -4.69F, 0.83F, 3.59F, 1.45F, new CubeDeformation(0.0F))
                .texOffs(24, 72).addBox(-5.31F, -9.1F, -4.61F, 2.46F, 2.6F, 1.28F, new CubeDeformation(0.0F))
                .texOffs(35, 72).addBox(-4.96F, -4.45F, -4.75F, 1.52F, 5.26F, 1.8F, new CubeDeformation(0.0F))
                .texOffs(45, 72).addBox(4.58F, -11.25F, -4.69F, 0.83F, 3.59F, 1.45F, new CubeDeformation(0.0F))
                .texOffs(53, 72).addBox(2.85F, -9.1F, -4.61F, 2.46F, 2.6F, 1.28F, new CubeDeformation(0.0F))
                .texOffs(64, 72).addBox(3.44F, -4.45F, -4.75F, 1.52F, 5.26F, 1.8F, new CubeDeformation(0.0F)), PartPose.ZERO);

        partdefinition.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition chest = body.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(40, 2).addBox(-4.3F, -0.3F, -2.304F, 9.0F, 13.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.ZERO);
        PartDefinition skirt_r = chest.addOrReplaceChild("skirt_r", CubeListBuilder.create()
                .texOffs(2, 35).addBox(-1.8F, -1.3F, -2.4F, 4.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5F, 8.0F, 0.0F, 0.000000F, 0.000000F, 0.349066F));
        PartDefinition skirt_l = chest.addOrReplaceChild("skirt_l", CubeListBuilder.create()
                .texOffs(22, 35).addBox(-1.8F, -1.3F, -2.4F, 4.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5F, 8.0F, 0.0F, 0.000000F, 0.000000F, -0.349066F));
        PartDefinition hip = body.addOrReplaceChild("hip", CubeListBuilder.create()
                .texOffs(82, 35).addBox(-4.292F, 8.0F, -2.288F, 9.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.ZERO);
        PartDefinition flap_l = hip.addOrReplaceChild("flap_l", CubeListBuilder.create()
                .texOffs(2, 22).addBox(-1.292F, -2.0F, -2.388F, 3.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5F, 9.2F, 0.0F, 0.000000F, 0.000000F, -0.174533F));
        PartDefinition flap_r = hip.addOrReplaceChild("flap_r", CubeListBuilder.create()
                .texOffs(20, 22).addBox(-1.292F, -2.0F, -2.388F, 3.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5F, 9.2F, 0.0F, 0.000000F, 0.000000F, 0.218166F));

        PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(74, 47).addBox(-3.3F, -2.3F, -2.3F, 4.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, 2.0F, 0.0F));
        PartDefinition pauldron_r = right_arm.addOrReplaceChild("pauldron_r", CubeListBuilder.create()
                .texOffs(82, 22).addBox(-1.5F, -2.25F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8F, -0.95F, 0.0F, 0.000000F, 0.000000F, -0.261799F));
        PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(54, 47).addBox(-0.7F, -2.3F, -2.3F, 4.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, 2.0F, 0.0F));
        PartDefinition pauldron_l = left_arm.addOrReplaceChild("pauldron_l", CubeListBuilder.create()
                .texOffs(60, 22).addBox(-3.5F, -2.25F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8F, -0.95F, 0.0F, 0.000000F, 0.000000F, 0.261799F));

        PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(-1.9F, 12.0F, 0.0F));
        PartDefinition upper_r = right_leg.addOrReplaceChild("upper_r", CubeListBuilder.create()
                .texOffs(62, 35).addBox(-2.9F, 1.0F, -2.408F, 4.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(92, 2).addBox(-2.3F, -0.3F, -2.3F, 5.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.ZERO);
        PartDefinition boot_r = right_leg.addOrReplaceChild("boot_r", CubeListBuilder.create()
                .texOffs(24, 58).addBox(-2.4F, 10.5F, -3.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(104, 22).addBox(-2.3F, 7.0F, -2.3F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(46, 58).addBox(-2.4F, 5.9F, -2.4F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.ZERO);
        PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(1.9F, 12.0F, 0.0F));
        PartDefinition upper_l = left_leg.addOrReplaceChild("upper_l", CubeListBuilder.create()
                .texOffs(70, 2).addBox(-2.3F, -0.3F, -2.3F, 5.0F, 6.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(42, 35).addBox(-0.9F, 1.0F, -2.408F, 4.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.ZERO);
        PartDefinition boot_l = left_leg.addOrReplaceChild("boot_l", CubeListBuilder.create()
                .texOffs(38, 22).addBox(-2.3F, 7.0F, -2.3F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(94, 47).addBox(-2.4F, 10.5F, -3.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(2, 58).addBox(-2.4F, 5.9F, -2.4F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.ZERO);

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
        this.hip.visible = legsSlot;
        this.rightArm.visible = chestSlot;
        this.leftArm.visible = chestSlot;
        this.rightLeg.visible = legsSlot || feetSlot;
        this.leftLeg.visible = legsSlot || feetSlot;
        this.rightUpper.visible = legsSlot;
        this.leftUpper.visible = legsSlot;
        this.rightBoot.visible = feetSlot;
        this.leftBoot.visible = feetSlot;
        super.renderToBuffer(pPoseStack, pBuffer, pPackedLight, pPackedOverlay, pRed, pGreen, pBlue, pAlpha);
    }
}
