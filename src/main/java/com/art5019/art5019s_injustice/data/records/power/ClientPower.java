package com.art5019.art5019s_injustice.data.records.power;

import com.art5019.art5019s_injustice.data.emissors.AcidRainEmissor;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public record ClientPower(int superpowerId, int powerId, int cooldown, int secondaryCooldown, boolean active) {
    public static final StreamCodec<FriendlyByteBuf, ClientPower> CLIENT_POWER_STREAM = StreamCodec.composite(
            ByteBufCodecs.INT,
            ClientPower::superpowerId,
            ByteBufCodecs.INT,
            ClientPower::powerId,
            ByteBufCodecs.INT,
            ClientPower::cooldown,
            ByteBufCodecs.INT,
            ClientPower::secondaryCooldown,
            ByteBufCodecs.BOOL,
            ClientPower::active,
            ClientPower::new
    );
}
