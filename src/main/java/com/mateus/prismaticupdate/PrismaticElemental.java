package com.mateus.prismaticupdate;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Vector3f;

public class PrismaticElemental extends Monster {

    // Conta quanto tempo está sem sol, para se dissipar
    private int dissipateTimer = 0;

    public PrismaticElemental(EntityType<? extends PrismaticElemental> type, Level level) {
        super(type, level);
    }

    // Atributos: vida, dano, velocidade...
    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 60.0)            // 30 corações
                .add(Attributes.ATTACK_DAMAGE, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 0.27)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.6)
                .add(Attributes.ARMOR, 6.0)
                .add(Attributes.FOLLOW_RANGE, 32.0);
    }

    // Comportamento: nadar, atacar de perto, passear e perseguir jogadores
    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0, false));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));

        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    // Regra de nascimento natural: só de dia e com céu aberto
    public static boolean checkSpawnRules(EntityType<PrismaticElemental> type, ServerLevelAccessor level,
                                          MobSpawnType spawnType, BlockPos pos, RandomSource random) {
        return level.getLevel().isDay()
                && level.canSeeSky(pos)
                && Mob.checkMobSpawnRules(type, level, spawnType, pos, random);
    }

    // Roda a cada tick
    @Override
    public void aiStep() {
        super.aiStep();

        // No cliente: partículas coloridas em volta do corpo
        if (level().isClientSide()) {
            if (random.nextInt(3) == 0) {
                int rgb = Mth.hsvToRgb(random.nextFloat(), 0.8F, 1.0F);
                Vector3f color = new Vector3f(
                        ((rgb >> 16) & 255) / 255.0F,
                        ((rgb >> 8) & 255) / 255.0F,
                        (rgb & 255) / 255.0F);
                level().addParticle(new DustParticleOptions(color, 1.0F),
                        getRandomX(0.6), getRandomY(), getRandomZ(0.6), 0.0, 0.02, 0.0);
            }
            return;
        }

        if (level() instanceof ServerLevel serverLevel) {
            spawnProtectionFragments(serverLevel);
        }

        // No servidor: à noite ele se dissipa (a não ser que tenha nome)
        if (!level().isDay() && !hasCustomName()) {
            dissipateTimer++;
            if (dissipateTimer > 60 + (getId() % 100)) {
                if (level() instanceof ServerLevel serverLevel) {
                    serverLevel.sendParticles(ParticleTypes.END_ROD,
                            getX(), getY() + 1.2, getZ(), 30, 0.4, 0.9, 0.4, 0.05);
                }
                discard();
            }
        } else {
            dissipateTimer = 0;
        }
    }

    private void spawnProtectionFragments(ServerLevel serverLevel) {
        if (getPersistentData().getBoolean("PrismaticFragmentsSpawned")) {
            return;
        }

        getPersistentData().putBoolean("PrismaticFragmentsSpawned", true);
        for (int i = 0; i < 2; i++) {
            PrismaticFragment fragment = new PrismaticFragment(ModEntities.PRISMATIC_FRAGMENT.get(), serverLevel);
            fragment.setElementalOwner(this);
            fragment.setPersistenceRequired();
            double offset = i == 0 ? -0.8 : 0.8;
            fragment.moveTo(getX() + offset, getY(), getZ() + offset, getYRot(), 0.0F);
            serverLevel.addFreshEntity(fragment);
        }
    }

    // Sons cristalinos, usando os da ametista
    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.AMETHYST_BLOCK_CHIME;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return SoundEvents.AMETHYST_BLOCK_HIT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.AMETHYST_BLOCK_BREAK;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        playSound(SoundEvents.AMETHYST_BLOCK_STEP, 0.15F, 1.0F);
    }
}