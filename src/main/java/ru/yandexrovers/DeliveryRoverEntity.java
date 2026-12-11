package ru.yandexrovers;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.phys.Vec3;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

public class DeliveryRoverEntity extends Mob {
    private static final EntityDataAccessor<Boolean> ACTIVE =
        SynchedEntityData.defineId(DeliveryRoverEntity.class, EntityDataSerializers.BOOLEAN);
    private final SimpleContainer cargo = new SimpleContainer(9);

    public DeliveryRoverEntity(EntityType<? extends Mob> type, Level level) {
        super(type, level);
        this.setNoGravity(false);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ACTIVE, false);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
            .add(Attributes.MAX_HEALTH, 20.0D)
            .add(Attributes.MOVEMENT_SPEED, 0.22D)
            .add(Attributes.STEP_HEIGHT, 0.6D);
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (!level().isClientSide && held.is(ModItems.DELIVERY_PACKAGE.get())) {
            if (cargo.canAddItem(held)) {
                cargo.addItem(held.copyWithCount(1));
                held.shrink(1);
                level().playSound(null, blockPosition(), SoundEvents.BUNDLE_INSERT, SoundSource.BLOCKS, 0.8F, 1.1F);
                return InteractionResult.CONSUME;
            }
        }
        if (!level().isClientSide && player.isShiftKeyDown()) {
            player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                "Cargo UI is coming in the next milestone."), true);
            return InteractionResult.CONSUME;
        }
        if (!level().isClientSide) {
            this.setTarget(null);
            this.setYRot(player.getYRot());
            this.getNavigation().stop();
            this.setAggressive(false);
            this.setDeltaMovement(Vec3.ZERO);
            this.setNoAi(!this.isNoAi());
            this.entityData.set(ACTIVE, !this.isNoAi());
            level().playSound(null, blockPosition(), SoundEvents.LEVER_CLICK, SoundSource.NEUTRAL, 0.7F, 1.3F);
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    public SimpleContainer getCargo() { return cargo; }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("RoverActive", entityData.get(ACTIVE));
        tag.put("Cargo", cargo.createTag(level().registryAccess()));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        entityData.set(ACTIVE, tag.getBoolean("RoverActive"));
        cargo.fromTag(tag.getList("Cargo", 10), level().registryAccess());
    }

    @Override
    protected void registerGoals() {
        // Navigation and delivery AI goals will be added in the next implementation milestone.
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide && entityData.get(ACTIVE) && tickCount % 40 == 0) {
            level().playSound(null, blockPosition(), SoundEvents.NOTE_BLOCK_BIT.value(),
                SoundSource.NEUTRAL, 0.12F, 1.7F);
        }
    }
}
