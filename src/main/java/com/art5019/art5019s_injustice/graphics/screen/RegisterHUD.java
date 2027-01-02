package com.art5019.art5019s_injustice.graphics.screen;

import com.art5019.art5019s_injustice.data.DataAttachments;
import com.art5019.art5019s_injustice.data.records.power.ClientPower;
import com.art5019.art5019s_injustice.powers.ClientPowerService;
import com.art5019.art5019s_injustice.powers.Power;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;

import java.util.List;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;
import static com.art5019.art5019s_injustice.data.DataAttachments.POWER_LIST_POS;

@EventBusSubscriber
public class RegisterHUD {
    @SubscribeEvent
    private static void registerLayers(RegisterGuiLayersEvent event) {
        event.registerAboveAll(Identifier.fromNamespaceAndPath("art5019sinjustice", "client_power"), (guiGraphics, deltaTracker) -> {
            LocalPlayer player = Minecraft.getInstance().player;
            List<ClientPower> powers = player.getData(DataAttachments.CLIENT_POWER);
            if(powers.isEmpty()) {
                return;
            }

            int i = 0;

            int powerShift = player.getData(POWER_LIST_POS);

            for (int j = powerShift; j < powerShift+5; j++) {
                Power c = ClientPowerService.getPowerFromClient(powers.get(j%powers.size()));

                guiGraphics.blit(RenderPipelines.GUI_TEXTURED, (player.isCrouching() && c.getSecondaryPower() != null) ? c.getSecondaryPower().getIconSource() : c.getIconSource(), i, 0, 0, 0, 16, 16, 16, 16);

                guiGraphics.text(
                        Minecraft.getInstance().font,
                        Component.keybind("art5019sinjustice.key.power"+(j-powerShift+1)),
                        i+12, 12,
                        0xFFFFFFFF
                );

                i += 17;
            }
        });
    }

}
