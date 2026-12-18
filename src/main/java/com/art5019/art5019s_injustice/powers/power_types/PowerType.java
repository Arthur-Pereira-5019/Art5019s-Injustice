package com.art5019.art5019s_injustice.powers.power_types;

import com.art5019.art5019s_injustice.powers.CooldownAnswer;
import com.art5019.art5019s_injustice.powers.booster.PowerTypeBooster;
import com.art5019.art5019s_injustice.powers.conditions.Condition;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;

import java.util.List;
import java.util.Optional;

public abstract class PowerType {
    private final String defaultTranslatable;
    private final String defaultDescription;
    private final Identifier defaultIconSource;

    public PowerType(String defaultTranslatable, Identifier defaultIconSource, String defaultDescription) {
        this.defaultTranslatable = defaultTranslatable;
        this.defaultIconSource = defaultIconSource;
        this.defaultDescription = defaultDescription;
    }


    public String getDefaultDescription() {
        return defaultDescription;
    }

    public Identifier getDefaultIconSource() {
        return defaultIconSource;
    }

    public String getDefaultTranslatable() {
        return defaultTranslatable;
    }

    public abstract CooldownAnswer use(ServerPlayer serverPlayer);

    public CooldownAnswer use(ServerPlayer serverPlayer, boolean alreadyActive) {
        return use(serverPlayer);
    }

    public abstract PowerTypeBooster getBooster();

    public boolean isPassive() {
        return false;
    }

}
