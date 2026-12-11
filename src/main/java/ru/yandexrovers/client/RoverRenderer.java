package ru.yandexrovers.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;
import ru.yandexrovers.CompanionRoverEntity;
import ru.yandexrovers.DeliveryRoverEntity;

public class RoverRenderer<T extends Mob> extends MobRenderer<T, RoverModel<T>> {
    private static final ResourceLocation TEXTURE =
        ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/white_concrete.png");

    public RoverRenderer(EntityRendererProvider.Context context) {
        super(context, new RoverModel<>(context.bakeLayer(RoverModel.LAYER)), 0.35F);
    }

    @Override
    public ResourceLocation getTextureLocation(T entity) {
        return TEXTURE;
    }
}
