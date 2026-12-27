package com.xiaoyue.celestial_equipments.content.library.client;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.EquipmentSlot;

public class ChasingSummerModel extends CEArmorModel {

    public ChasingSummerModel(EquipmentSlot slot, ModelPart root) {
        super(slot, root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(25, 0).addBox(-4.0F, -10.45F, -4.0F, 8.0F, 5.0F, 8.0F, new CubeDeformation(0.35F))
                .texOffs(0, 16).addBox(-8.0F, -6.3F, -3.5F, 16.0F, 1.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(94, 34).addBox(-7.0F, -6.3F, -5.5F, 14.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 41).addBox(-7.0F, -6.3F, 3.5F, 14.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 49).addBox(-5.5F, -6.3F, -6.5F, 11.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(25, 49).addBox(-5.5F, -6.3F, 5.5F, 11.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(106, 45).addBox(-3.5F, -6.3F, -7.5F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(50, 49).addBox(-3.5F, -6.3F, 6.5F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.ZERO);
        PartDefinition hibiscus = head.addOrReplaceChild("hibiscus", CubeListBuilder.create()
                .texOffs(123, 45).addBox(-0.5F, -0.55F, -1.62F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.16F)),
                PartPose.offsetAndRotation(4.0F, -7.55F, -4.5F, 0.0F, -0.5585F, 0.2094F));
        for (int i = 0; i < 5; i++) {
            hibiscus.addOrReplaceChild("petal_" + i, CubeListBuilder.create()
                    .texOffs(33 + i * 7, 41).addBox(-1.0F, -2.1F, -1.05F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.13F)),
                    PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, (float) (Math.PI * 2 * i / 5)));
        }
        head.addOrReplaceChild("hat_ribbon_r", CubeListBuilder.create()
                .texOffs(68, 41).addBox(-3.2F, -1.0F, -0.4F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.03F))
                .texOffs(65, 25).addBox(-2.3F, 0.2F, -0.3F, 2.0F, 5.0F, 1.0F, new CubeDeformation(-0.16F)),
                PartPose.offsetAndRotation(0.0F, -7.0F, 4.25F, 0.4538F, 0.0F, 0.4538F));
        head.addOrReplaceChild("hat_ribbon_l", CubeListBuilder.create()
                .texOffs(91, 41).addBox(0.2F, -1.0F, -0.4F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.03F))
                .texOffs(86, 25).addBox(0.3F, 0.2F, -0.3F, 2.0F, 5.0F, 1.0F, new CubeDeformation(-0.16F)),
                PartPose.offsetAndRotation(0.0F, -7.0F, 4.25F, 0.4538F, 0.0F, -0.4538F));
        partdefinition.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition chest = body.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.0F, 0.12F, -2.0F, 8.0F, 11.0F, 4.0F, new CubeDeformation(0.39F))
                .texOffs(67, 49).addBox(-0.5F, 3.64F, -4.06F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.19F)), PartPose.ZERO);
        chest.addOrReplaceChild("collar_r", CubeListBuilder.create()
                .texOffs(72, 25).addBox(-0.85F, -4.7F, -0.48F, 2.0F, 5.0F, 1.0F, new CubeDeformation(-0.18F)),
                PartPose.offsetAndRotation(-0.45F, 4.0F, -2.7F, 0.0F, 0.0F, -0.6458F));
        chest.addOrReplaceChild("bow_r", CubeListBuilder.create()
                .texOffs(77, 41).addBox(-2.03F, -0.79F, -0.58F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F))
                .texOffs(124, 25).addBox(-0.73F, 0.75F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.16F)),
                PartPose.offsetAndRotation(-0.38F, 4.0F, -3.0F, 0.0F, 0.0F, 0.2443F));
        chest.addOrReplaceChild("collar_l", CubeListBuilder.create()
                .texOffs(93, 25).addBox(-1.15F, -4.7F, -0.48F, 2.0F, 5.0F, 1.0F, new CubeDeformation(-0.18F)),
                PartPose.offsetAndRotation(0.45F, 4.0F, -2.7F, 0.0F, 0.0F, 0.6458F));
        chest.addOrReplaceChild("bow_l", CubeListBuilder.create()
                .texOffs(100, 41).addBox(0.03F, -0.79F, -0.58F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F))
                .texOffs(107, 41).addBox(-0.27F, 0.75F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.16F)),
                PartPose.offsetAndRotation(0.38F, 4.0F, -3.0F, 0.0F, 0.0F, -0.2443F));

        PartDefinition waist = body.addOrReplaceChild("waist", CubeListBuilder.create()
                .texOffs(0, 34).addBox(-4.0F, 9.19F, -2.0F, 8.0F, 2.0F, 4.0F, new CubeDeformation(0.6F))
                .texOffs(99, 45).addBox(-1.0F, 9.05F, 4.76F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.08F)), PartPose.ZERO);
        waist.addOrReplaceChild("sash_r", CubeListBuilder.create()
                .texOffs(76, 34).addBox(-3.23F, -1.59F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F))
                .texOffs(79, 25).addBox(-2.68F, 0.0F, -0.55F, 2.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)),
                PartPose.offsetAndRotation(0.0F, 10.25F, 4.85F, 0.3316F, 0.0F, 0.3142F));
        waist.addOrReplaceChild("sash_l", CubeListBuilder.create()
                .texOffs(85, 34).addBox(0.23F, -1.59F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F))
                .texOffs(100, 25).addBox(0.68F, 0.0F, -0.55F, 2.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)),
                PartPose.offsetAndRotation(0.0F, 10.25F, 4.85F, 0.3316F, 0.0F, -0.3142F));
        PartDefinition dress = waist.addOrReplaceChild("dress", CubeListBuilder.create(), PartPose.offset(0.0F, 12.0F, 0.0F));
        for (int i = 0; i < 12; i++) {
            float angle = (float) (Math.PI * i / 6);
            float side = (float) Math.sin(angle);
            float radius = 5.8F + 0.55F * side * side;
            PartDefinition fold = dress.addOrReplaceChild("fold_" + i, CubeListBuilder.create(),
                    PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, angle, 0.0F));
            PartDefinition flare = fold.addOrReplaceChild("flare_" + i, CubeListBuilder.create(),
                    PartPose.offsetAndRotation(0.0F, 0.0F, radius, 0.4014F, 0.0F, 0.0F));
            flare.addOrReplaceChild("pleat_" + i, CubeListBuilder.create()
                    .texOffs(47, 16).addBox(-1.0F, -8.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.2195F))
                    .texOffs(119, 41).addBox(-1.0F, -3.1F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.28F)),
                    PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));
        }

        PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(-1.9F, 12.0F, 0.0F));
        right_leg.addOrReplaceChild("leg_armor_r", CubeListBuilder.create(), PartPose.ZERO);
        right_leg.addOrReplaceChild("boot_r", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-2.0F, 4.35F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.27F))
                .texOffs(25, 34).addBox(-2.0F, 4.76F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.3F))
                .texOffs(0, 56).addBox(-2.0F, 9.97F, -2.03F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.32F))
                .texOffs(84, 41).addBox(-2.84F, 5.02F, -1.56F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.22F)), PartPose.ZERO);
        partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-3.0F, -2.15F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.54F))
                .texOffs(107, 25).addBox(-3.0F, 1.62F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.35F)), PartPose.offset(-5.0F, 2.0F, 0.0F));

        PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(1.9F, 12.0F, 0.0F));
        left_leg.addOrReplaceChild("leg_armor_l", CubeListBuilder.create(), PartPose.ZERO);
        left_leg.addOrReplaceChild("boot_l", CubeListBuilder.create()
                .texOffs(75, 0).addBox(-2.0F, 4.35F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.28F))
                .texOffs(59, 34).addBox(-2.0F, 4.76F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.31F))
                .texOffs(17, 56).addBox(-2.0F, 9.97F, -2.03F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.33F))
                .texOffs(112, 41).addBox(1.84F, 5.02F, -1.56F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.22F)), PartPose.ZERO);
        partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(109, 0).addBox(-1.0F, -2.15F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.54F))
                .texOffs(42, 34).addBox(-1.0F, 1.62F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.35F)), PartPose.offset(5.0F, 2.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }
}
