package com.art5019.art5019s_injustice.powers.power_types.emissor_summoning;

import com.art5019.art5019s_injustice.data.emissors.ColdZoneEmissor;
import net.minecraft.resources.Identifier;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

public class RevokeColdZone extends RevokeEmissor{
    public RevokeColdZone(int searchRadius, int radius) {
        super("revoke_cold_zone", searchRadius, ColdZoneEmissor.class, radius);
    }
}
