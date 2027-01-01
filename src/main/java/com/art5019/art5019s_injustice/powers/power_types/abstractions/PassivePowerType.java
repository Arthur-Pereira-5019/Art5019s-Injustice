package com.art5019.art5019s_injustice.powers.power_types.abstractions;

import com.art5019.art5019s_injustice.powers.booster.EmptyPowerBooster;
import com.art5019.art5019s_injustice.powers.booster.PowerTypeBooster;
import net.minecraft.resources.Identifier;

public class PassivePowerType extends PowerTypeArchetype{
    public PassivePowerType(String defaultTranslatable, String defaultDescription, Identifier defaultIconSource) {
        super(defaultTranslatable, defaultDescription, defaultIconSource);
    }

    public PassivePowerType(String name) {
        super(name);
    }

    @Override
    public PowerTypeBooster getBooster() {
        return new EmptyPowerBooster();
    }
}
