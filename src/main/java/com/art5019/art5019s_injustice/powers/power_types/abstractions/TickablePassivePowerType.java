package com.art5019.art5019s_injustice.powers.power_types.abstractions;

import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

public abstract class TickablePassivePowerType extends PassivePowerType{
    public TickablePassivePowerType(String defaultTranslatable, String defaultDescription, Identifier defaultIconSource) {
        super(defaultTranslatable, defaultDescription, defaultIconSource);
    }
    
    public abstract void tick(ServerPlayer serverPlayer);
}
