package com.mateus.prismaticupdate;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class PrismaticFlashbangEntity extends ThrowableItemProjectile {

    private static final double MAX_RANGE_SQR = 100.0 * 100.0;
    private static final double MIN_LOOK_DOT = 0.5;
    private static final int FUSE_TICKS = 40;
    private static final int BLINDNESS_TICKS = 80;

    private boolean detonated;

    public PrismaticFlashbangEntity(EntityType<PrismaticFlashbangEntity> type, Level level) {
        super(type, level);
    }

    public PrismaticFlashbangEntity(Level level, LivingEntity owner) {
        super(ModEntities.PRISMATIC_FLASHBANG.get(), owner, level);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.PRISMATIC_FLASHBANG.get();
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide() && tickCount >= FUSE_TICKS) {
            detonate();
        }
    }

    @Override
    protected void onHitEntity(net.minecraft.world.phys.EntityHitResult result) {
        if (!level().isClientSide()) {
            detonate();
        }
    }

    @Override
    protected void onHitBlock(net.minecraft.world.phys.BlockHitResult result) {
        if (!level().isClientSide()) {
            detonate();
        }
    }

    private void detonate() {
        if (detonated) {
            return;
        }
        detonated = true;

        if (level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.FLASH, getX(), getY(), getZ(), 1, 0.0, 0.0, 0.0, 0.0);
            level().playSound(null, getX(), getY(), getZ(),
                    SoundEvents.GENERIC_EXPLODE.value(), SoundSource.PLAYERS, 1.0F, 1.5F);

            AABB area = getBoundingBox().inflate(100.0);
            Entity owner = getOwner();
            for (LivingEntity target : serverLevel.getEntitiesOfClass(
                    LivingEntity.class, area,
                    entity -> entity.isAlive()
                            && !entity.isSpectator()
                            && (entity instanceof Mob || entity instanceof Player))) {
                if (target == owner || target.distanceToSqr(this) > MAX_RANGE_SQR || !hasLineOfSight(target)) {
                    continue;
                }

                Vec3 toFlashbang = position().subtract(target.getEyePosition());
                double distanceSqr = toFlashbang.lengthSqr();
                if (distanceSqr < 1.0E-6) {
                    continue;
                }
                double lookDot = target.getViewVector(1.0F).normalize()
                        .dot(toFlashbang.scale(1.0 / Math.sqrt(distanceSqr)));
                if (lookDot >= MIN_LOOK_DOT) {
                    target.addEffect(new MobEffectInstance(
                            MobEffects.BLINDNESS, BLINDNESS_TICKS, 0, false, false, true));
                }
            }
        }

        discard();
    }

    private boolean hasLineOfSight(LivingEntity target) {
        Vec3 from = target.getEyePosition();
        Vec3 to = getBoundingBox().getCenter();
        return level().clip(new ClipContext(
                from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, target))
                .getType() == HitResult.Type.MISS;
    }
}
