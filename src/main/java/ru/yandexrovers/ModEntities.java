package ru.yandexrovers;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
        DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, YandexRovers.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<DeliveryRoverEntity>> DELIVERY_ROVER =
        ENTITY_TYPES.register("delivery_rover", () ->
            EntityType.Builder.<DeliveryRoverEntity>of(DeliveryRoverEntity::new, MobCategory.MISC)
                .sized(0.95F, 0.8F).clientTrackingRange(10).updateInterval(3).build("delivery_rover"));

    public static final DeferredHolder<EntityType<?>, EntityType<CompanionRoverEntity>> COMPANION_ROVER =
        ENTITY_TYPES.register("companion_rover", () ->
            EntityType.Builder.<CompanionRoverEntity>of(CompanionRoverEntity::new, MobCategory.CREATURE)
                .sized(0.95F, 0.8F).clientTrackingRange(10).updateInterval(3).build("companion_rover"));

    private ModEntities() {}
}
