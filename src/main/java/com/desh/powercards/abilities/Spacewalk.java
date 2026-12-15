package com.desh.powercards.abilities;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

public class Spacewalk extends Ability {
    public Spacewalk() {
        super("ability.powercards.spacewalk");
    }

    @Override
    public void cast(ServerPlayer player, int power) {
        player.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 60, 2*(power-1)));
    }
}
