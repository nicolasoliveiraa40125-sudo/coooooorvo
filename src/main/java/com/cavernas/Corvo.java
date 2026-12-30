package com.cavernas;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.ai.navigation.*;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.EntityMountEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

public class Corvo extends Espreitador {
    private boolean natural, segurando;
    private int tempo, recarga;

    public Corvo(EntityType<? extends Corvo> type, Level level) {
        super(type, level);
        moveControl = new FlyingMoveControl(this, 20, false);
    }

    @Override protected PathNavigation createNavigation(Level level) { return new FlyingPathNavigation(this, level); }

    @Override protected void registerGoals() {
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.2D, true));
        goalSelector.addGoal(5, new WaterAvoidingRandomFlyingGoal(this, 1.0D));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 16F));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override int duracaoGolpe() { return 20; }

    // agarra o jogador a cada 12 s; no intervalo, bica
    @Override public boolean doHurtTarget(Entity alvo) {
        if (segurando) return false;
        if (recarga == 0 && alvo instanceof Player p && !p.isPassenger()) {
            move(MoverType.SELF, new Vec3(0, 2.2, 0));
            if (p.startRiding(this, true)) {
                segurando = true;
                tempo = 0;
                recarga = 240;
                playSound(SoundEvents.PHANTOM_SWOOP, 2F, 0.6F);
                return true;
            }
        }
        return super.doHurtTarget(alvo);
    }

    @Override public void aiStep() {
        if (!level().isClientSide) {
            if (recarga > 0) recarga--;
            if (segurando) {
                tempo++;
                getNavigation().stop();
                setDeltaMovement(0, 0.4, 0);
                // 40 ticks = cerca de 16 blocos, ou solta antes se bater no teto
                if (!isVehicle() || tempo >= 40 || (tempo > 5 && verticalCollision)) {
                    segurando = false;
                    ejectPassengers();
                }
            } else if (natural && level().isDay()) {
                discard();
                return;
            }
        }
        super.aiStep();
    }

    @Override protected void positionRider(Entity p, Entity.MoveFunction mover) {
        if (hasPassenger(p)) mover.accept(p, getX(), getY() - p.getBbHeight() - 0.1, getZ());
    }

    @Override public boolean shouldRiderSit() { return false; }
    @Override public Vec3 getDismountLocationForPassenger(LivingEntity p) { return new Vec3(getX(), getY() - 2, getZ()); }
    @Override public boolean causeFallDamage(float d, float m, DamageSource s) { return false; }
    @Override protected void checkFallDamage(double y, boolean chao, BlockState estado, BlockPos pos) { }

    @Override public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance d, MobSpawnType motivo, SpawnGroupData g, CompoundTag tag) {
        natural = motivo == MobSpawnType.NATURAL;
        return super.finalizeSpawn(level, d, motivo, g, tag);
    }

    @Override public void addAdditionalSaveData(CompoundTag tag) { super.addAdditionalSaveData(tag); tag.putBoolean("Natural", natural); }
    @Override public void readAdditionalSaveData(CompoundTag tag) { super.readAdditionalSaveData(tag); natural = tag.getBoolean("Natural"); }

    public static boolean noite(EntityType<Corvo> type, ServerLevelAccessor level, MobSpawnType motivo, BlockPos pos, RandomSource random) {
        return level.getLevel().isNight() && level.canSeeSky(pos) && random.nextInt(4) == 0
            && Monster.checkMonsterSpawnRules(type, level, motivo, pos, random);
    }

    // impede descer com Shift enquanto esta agarrado
    @Mod.EventBusSubscriber(modid = Cavernas.ID)
    public static class Eventos {
        @SubscribeEvent public static void desmontar(EntityMountEvent e) {
            if (e.isDismounting() && e.getEntityBeingMounted() instanceof Corvo c && c.segurando && c.isAlive() && e.getEntityMounting().isAlive())
                e.setCanceled(true);
        }
    }
}
