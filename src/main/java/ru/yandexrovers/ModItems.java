package ru.yandexrovers;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(YandexRovers.MOD_ID);

    public static final DeferredItem<Item> DELIVERY_PACKAGE =
        ITEMS.registerSimpleItem("delivery_package", new Item.Properties().stacksTo(16));

    // Spawn egg is registered through the normal item registry; entity binding is resolved by the entity type.
    public static final DeferredItem<Item> ROVER_SPAWN_EGG =
        ITEMS.register("rover_spawn_egg", () -> new SpawnEggItem(ModEntities.DELIVERY_ROVER.get(),
            0xF5C400, 0x333333, new Item.Properties()));
    private ModItems() {}
}
