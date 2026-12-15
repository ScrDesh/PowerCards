package com.desh.powercards.abilities;

import net.minecraft.server.level.ServerPlayer;

public abstract class Ability {
    private final String key;

    protected Ability(String key) {
        this.key = key;
    }

    public String getKey() {return key;}

    public abstract void cast(ServerPlayer player, int power);
}
