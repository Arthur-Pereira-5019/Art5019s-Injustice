package com.art5019.art5019s_injustice.powers.power_types.resistances;

import com.art5019.art5019s_injustice.powers.power_types.abstractions.PassivePowerType;
import net.minecraft.resources.Identifier;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

public class ColdResistance extends PassivePowerType {
    public ColdResistance() {
        super("art5019sinjustice.powertype.cold_resistance.name",
                "art5019sinjustice.powertype.cold_resistance.description",
                Identifier.fromNamespaceAndPath(MODID,""));
    }

    public ColdResistance(String defaultTranslatable, Identifier defaultIconSource, String defaultDescription, int intensity) {
        super(defaultTranslatable, defaultDescription, defaultIconSource);
    }

    /*@Override
    public void tick(ServerPlayer serverPlayer) {
        int f = serverPlayer.getTicksFrozen();
        if(f > 1) {
            serverPlayer.canFreeze()
            serverPlayer.setTicksFrozen(serverPlayer.getTicksFrozen() - f);
        }
    }*/
}
