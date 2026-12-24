package com.art5019.art5019s_injustice.powers.power_types;

import com.art5019.art5019s_injustice.powers.CooldownAnswer;
import com.art5019.art5019s_injustice.powers.CooldownType;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

public abstract class ToggleableTickablePower extends ToggleablePower {
    private int duration;

    public ToggleableTickablePower(String defaultTranslatable, Identifier defaultIconSource, String defaultDescription) {
        super(defaultTranslatable, defaultIconSource, defaultDescription);
    }

    public abstract void tick(ServerPlayer serverPlayer);

}
