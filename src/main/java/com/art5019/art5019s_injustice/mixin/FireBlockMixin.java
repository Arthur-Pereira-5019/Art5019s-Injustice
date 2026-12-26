package com.art5019.art5019s_injustice.mixin;

import com.art5019.art5019s_injustice.data.records.world.ChunkIncendiaryData;
import com.art5019.art5019s_injustice.powers.ClientPowerService;
import com.art5019.art5019s_injustice.powers.SuperpowerService;
import com.art5019.art5019s_injustice.powers.power_types.WeatherSensing;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import static com.art5019.art5019s_injustice.data.DataAttachments.INCENDIARY_DATA;
import static com.art5019.art5019s_injustice.data.DataAttachments.INCENDIARY_DATA_ATTACHMENT;
import static com.art5019.art5019s_injustice.data.tags.BlockTags.FOREST_BLOCKS;

@Mixin(FireBlock.class)
public class FireBlockMixin {
    @WrapOperation(method = "checkBurnOut", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;removeBlock(Lnet/minecraft/core/BlockPos;Z)Z"))
    private boolean onBurnOut(Level level, BlockPos pos, boolean movedByPiston, Operation<Boolean> original) {
        if(level instanceof ServerLevel sl) {
            if(level.getBlockState(pos).is(FOREST_BLOCKS)) {
                LevelChunk chunk = sl.getChunkAt(pos);
                ChunkIncendiaryData incendiaryData = chunk.getData(INCENDIARY_DATA_ATTACHMENT);
                int newFireAmount;
                long time = sl.getGameTime();
                if(time - incendiaryData.lastTimeUpdated() > 24000) {
                    newFireAmount = 1;
                } else {
                    newFireAmount = incendiaryData.burned() + 1;
                }
                chunk.setData(INCENDIARY_DATA_ATTACHMENT, new ChunkIncendiaryData(time, newFireAmount));
                if(newFireAmount % 15 == 0) {
                    ClientPowerService.notifyActivePower(sl, WeatherSensing.class, (p, l) -> {
                        if(p.level().equals(l)) {
                            p.sendOverlayMessage(Component.translatable("art5019sinjustice.dialog.storm.weather_sensing.forest_fire",pos.getX(),pos.getY(),pos.getZ()));
                        }
                    });
                }
                System.out.println("Fire spitting monster "+newFireAmount);
            }
        }
        return original.call(level, pos, movedByPiston);
    }
}
