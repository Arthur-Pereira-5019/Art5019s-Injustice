package com.art5019.art5019s_injustice.powers.conditions;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public class ConditionAlways{
    public static boolean shouldUse(Player serverPlayer) {
        return true;
    }
}
