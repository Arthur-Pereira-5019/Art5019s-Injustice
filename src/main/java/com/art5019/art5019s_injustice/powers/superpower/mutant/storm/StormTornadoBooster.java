package com.art5019.art5019s_injustice.powers.superpower.mutant.storm;

import com.art5019.art5019s_injustice.powers.booster.SummonTornadoBooster;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

import static net.minecraft.world.effect.MobEffects.WIND_CHARGED;

public class StormTornadoBooster implements SummonTornadoBooster {
    @Override
    public int strengthModifier(ServerPlayer serverPlayer) {
        return 0;
    }

    @Override
    public int cooldownReducer(ServerPlayer serverPlayer) {
        ServerLevel serverLevel = serverPlayer.level();
        int change = 0;
        if(serverLevel.isThundering()) {
            change += 240;
        }
        if(serverPlayer.hasEffect(WIND_CHARGED)) {
            change += 240;
        }
        return change;
    }
}
