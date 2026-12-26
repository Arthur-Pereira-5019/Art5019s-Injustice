package com.art5019.art5019s_injustice.mixin;

import com.art5019.art5019s_injustice.powers.SuperpowerService;
import com.art5019.art5019s_injustice.powers.power_types.resistances.ColdResistance;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @Inject(method = "canFreeze", at=@At("HEAD"), cancellable = true)
    public void canFreeze(CallbackInfoReturnable<Boolean> cir) {
        LivingEntity l = (LivingEntity) (Object) this;
        if(l instanceof Player serverPlayer) {
            if(SuperpowerService.hasUnlockedPower(serverPlayer, ColdResistance.class)) {
                cir.setReturnValue(false);
            }
        }
    }
}
