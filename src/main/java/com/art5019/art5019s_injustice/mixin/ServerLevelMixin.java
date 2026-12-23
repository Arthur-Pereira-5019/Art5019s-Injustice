package com.art5019.art5019s_injustice.mixin;

import com.art5019.art5019s_injustice.powers.SuperpowerService;
import com.art5019.art5019s_injustice.powers.power_types.WeatherSensing;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerLevel.class)
public class ServerLevelMixin {
    @Inject(method = "advanceWeatherCycle", at = @At("TAIL"))
    private void advanceWeatherCycle(CallbackInfo ci, @Local(name = "wasRaining") boolean wasRaining) {
        ServerLevel serverLevel = (ServerLevel) (Object) this;
        if (wasRaining != serverLevel.isRaining()) {
            SuperpowerService.notifyPowerTypeUser(serverLevel, WeatherSensing.class, (sp, sl) -> {
                if(sp.isCrouching()) {
                    sp.sendOverlayMessage(Component.translatable("art5019sinjustice.dialog.storm.weather_sensing.rain"));
                }
            });
        }
    }
}
