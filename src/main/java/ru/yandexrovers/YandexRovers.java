package ru.yandexrovers;

import net.neoforged.fml.common.Mod;
import net.neoforged.bus.api.IEventBus;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@Mod(YandexRovers.MOD_ID)
public final class YandexRovers {
    public static final String MOD_ID = "yandexrovers";

    public YandexRovers(IEventBus modBus) {
        ModEntities.ENTITY_TYPES.register(modBus);
        ModItems.ITEMS.register(modBus);
        ModBlocks.BLOCKS.register(modBus);
        modBus.addListener(this::addCreative);
        modBus.addListener(this::registerAttributes);
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.DELIVERY_ROVER.get(), DeliveryRoverEntity.createAttributes().build());
        event.put(ModEntities.COMPANION_ROVER.get(), CompanionRoverEntity.createAttributes().build());
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.ROVER_SPAWN_EGG);
            event.accept(ModItems.COMPANION_ROVER_SPAWN_EGG);
            event.accept(ModItems.DELIVERY_PACKAGE);
        }
        if (event.getTabKey() == CreativeModeTabs.REDSTONE_BLOCKS) {
            event.accept(ModBlocks.CHARGING_STATION_ITEM);
        }
    }
}
