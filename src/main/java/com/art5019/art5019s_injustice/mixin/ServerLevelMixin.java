package com.art5019.art5019s_injustice.mixin;

import com.art5019.art5019s_injustice.common.event.ServerLevelTick;
import com.art5019.art5019s_injustice.powers.ClientPowerService;
import com.art5019.art5019s_injustice.powers.SuperpowerService;
import com.art5019.art5019s_injustice.powers.power_types.WeatherSensing;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerLevel.class)
public class ServerLevelMixin {
    @Inject(method = "advanceWeatherCycle", at = @At("TAIL"))
    private void advanceWeatherCycle(CallbackInfo ci, @Local(name = "wasRaining") boolean wasRaining) {
        ServerLevel serverLevel = (ServerLevel) (Object) this;
        if (serverLevel.isRaining() && !wasRaining) {
            if(serverLevel.isThundering()) {
                ClientPowerService.notifyActivePower(serverLevel, WeatherSensing.class, (sp, sl) -> {
                    int thunderTime = serverLevel.getWeatherData().getThunderTime();
                    sp.sendOverlayMessage(Component.translatable("art5019sinjustice.dialog.storm.weather_sensing.thunder"));
                    ServerLevelTick.queueServerWork(80, () -> sp.sendOverlayMessage(Component.translatable("art5019sinjustice.dialog.storm.weather_sensing.rain_2",thunderTime/1200,(thunderTime%1200)/20)));
                });
            } else {
                ClientPowerService.notifyActivePower(serverLevel, WeatherSensing.class, (sp, sl) -> {
                    int rainTime = serverLevel.getWeatherData().getRainTime();
                    sp.sendOverlayMessage(Component.translatable("art5019sinjustice.dialog.storm.weather_sensing.rain"));
                    ServerLevelTick.queueServerWork(80, () -> sp.sendOverlayMessage(Component.translatable("art5019sinjustice.dialog.storm.weather_sensing.rain_2",rainTime/1200,(rainTime%1200)/20)));
                });
            }
        } else if(wasRaining && ! serverLevel.isRaining()) {
            ClientPowerService.notifyActivePower(serverLevel, WeatherSensing.class, (sp, sl) -> {
                sp.sendOverlayMessage(Component.translatable("art5019sinjustice.dialog.storm.weather_sensing.clear"));
            });
        }
    }
}
