package com.art5019.art5019s_injustice.powers.power_types;

import com.art5019.art5019s_injustice.data.emissors.ColdZoneEmissor;
import com.art5019.art5019s_injustice.data.emissors.MistEmissor;
import net.minecraft.resources.Identifier;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

public class RevokeColdZone extends RevokeEmissor{
    public RevokeColdZone(String defaultTranslatable, Identifier defaultIconSource, String defaultDescription, int searchRadius, int radius) {
        super(defaultTranslatable, defaultIconSource, defaultDescription, searchRadius, radius, ColdZoneEmissor.class);
    }

    public RevokeColdZone(int searchRadius, int radius) {
        super("art5019sinjustice.powertype.revoke_cold_zone.name",
                Identifier.fromNamespaceAndPath(MODID,""),
                "art5019sinjustice.powertype.revoke_cold_zone.description",
                searchRadius, radius, ColdZoneEmissor.class);
    }
}
