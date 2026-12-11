package com.desh.powercards.effects;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class EffectIdleHeal extends MobEffect {
    public EffectIdleHeal(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        if (entity.getPersistentData().getInt("combatTime") < 1 && entity.isAlive() && !entity.level().isClientSide()) {
            //entity.heal(0.04f*(amplifier+1)); // check for serverplayer so doesnt run on client
            entity.setHealth(Math.min(entity.getHealth()+0.04f*(amplifier+1), entity.getMaxHealth())); //ignore heal attributes
        }
        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplifier) {
        return (true);
    }
}
