package com.art5019.art5019s_injustice.powers.power_types.emissor_summoning;

import com.art5019.art5019s_injustice.data.emissors.TornadoEmissor;
import com.art5019.art5019s_injustice.data.emissors.VortexEmissor;
import net.minecraft.resources.Identifier;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

public class RevokeVortex extends RevokeEmissor {
    public RevokeVortex(String defaultTranslatable, Identifier defaultIconSource, String defaultDescription, int searchRadius, int radius) {
        super(defaultTranslatable, defaultIconSource, defaultDescription, searchRadius, radius, VortexEmissor.class);
    }

    public RevokeVortex(int searchRadius, int radius) {
        super("art5019sinjustice.powertype.revoke_vortex.name",
                Identifier.fromNamespaceAndPath(MODID,""),
                "art5019sinjustice.powertype.revoke_vortex.description",
                searchRadius, radius, VortexEmissor.class);
    }
}
