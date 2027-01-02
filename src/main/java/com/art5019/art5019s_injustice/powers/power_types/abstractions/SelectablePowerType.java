package com.art5019.art5019s_injustice.powers.power_types.abstractions;

import com.art5019.art5019s_injustice.powers.CooldownAnswer;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

public abstract class SelectablePowerType extends PowerTypeArchetype {
    public SelectablePowerType(String name) {
        super(name);
    }

    public SelectablePowerType(String name, Identifier defaultIconSource) {
        super(name, defaultIconSource);
    }

    public abstract CooldownAnswer use(ServerPlayer serverPlayer, boolean alreadyActive);

}
