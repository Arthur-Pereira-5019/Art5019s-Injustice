package com.art5019.art5019s_injustice.graphics.screen;

import com.art5019.art5019s_injustice.data.records.power.ClientPower;
import com.art5019.art5019s_injustice.powers.ClientPowerService;
import com.art5019.art5019s_injustice.powers.Power;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.ImageWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import java.util.List;

import static com.art5019.art5019s_injustice.data.DataAttachments.CLIENT_POWER;

public class ClientPowerOverlay extends Screen {
    public ClientPowerOverlay(Component title) {
        super(Minecraft.getInstance(), Minecraft.getInstance().font, title);
    }

    @Override
    protected void init() {
        List<ClientPower> powerList = Minecraft.getInstance().player.getData(CLIENT_POWER);
        System.out.println(powerList.size());
        if(!powerList.isEmpty()) {
            ClientPowerService.getPowerFromClient(powerList.getFirst());
            Identifier power = ClientPowerService.getPowerFromClient(powerList.getFirst()).getIconSource();
            ImageWidget imageWidget = ImageWidget.sprite(16,16,power);
            imageWidget.setSize(16,16);
            imageWidget.setPosition(1,1);
            this.addRenderableWidget(imageWidget);
        }
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        this.extractTransparentBackground(graphics);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);
    }


}
