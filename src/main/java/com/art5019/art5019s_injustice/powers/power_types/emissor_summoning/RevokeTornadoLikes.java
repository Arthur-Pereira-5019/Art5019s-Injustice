package com.art5019.art5019s_injustice.powers.power_types.emissor_summoning;

import com.art5019.art5019s_injustice.data.emissors.TornadoEmissor;
import net.minecraft.resources.Identifier;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

public class RevokeTornadoLikes extends RevokeEmissor {
    public RevokeTornadoLikes(String defaultTranslatable, Identifier defaultIconSource, String defaultDescription, int searchRadius, int radius) {
        super(defaultTranslatable, defaultIconSource, defaultDescription, searchRadius, radius, TornadoEmissor.class);
    }

    public RevokeTornadoLikes(int searchRadius, int radius) {
        super("art5019sinjustice.powertype.revoke_tornado.name",
                Identifier.fromNamespaceAndPath(MODID,""),
                "art5019sinjustice.powertype.revoke_tornado.description",
                searchRadius, radius, TornadoEmissor.class);
    }
}
