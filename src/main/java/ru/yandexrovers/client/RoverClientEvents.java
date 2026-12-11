package ru.yandexrovers.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import ru.yandexrovers.ModEntities;
import ru.yandexrovers.YandexRovers;

@EventBusSubscriber(modid = YandexRovers.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class RoverClientEvents {
    private RoverClientEvents() {}

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(RoverModel.LAYER, RoverModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.DELIVERY_ROVER.get(), context -> new RoverRenderer<>(context));
        event.registerEntityRenderer(ModEntities.COMPANION_ROVER.get(), context -> new RoverRenderer<>(context));
    }
}
