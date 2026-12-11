package ru.yandexrovers;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

public class CompanionRoverEntity extends TamableAnimal {
    public CompanionRoverEntity(EntityType<? extends TamableAnimal> type, Level level) {
        super(type, level);
        this.setPersistenceRequired();
    }

    public static net.minecraft.world.entity.ai.attributes.AttributeSupplier.Builder createAttributes() {
        return net.minecraft.world.entity.Mob.createMobAttributes()
            .add(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH, 16.0D)
            .add(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED, 0.26D)
            .add(net.minecraft.world.entity.ai.attributes.Attributes.STEP_HEIGHT, 0.6D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new net.minecraft.world.entity.ai.goal.Goal() {
            { this.setFlags(java.util.EnumSet.of(Flag.MOVE, Flag.JUMP)); }
            @Override public boolean canUse() { return CompanionRoverEntity.this.isOrderedToSit(); }
            @Override public boolean canContinueToUse() { return CompanionRoverEntity.this.isOrderedToSit(); }
            @Override public void tick() { CompanionRoverEntity.this.getNavigation().stop(); }
        });
        this.goalSelector.addGoal(2, new FollowOwnerGoal(this, 1.1D, 5.0F, 2.0F));
        this.goalSelector.addGoal(3, new RandomStrollGoal(this, 0.75D));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (this.level().isClientSide) {
            return InteractionResult.SUCCESS;
        }

        if (!this.isTame()) {
            this.tame(player);
            this.setOrderedToSit(false);
            this.level().playSound(null, this.blockPosition(), SoundEvents.PLAYER_LEVELUP,
                SoundSource.NEUTRAL, 0.5F, 1.4F);
            player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                "Ровер-компаньон теперь следует за вами! ПКМ — остановить или продолжить."), true);
            return InteractionResult.CONSUME;
        }

        if (this.isOwnedBy(player)) {
            this.setOrderedToSit(!this.isOrderedToSit());
            this.getNavigation().stop();
            this.level().playSound(null, this.blockPosition(), SoundEvents.LEVER_CLICK,
                SoundSource.NEUTRAL, 0.6F, this.isOrderedToSit() ? 0.8F : 1.2F);
            player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                this.isOrderedToSit() ? "Ровер ждёт здесь." : "Ровер снова следует за вами."), true);
            return InteractionResult.CONSUME;
        }

        return InteractionResult.PASS;
    }

    @Override
    public boolean isFood(net.minecraft.world.item.ItemStack stack) {
        return false;
    }

    @Override
    public net.minecraft.world.entity.AgeableMob getBreedOffspring(
            net.minecraft.server.level.ServerLevel level,
            net.minecraft.world.entity.AgeableMob otherParent) {
        return null;
    }
}
