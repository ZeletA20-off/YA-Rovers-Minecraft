package ru.yandexrovers.client;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

public class RoverModel<T extends Entity> extends HierarchicalModel<T> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
        ResourceLocation.fromNamespaceAndPath("yandexrovers", "rover"), "main");
    private final ModelPart root;
    private final ModelPart[] wheels = new ModelPart[6];

    public RoverModel(ModelPart root) {
        this.root = root;
        ModelPart group = root.getChild("wheels");
        int i = 0;
        for (int side : new int[]{-1, 1})
            for (int z : new int[]{-7, 0, 7})
                this.wheels[i++] = group.getChild("wheel_" + side + "_" + z);
    }

    @Override public ModelPart root() { return this.root; }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0)
            .addBox(-6.0F, -13.0F, -10.0F, 12.0F, 10.0F, 20.0F),
            PartPose.offset(0.0F, 19.0F, 0.0F));
        root.addOrReplaceChild("lid", CubeListBuilder.create().texOffs(64, 0)
            .addBox(-5.5F, -15.0F, -8.0F, 11.0F, 2.0F, 16.0F),
            PartPose.offset(0.0F, 19.0F, 0.0F));

        PartDefinition wheelGroup = root.addOrReplaceChild("wheels", CubeListBuilder.create(),
            PartPose.offset(0.0F, 21.0F, 0.0F));
        for (int side : new int[]{-1, 1}) {
            for (int z : new int[]{-7, 0, 7}) {
                wheelGroup.addOrReplaceChild("wheel_" + side + "_" + z,
                    CubeListBuilder.create().texOffs(64, 24)
                        .addBox(-1.5F, -3.0F, -3.0F, 3.0F, 6.0F, 6.0F),
                    PartPose.offset(side * 7.0F, 0.0F, z));
            }
        }

        PartDefinition sensors = root.addOrReplaceChild("sensors", CubeListBuilder.create(),
            PartPose.offset(0.0F, 19.0F, 0.0F));
        sensors.addOrReplaceChild("lid_sensor",
            CubeListBuilder.create().texOffs(84, 24).addBox(-2.0F, -13.0F, -9.0F, 4.0F, 1.0F, 2.0F),
            PartPose.ZERO);
        sensors.addOrReplaceChild("left_sensor",
            CubeListBuilder.create().texOffs(96, 24).addBox(-4.0F, -11.0F, -10.5F, 2.0F, 2.0F, 1.0F),
            PartPose.ZERO);
        sensors.addOrReplaceChild("right_sensor",
            CubeListBuilder.create().texOffs(104, 24).addBox(2.0F, -11.0F, -10.5F, 2.0F, 2.0F, 1.0F),
            PartPose.ZERO);
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override public void setupAnim(T entity, float limbSwing, float limbSwingAmount,
        float ageInTicks, float netHeadYaw, float headPitch) {
        float spin = entity.getDeltaMovement().horizontalDistanceSqr() > 0.0001D ? ageInTicks * 0.8F : 0.0F;
        for (ModelPart wheel : this.wheels) wheel.xRot = spin;
    }
}