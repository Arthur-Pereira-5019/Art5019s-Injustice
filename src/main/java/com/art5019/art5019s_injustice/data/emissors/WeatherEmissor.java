package com.art5019.art5019s_injustice.data.emissors;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;


public abstract class WeatherEmissor extends Emissor{

    public WeatherEmissor(long expiryTick, double posX, double posY, double posZ, String uuid) {
        super(expiryTick, posX, posY, posZ, uuid);
    }

    public abstract Component getEventDialog();

    public Component getEventDialog(String name, ChatFormatting chatFormatting,Object[] params) {
        return Component.translatable("art5019sinjustice.dialog.storm.weather_sensing."+name,params).withStyle(chatFormatting);
    }
}
