package com.art5019.art5019s_injustice.powers;

import com.art5019.art5019s_injustice.data.records.power.ClientPower;
import com.art5019.art5019s_injustice.powers.power_types.PowerTypeArchetype;
import com.art5019.art5019s_injustice.powers.power_types.SelectablePowerType;
import com.art5019.art5019s_injustice.powers.power_types.ToggleablePower;
import com.art5019.art5019s_injustice.powers.superpower.Superpower;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

import static com.art5019.art5019s_injustice.Art5019sInjustice.TEST;
import static com.art5019.art5019s_injustice.data.DataAttachments.*;

public class ClientPowerService {
    public static void invoke(int key, ServerPlayer serverPlayer, boolean secondary) {
        int superpowerId = serverPlayer.getData(SUPERPOWER_ID);
        if(superpowerId < 1) {
            return;
        }
        Superpower superpower = SuperpowerService.getSuperpower(superpowerId);
        List<ClientPower> powers = new ArrayList<>(serverPlayer.getData(CLIENT_POWER));
        int shift = serverPlayer.getData(POWER_LIST_POS);

        ClientPower targetedPower = powers.get((key + shift) % powers.size());
        Power actualPower = superpower.getPowerById(targetedPower.powerId());
        if(secondary) {
            if(targetedPower.secondaryCooldown() == 0) {
                if(actualPower.canUse(serverPlayer)) {
                    PowerUseAnswer answer = actualPower.use(serverPlayer,true, targetedPower.active());
                    ClientPower updatedCooldown = new ClientPower(targetedPower.superpowerId(), targetedPower.powerId(), targetedPower.cooldown(), answer.getCooldown(), answer.isActivate());
                    int pos = powers.indexOf(targetedPower);
                    powers.remove(targetedPower);
                    powers.add(pos, updatedCooldown);
                }
            } else {
                serverPlayer.sendOverlayMessage(Component.translatable(actualPower.getSecondaryPower().getTranslatable()).append(Component.translatable("art5019sinjustice.powers.on_cooldown",targetedPower.secondaryCooldown()/20)));
            }
        } else {
            if(targetedPower.cooldown() == 0) {
                if(actualPower.canUse(serverPlayer)) {
                    PowerUseAnswer answer = actualPower.use(serverPlayer,false, targetedPower.active());
                    ClientPower updatedCooldown = new ClientPower(targetedPower.superpowerId(), targetedPower.powerId(), answer.getCooldown(), targetedPower.secondaryCooldown(), answer.isActivate());
                    int pos = powers.indexOf(targetedPower);
                    powers.remove(targetedPower);
                    powers.add(pos, updatedCooldown);
                }
            } else {
                serverPlayer.sendOverlayMessage(Component.translatable(actualPower.getTranslatable()).append(Component.translatable("art5019sinjustice.powers.on_cooldown",targetedPower.cooldown()/20)));
            }
        }

        serverPlayer.setData(CLIENT_POWER, powers);
    }

    public static void resetCooldown(ServerPlayer player, int pos) {
        List<ClientPower> powers = player.getData(CLIENT_POWER);
        ClientPower targetedPower = powers.get(pos);
        ClientPower updatedCooldown = new ClientPower(targetedPower.superpowerId(), targetedPower.powerId(), 0, 0, targetedPower.active());
        powers.remove(targetedPower);
        powers.add(pos, updatedCooldown);
    }

    public static Power getPowerFromClient(ClientPower clientPower) {
        return SuperpowerService.getSuperpower(clientPower.superpowerId()).getPowerById(clientPower.powerId());
    }

    public static void notifyActivePower(ServerLevel serverLevel, Class<? extends SelectablePowerType> powerType, BiConsumer<ServerPlayer, ServerLevel> consumer) {
        List<ServerPlayer> players = serverLevel.getServer().getPlayerList().getPlayers();
        for (ServerPlayer player : players) {
            int superpowerId = player.getData(SUPERPOWER_ID);
            Superpower superpower;
            try {
                superpower = SuperpowerService.getSuperpower(superpowerId);
                List<Power> powers = superpower.getPowers();
                for (Power power : powers) {
                    if(powerType.isInstance(power.getPowerType())) {
                        List<ClientPower> cPowers = new ArrayList<>(player.getData(CLIENT_POWER));
                        for (ClientPower cPower : cPowers) {
                            if(cPower.active() && cPower.powerId() == power.getId() && superpowerId == cPower.superpowerId()) {
                                consumer.accept(player,serverLevel);
                            }
                        }
                    }
                }

            } catch (Exception ignore) {

            }
        }
    }

    public static void attemptPowerShift(ServerPlayer player, int deltaY) {
        int shift = player.getData(POWER_LIST_POS);
        int shiftMax = player.getData(CLIENT_POWER).size();
        if(player.isShiftKeyDown() && shiftMax != 0) {
            shift += deltaY;
            shift = shift % shiftMax;
            if(shift < 0) {
                shift = shiftMax+shift;
            }
            player.setData(POWER_LIST_POS, shift);
            if(TEST) {
                player.sendOverlayMessage(Component.literal(shift + "/" + (shiftMax-1)));
            }
        }
    }


}
