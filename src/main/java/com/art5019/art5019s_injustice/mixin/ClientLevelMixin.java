package com.art5019.art5019s_injustice.mixin;

import com.art5019.art5019s_injustice.data.emissors.ColdZoneEmissor;
import com.art5019.art5019s_injustice.helper.EmissorHelper;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.world.level.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientLevel.class)
public class ClientLevelMixin {
    @WrapOperation(method = "tickWeatherEffects", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientLevel;addParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)V"))
    public void tickWeatherEffects(ClientLevel instance, ParticleOptions particle, double x, double y, double z, double xd, double yd, double zd, Operation<Void> original, @Local(argsOnly = false, name = "particleType") ParticleOptions particleType) {
        if(EmissorHelper.atRangeOfEmissor(instance, new BlockPos((int) x, (int) y, (int) z), ColdZoneEmissor.class)) {
            particleType = ParticleTypes.SNOWFLAKE;
            original.call(instance,particleType,x,y,z,xd,yd,zd);
        }
    }
}
