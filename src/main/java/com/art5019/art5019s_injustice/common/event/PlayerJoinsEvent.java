package com.art5019.art5019s_injustice.common.event;

import com.art5019.art5019s_injustice.graphics.screen.ClientPowerOverlay;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.ClientHooks;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.lifecycle.ClientStartedEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;
import static com.art5019.art5019s_injustice.powers.SuperpowerService.synchronizePowerList;

@EventBusSubscriber
@Mod(MODID)
public class PlayerJoinsEvent {
    public static boolean shouldAdd = true;

    @SubscribeEvent
    public static void playerJoins(PlayerEvent.PlayerLoggedInEvent event) {
        if(event.getEntity() instanceof ServerPlayer serverPlayer) {
            synchronizePowerList(serverPlayer);
        }
    }


    /*@SubscribeEvent
    public static void playerJoins(ClientTickEvent.Post clientStartedEvent) {
        if(Minecraft.getInstance().player != null && shouldAdd) {
            Minecraft.getInstance().gui.pushScreenLayer(new ClientPowerOverlay(Component.translatable("")));
            shouldAdd = false;
        }
    }*/
}
