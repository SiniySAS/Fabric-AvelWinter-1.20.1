package net.sas.avelwinter.entity.custom;

import net.minecraft.entity.AnimationState;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;
import net.sas.avelwinter.entity.ModEntities;
import net.sas.avelwinter.sound.ModSounds;
import org.jetbrains.annotations.Nullable;

public class BlueWolfEntity extends AnimalEntity {

    public final AnimationState idelAnimationState = new AnimationState();
    private int idelAnimationTimeout = 0;

    public BlueWolfEntity(EntityType<? extends AnimalEntity> entityType, World world) {
        super(entityType, world);
    }

    private void setupAnimationStates() {
        if (this.idelAnimationTimeout <= 0) {
            this.idelAnimationTimeout = this.random.nextInt(40) + 80;
            this.idelAnimationState.start(this.age);
        } else {
            this.idelAnimationTimeout--;
        }
    }

    @Override
    protected void updateLimbs(float posDelta) {
        float f = this.getPose() == EntityPose.STANDING ? Math.min(posDelta * 6.0f, 1.0f) : 0.0f;
        this.limbAnimator.updateLimbs(f,0.2f);
    }

    @Override
    public void tick(){
        super.tick();
        if(this.getWorld().isClient()) {
            setupAnimationStates();
        }
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new AnimalMateGoal(this, 1.5D));
        this.goalSelector.add(2,new TemptGoal(this,1.25D, Ingredient.ofItems(Items.BEETROOT),false));
        this.goalSelector.add(3,new FollowParentGoal(this, 1.25D));
        this.goalSelector.add(4,new WanderAroundFarGoal(this,1D));
        this.goalSelector.add(5,new LookAtEntityGoal(this, PlayerEntity.class,4F));
        this.goalSelector.add(6,new LookAroundGoal(this));
    }

    public static DefaultAttributeContainer.Builder createBlueWolfAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 8.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.3F)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 3);
    }


    @Override
    public @Nullable PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
        return ModEntities.BLUEWOLF.create(world);
    }

    @Override
    protected @Nullable SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.BLUEWOLF_GET_DAMAGE;
    }

    @Override
    protected @Nullable SoundEvent getDeathSound() {
        return ModSounds.BLUEWOLF_GET_DAMAGE;
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return ModSounds.BLUEWOLF_CLOSE;
    }


}
