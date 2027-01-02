package com.art5019.art5019s_injustice.powers.power_types.abstractions;

import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

public abstract class ToggleableTickablePower extends ToggleablePower {
    public ToggleableTickablePower(String name) {
        super(name);
    }

    public abstract void tick(ServerPlayer serverPlayer);

}
