package com.art5019.art5019s_injustice.powers.power_types.emissor_summoning;

import com.art5019.art5019s_injustice.data.emissors.MistEmissor;
import com.art5019.art5019s_injustice.data.emissors.TornadoEmissor;
import com.art5019.art5019s_injustice.data.emissors.VortexEmissor;
import net.minecraft.resources.Identifier;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

public class RevokeVortex extends RevokeEmissor {
    public RevokeVortex(int searchRadius, int radius) {
        super("revoke_vortex", searchRadius, VortexEmissor.class, radius);
    }
}
