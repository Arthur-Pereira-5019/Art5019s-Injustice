package com.art5019.art5019s_injustice.powers.booster;

import net.minecraft.server.level.ServerPlayer;

public interface SummonTornadoBooster extends PowerTypeBooster{
    int strengthModifier(ServerPlayer serverPlayer);
}
