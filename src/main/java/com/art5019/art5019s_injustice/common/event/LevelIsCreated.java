package com.art5019.art5019s_injustice.common.event;

import com.art5019.art5019s_injustice.data.damage.ModDamageTypes;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.LevelEvent;

@EventBusSubscriber
public class LevelIsCreated {
    @SubscribeEvent
    public static void levelIsCreated(LevelEvent.Load load) {
        if(load.getLevel() instanceof ServerLevel) {
            ModDamageTypes.bootstrap(load.getLevel());
        }
    }
}
