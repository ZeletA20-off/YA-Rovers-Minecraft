package ru.yandexrovers.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.RenderType;

public class RoverModel<T extends Entity> extends EntityModel<T> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
        ResourceLocation.fromNamespaceAndPath("yandexrovers", "rover"), "main");

    private final ModelPart body;
    private final ModelPart lid;
    private final ModelPart wheels;
    private final ModelPart sensors;

    public RoverModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.lid = root.getChild("lid");
        this.wheels = root.getChild("wheels");
        this.sensors = root.getChild("sensors");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("body",
            CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, -4.0F, -10.0F, 12.0F, 5.0F, 20.0F),
            PartPose.offset(0.0F, 19.0F, 0.0F));

        root.addOrReplaceChild("lid",
            CubeListBuilder.create().texOffs(0, 0).addBox(-5.5F, -6.0F, -8.0F, 11.0F, 2.0F, 16.0F),
            PartPose.offset(0.0F, 19.0F, 0.0F));

        PartDefinition wheels = root.addOrReplaceChild("wheels", CubeListBuilder.create(), PartPose.offset(0.0F, 21.0F, 0.0F));
        for (int side : new int[]{-1, 1}) {
            for (int z : new int[]{-7, 0, 7}) {
                wheels.addOrReplaceChild("wheel_" + side + "_" + z,
                    CubeListBuilder.create().texOffs(0, 0).addBox(side < 0 ? -8.0F : 6.0F, -3.0F, z - 2.0F, 2.0F, 6.0F, 4.0F),
                    PartPose.ZERO);
            }
        }

        root.addOrReplaceChild("sensors",
            CubeListBuilder.create().texOffs(0, 0)
                .addBox(-2.0F, -7.0F, -9.0F, 4.0F, 1.0F, 2.0F)
                .addBox(-4.0F, -5.0F, -10.5F, 2.0F, 2.0F, 1.0F)
                .addBox(2.0F, -5.0F, -10.5F, 2.0F, 2.0F, 1.0F),
            PartPose.offset(0.0F, 19.0F, 0.0F));

        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        this.body.xRot = 0.0F;
        this.lid.xRot = 0.0F;
        this.wheels.getAllParts().forEach(part -> {
            part.xRot = entity.getDeltaMovement().horizontalDistanceSqr() > 0.0001D
                ? (float) (ageInTicks * 0.8F) : 0.0F;
        });
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer ignored, int packedLight,
                               int packedOverlay, int color) {
        this.body.render(poseStack, net.minecraft.client.renderer.MultiBufferSource.immediate(
            new com.mojang.blaze3d.vertex.BufferBuilder(256)), packedLight, packedOverlay);
        super.renderToBuffer(poseStack, ignored, packedLight, packedOverlay, color);
    }
}
