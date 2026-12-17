package com.art5019.art5019s_injustice.common.event;

import com.art5019.art5019s_injustice.helper.EmissorHelper;
import com.art5019.art5019s_injustice.helper.GeoHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityEvent;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.FinalizeSpawnEvent;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.living.MobSpawnEvent;

import java.util.Random;

@EventBusSubscriber
public class EntitySpawns {
    @SubscribeEvent
    public static void entitySpawns(FinalizeSpawnEvent mobSpawnEvent) {
        Level level = mobSpawnEvent.getLevel().getLevel();
        if(level instanceof ServerLevel sl) {
            if(sl.dimension() == Level.OVERWORLD) {
                Random random = new Random();
                if(random.nextFloat() < 0.0002) {
                    if(Math.abs(sl.getSeaLevel()-mobSpawnEvent.getY()) < 20) {
                        EmissorHelper.appendMist(sl, mobSpawnEvent.getEntity().blockPosition(), 2000, 300, false);
                    }
                }
            }
        }

    }
}
