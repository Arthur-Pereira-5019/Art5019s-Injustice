package com.art5019.art5019s_injustice.powers.power_types.abstractions;

import com.art5019.art5019s_injustice.powers.CooldownAnswer;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

public abstract class SelectablePowerType extends PowerTypeArchetype {
    public SelectablePowerType(String defaultTranslatable, Identifier defaultIconSource, String defaultDescription) {
        super(defaultTranslatable, defaultDescription, defaultIconSource);
    }

    public SelectablePowerType(String name) {
        super(name);
    }

    public abstract CooldownAnswer use(ServerPlayer serverPlayer, boolean alreadyActive);

}
