package com.art5019.art5019s_injustice.powers.power_types.emissor_summoning;

import com.art5019.art5019s_injustice.data.emissors.MistEmissor;
import net.minecraft.resources.Identifier;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

public class RevokeMist extends RevokeEmissor{
    public RevokeMist(int searchRadius, int radius) {
        super("revoke_mist", searchRadius, MistEmissor.class, radius);
    }
}
