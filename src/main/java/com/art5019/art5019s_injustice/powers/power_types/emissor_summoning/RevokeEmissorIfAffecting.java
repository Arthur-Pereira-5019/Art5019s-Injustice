package com.art5019.art5019s_injustice.powers.power_types.emissor_summoning;

import com.art5019.art5019s_injustice.data.RangedEmissor;
import com.art5019.art5019s_injustice.helper.EmissorHelper;
import com.art5019.art5019s_injustice.helper.GeoHelper;
import com.art5019.art5019s_injustice.powers.CooldownAnswer;
import com.art5019.art5019s_injustice.powers.booster.EmptyPowerBooster;
import com.art5019.art5019s_injustice.powers.booster.PowerTypeBooster;
import com.art5019.art5019s_injustice.powers.power_types.abstractions.SelectablePowerType;
import net.minecraft.server.level.ServerPlayer;

public class RevokeEmissorIfAffecting extends SelectablePowerType {
    private Class<? extends RangedEmissor> emissorType;

    public RevokeEmissorIfAffecting(Class<? extends RangedEmissor> emissorType) {
        super("revoke_affecting_emissor");
        this.emissorType = emissorType;
    }

    @Override
    public CooldownAnswer use(ServerPlayer serverPlayer, boolean alreadyActive) {
        boolean removed =EmissorHelper.removeEmissorIf(serverPlayer.level(), x -> {
           if(x instanceof RangedEmissor re) {
               return re.getRadius() > GeoHelper.distanceBetweenPos(serverPlayer.blockPosition(), x.getBlockPos());
           }
           return false;
        });
        if(removed) {
            return CooldownAnswer.WRAPPER;
        }
        return CooldownAnswer.ZERO;
    }

    @Override
    public PowerTypeBooster getBooster() {
        return new EmptyPowerBooster();
    }
}
