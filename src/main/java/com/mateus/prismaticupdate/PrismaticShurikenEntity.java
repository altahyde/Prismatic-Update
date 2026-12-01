package com.mateus.prismaticupdate;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

public class PrismaticShurikenEntity extends ThrowableItemProjectile {

    private static final float DAMAGE = 6.0F;
    private static final int MAX_FLIGHT_TICKS = 40;
    private static final double RETURN_SPEED = 1.3;

    private static final EntityDataAccessor<Boolean> RETURNING =
            SynchedEntityData.defineId(PrismaticShurikenEntity.class, EntityDataSerializers.BOOLEAN);

    private boolean returnItem = true;

    public PrismaticShurikenEntity(EntityType<PrismaticShurikenEntity> type, Level level) {
        super(type, level);
    }

    public PrismaticShurikenEntity(Level level, LivingEntity owner) {
        super(ModEntities.PRISMATIC_SHURIKEN.get(), owner, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(RETURNING, false);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.PRISMATIC_SHURIKEN.get();
    }

    public void setReturnItem(boolean returnItem) {
        this.returnItem = returnItem;
    }

    @Override
    public void tick() {
        if (entityData.get(RETURNING)) {
            if (level().isClientSide()) {
                tickReturningClient();
            } else {
                tickReturningServer();
            }
            return;
        }

        super.tick();
        if (!level().isClientSide() && tickCount >= MAX_FLIGHT_TICKS) {
            startReturning();
        }
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        if (!level().isClientSide()) {
            startReturning();
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        if (level().isClientSide()) {
            return;
        }

        Entity target = result.getEntity();
        if (target == getOwner()) {
            startReturning();
            return;
        }

        target.hurt(damageSources().thrown(this, getOwner()), DAMAGE);
        discard();
    }

    private void startReturning() {
        entityData.set(RETURNING, true);
        setNoGravity(true);
        setDeltaMovement(Vec3.ZERO);
    }

    private void tickReturningClient() {
        if (getOwner() instanceof Player player) {
            moveToward(player);
        }
    }

    private void tickReturningServer() {
        Entity owner = getOwner();
        if (!(owner instanceof Player player) || !player.isAlive()) {
            dropShuriken();
            return;
        }

        Vec3 toPlayer = player.getEyePosition().subtract(position());
        if (toPlayer.lengthSqr() < 1.0) {
            if (returnItem) {
                ItemStack returned = new ItemStack(ModItems.PRISMATIC_SHURIKEN.get());
                if (!player.getInventory().add(returned)) {
                    player.drop(returned, false);
                }
            }
            discard();
            return;
        }

        moveToward(player);
    }

    private void moveToward(Player player) {
        Vec3 toPlayer = player.getEyePosition().subtract(position());
        if (toPlayer.lengthSqr() < 1.0) {
            return;
        }
        Vec3 movement = toPlayer.normalize().scale(RETURN_SPEED);
        setDeltaMovement(movement);
        setPos(getX() + movement.x, getY() + movement.y, getZ() + movement.z);
    }

    private void dropShuriken() {
        if (returnItem && !level().isClientSide()) {
            spawnAtLocation(ModItems.PRISMATIC_SHURIKEN.get());
        }
        discard();
    }
}
