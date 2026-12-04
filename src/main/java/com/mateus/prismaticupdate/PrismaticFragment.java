package com.mateus.prismaticupdate;

import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class PrismaticFragment extends Monster {

    private static final String OWNER_TAG = "ElementalOwner";
    private static final EntityDataAccessor<Integer> OWNER_ID =
            SynchedEntityData.defineId(PrismaticFragment.class, EntityDataSerializers.INT);

    private UUID ownerUuid;
    private int lastHurtTimestamp = -1;

    public PrismaticFragment(EntityType<? extends PrismaticFragment> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 12.0)
                .add(Attributes.ATTACK_DAMAGE, 1.0)
                .add(Attributes.MOVEMENT_SPEED, 0.32)
                .add(Attributes.FOLLOW_RANGE, 32.0);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(OWNER_ID, -1);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.2, true));
        goalSelector.addGoal(2, new FollowElementalGoal());
        goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 0.8));
        goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 8.0F));
        goalSelector.addGoal(5, new RandomLookAroundGoal(this));
    }

    public void setElementalOwner(PrismaticElemental owner) {
        ownerUuid = owner.getUUID();
        entityData.set(OWNER_ID, owner.getId());
    }

    private PrismaticElemental getElementalOwner() {
        Entity trackedOwner = level().getEntity(entityData.get(OWNER_ID));
        if (trackedOwner instanceof PrismaticElemental elemental) {
            return elemental;
        }

        if (ownerUuid != null && level() instanceof net.minecraft.server.level.ServerLevel serverLevel) {
            Entity savedOwner = serverLevel.getEntity(ownerUuid);
            if (savedOwner instanceof PrismaticElemental elemental) {
                entityData.set(OWNER_ID, elemental.getId());
                return elemental;
            }
        }
        return null;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide() || tickCount % 5 != 0) {
            return;
        }

        PrismaticElemental owner = getElementalOwner();
        if (owner == null || !owner.isAlive()) {
            discard();
            return;
        }

        int hurtTimestamp = owner.getLastHurtByMobTimestamp();
        if (hurtTimestamp != lastHurtTimestamp) {
            lastHurtTimestamp = hurtTimestamp;
            LivingEntity attacker = owner.getLastHurtByMob();
            if (attacker != null && attacker.isAlive() && attacker != this) {
                setTarget(attacker);
            }
        }
        if (getTarget() != null && !getTarget().isAlive()) {
            setTarget(null);
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (ownerUuid != null) {
            tag.putUUID(OWNER_TAG, ownerUuid);
        }
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.hasUUID(OWNER_TAG)) {
            ownerUuid = tag.getUUID(OWNER_TAG);
        }
    }

    private final class FollowElementalGoal extends Goal {
        @Override
        public boolean canUse() {
            PrismaticElemental owner = getElementalOwner();
            return owner != null && getTarget() == null && distanceToSqr(owner) > 9.0;
        }

        @Override
        public boolean canContinueToUse() {
            PrismaticElemental owner = getElementalOwner();
            return owner != null && getTarget() == null && distanceToSqr(owner) > 4.0;
        }

        @Override
        public void tick() {
            PrismaticElemental owner = getElementalOwner();
            if (owner != null) {
                getNavigation().moveTo(owner, 1.2);
            }
        }

        @Override
        public void stop() {
            getNavigation().stop();
        }
    }
}
