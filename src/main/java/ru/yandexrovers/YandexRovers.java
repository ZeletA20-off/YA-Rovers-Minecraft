package ru.yandexrovers;

import net.neoforged.fml.common.Mod;
import net.neoforged.bus.api.IEventBus;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@Mod(YandexRovers.MOD_ID)
public final class YandexRovers {
    public static final String MOD_ID = "yandexrovers";
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ROVERS_TAB =
        CREATIVE_TABS.register("rovers", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.yandexrovers.rovers"))
            .icon(() -> new ItemStack(ModItems.ROVER_SPAWN_EGG.get()))
            .displayItems((parameters, output) -> {
                output.accept(ModItems.ROVER_SPAWN_EGG.get());
                output.accept(ModItems.COMPANION_ROVER_SPAWN_EGG.get());
                output.accept(ModItems.DELIVERY_PACKAGE.get());
                output.accept(ModBlocks.CHARGING_STATION_ITEM.get());
            }).build());

    public YandexRovers(IEventBus modBus) {
        ModEntities.ENTITY_TYPES.register(modBus);
        ModItems.ITEMS.register(modBus);
        ModBlocks.BLOCKS.register(modBus);
        CREATIVE_TABS.register(modBus);
        modBus.addListener(this::registerAttributes);
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.DELIVERY_ROVER.get(), DeliveryRoverEntity.createAttributes().build());
        event.put(ModEntities.COMPANION_ROVER.get(), CompanionRoverEntity.createAttributes().build());
    }
}