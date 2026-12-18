package com.art5019.art5019s_injustice.powers.power_types;

import com.art5019.art5019s_injustice.powers.CooldownAnswer;
import com.art5019.art5019s_injustice.powers.CooldownType;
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
            System.out.println("tá batendo aqui 1");
            return new CooldownAnswer(0, CooldownType.USE_WRAPPER,false);
        }
        System.out.println("tá batendo aqui 2");
        return new CooldownAnswer(0, CooldownType.USE_WRAPPER,true);
    }
}
