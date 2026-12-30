package com.cavernas;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.*;
import net.minecraft.world.level.Level;

public class EspreitadorPai extends Espreitador {
    private boolean invocou;
    int rugidoTick;

    @Override public void aiStep() {
        super.aiStep();
        if (rugidoTick > 0) rugidoTick--;
    }

    @Override public void handleEntityEvent(byte id) {
        if (id == 61) rugidoTick = 40; else super.handleEntityEvent(id);
    }

    public EspreitadorPai(EntityType<? extends EspreitadorPai> type, Level level) { super(type, level); }

    @Override public boolean doHurtTarget(Entity alvo) {
        return rugidoTick == 0 && super.doHurtTarget(alvo);
    }

    @Override protected void customServerAiStep() {
        super.customServerAiStep();
        if (rugidoTick > 0) getNavigation().stop();
        if (invocou || getTarget() == null || !(level() instanceof ServerLevel server)) return;
        invocou = true;
        server.broadcastEntityEvent(this, (byte) 61);
        rugidoTick = 40;
        for (int i = 0; i < 2; i++) {
            Espreitador filho = Cavernas.FILHOTE.get().create(server);
            if (filho == null) continue;
            filho.moveTo(getX() + (i == 0 ? -1.5 : 1.5), getY(), getZ(), getYRot(), 0);
            if (!server.noCollision(filho)) filho.moveTo(getX(), getY(), getZ(), getYRot(), 0);
            filho.finalizeSpawn(server, server.getCurrentDifficultyAt(blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
            filho.setTarget(getTarget());
            server.addFreshEntity(filho);
        }
        playSound(SoundEvents.RAVAGER_ROAR, 1.5F, 0.7F);
    }

    @Override public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Invocou", invocou);
    }

    @Override public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        invocou = tag.getBoolean("Invocou");
    }
}
