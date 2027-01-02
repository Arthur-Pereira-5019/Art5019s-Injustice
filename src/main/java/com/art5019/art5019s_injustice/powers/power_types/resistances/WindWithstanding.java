package com.art5019.art5019s_injustice.powers.power_types.resistances;

import com.art5019.art5019s_injustice.powers.power_types.abstractions.PassivePowerType;
import net.minecraft.resources.Identifier;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

public class WindWithstanding extends PassivePowerType {
    private int intensity;

    public WindWithstanding(int intensity) {
        this.intensity = intensity;
        super("wind_withstanding");
    }

    public int getIntensity() {
        return intensity;
    }
}
