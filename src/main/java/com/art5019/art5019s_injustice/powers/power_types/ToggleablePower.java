package com.art5019.art5019s_injustice.powers.power_types;

import com.art5019.art5019s_injustice.powers.CooldownAnswer;
import com.art5019.art5019s_injustice.powers.CooldownType;
import com.art5019.art5019s_injustice.powers.booster.PowerTypeBooster;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

public abstract class ToggleablePower extends PowerType {
    private int duration;

    public ToggleablePower(String defaultTranslatable, Identifier defaultIconSource, String defaultDescription) {
        super(defaultTranslatable, defaultIconSource, defaultDescription);
    }

    public abstract void tick(ServerPlayer serverPlayer);

    @Override
    public CooldownAnswer use(ServerPlayer serverPlayer, boolean alreadyActive) {
        if(alreadyActive) {
            return new CooldownAnswer(0, CooldownType.USE_WRAPPER,false);
        }
        return new CooldownAnswer(0, CooldownType.USE_WRAPPER,true);
    }
}
