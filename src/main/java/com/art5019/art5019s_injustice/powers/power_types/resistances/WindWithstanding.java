package com.art5019.art5019s_injustice.powers.power_types.resistances;

import com.art5019.art5019s_injustice.powers.CooldownAnswer;
import com.art5019.art5019s_injustice.powers.CooldownType;
import com.art5019.art5019s_injustice.powers.booster.PowerTypeBooster;
import com.art5019.art5019s_injustice.powers.power_types.PassivePowerType;
import com.art5019.art5019s_injustice.powers.power_types.SelectablePowerType;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

public class WindWithstanding extends PassivePowerType {
    private int intensity;

    public WindWithstanding(int intensity) {
        this.intensity = intensity;
        super("art5019sinjustice.powertype.wind_withstanding.name",
                "art5019sinjustice.powertype.wind_withstanding.description",
        Identifier.fromNamespaceAndPath(MODID,""));
    }

    public WindWithstanding(String defaultTranslatable, Identifier defaultIconSource, String defaultDescription, int intensity) {
        super(defaultTranslatable, defaultDescription, defaultIconSource);
        this.intensity = intensity;
    }

    public int getIntensity() {
        return intensity;
    }
}
