package com.art5019.art5019s_injustice.powers.power_types.emissor_summoning;

import com.art5019.art5019s_injustice.data.emissors.TornadoEmissor;
import net.minecraft.resources.Identifier;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

public class RevokeTornado extends RevokeEmissor {
    private int searchRadius;
    private int radius;
    public RevokeTornado(String defaultTranslatable, Identifier defaultIconSource, String defaultDescription, int searchRadius, int radius) {
        super(defaultTranslatable, defaultIconSource, defaultDescription, searchRadius, radius, TornadoEmissor.class);
    }

    public RevokeTornado(int searchRadius, int radius) {
        super("art5019sinjustice.powertype.revoke_tornado.name",
                Identifier.fromNamespaceAndPath(MODID,""),
                "art5019sinjustice.powertype.revoke_tornado.description",
                searchRadius, radius, TornadoEmissor.class);
    }
}
