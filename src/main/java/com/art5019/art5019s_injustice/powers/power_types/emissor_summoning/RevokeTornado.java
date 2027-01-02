package com.art5019.art5019s_injustice.powers.power_types.emissor_summoning;

import com.art5019.art5019s_injustice.data.emissors.MistEmissor;
import com.art5019.art5019s_injustice.data.emissors.TornadoEmissor;
import net.minecraft.resources.Identifier;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

public class RevokeTornado extends RevokeEmissor {
    public RevokeTornado(int searchRadius, int radius) {
        super("revoke_tornado", searchRadius, TornadoEmissor.class, radius);
    }
}
