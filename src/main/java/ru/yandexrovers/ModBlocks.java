package ru.yandexrovers;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.item.BlockItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(YandexRovers.MOD_ID);
    public static final DeferredBlock<Block> CHARGING_STATION =
        BLOCKS.registerSimpleBlock("charging_station", BlockBehaviour.Properties.of().strength(2.0F));
    public static final DeferredItem<BlockItem> CHARGING_STATION_ITEM =
        ModItems.ITEMS.register("charging_station", () -> new BlockItem(CHARGING_STATION.get(), new net.minecraft.world.item.Item.Properties()));
    private ModBlocks() {}
}
