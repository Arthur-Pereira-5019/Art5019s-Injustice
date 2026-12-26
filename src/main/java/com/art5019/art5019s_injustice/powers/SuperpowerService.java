package com.art5019.art5019s_injustice.powers;

import com.art5019.art5019s_injustice.data.records.power.ClientPower;
import com.art5019.art5019s_injustice.powers.power_types.PowerTypeArchetype;
import com.art5019.art5019s_injustice.powers.power_types.SelectablePowerType;
import com.art5019.art5019s_injustice.powers.power_types.TickablePassivePowerType;
import com.art5019.art5019s_injustice.powers.superpower.Superpower;
import com.art5019.art5019s_injustice.powers.superpower.SuperpowerGroup;
import com.art5019.art5019s_injustice.powers.superpower.UndeterminedSuperpower;
import com.art5019.art5019s_injustice.powers.superpower.mutant.AlphaMutant;
import com.art5019.art5019s_injustice.powers.superpower.mutant.BetaMutant;
import com.art5019.art5019s_injustice.powers.superpower.mutant.Mutant;
import com.art5019.art5019s_injustice.powers.superpower.mutant.OmegaMutant;
import com.art5019.art5019s_injustice.powers.superpower.mutant.cyclops.Cyclops;
import com.art5019.art5019s_injustice.powers.superpower.mutant.shadowcat.Shadowcat;
import com.art5019.art5019s_injustice.powers.superpower.mutant.storm.Storm;
import com.art5019.art5019s_injustice.powers.superpower.mutant.wolverine.Wolverine;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.neoforged.fml.common.Mod;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;
import static com.art5019.art5019s_injustice.data.DataAttachments.*;

@Mod(MODID)
public class SuperpowerService {
    private static Map<Integer, UndeterminedSuperpower> superpowerMap = new HashMap<>();

    public static UndeterminedSuperpower getUndeterminedSuperpower(int key) {
        return superpowerMap.get(key);
    }

    public static Superpower getSuperpower(int key) {
        UndeterminedSuperpower undeterminedSuperpower = superpowerMap.get(key);
        if(undeterminedSuperpower instanceof Superpower superpower) {
            return superpower;
        }
        throw new RuntimeException("Provided id isn't a power");
    }

    {
        Storm storm = Storm.getInstance();
        Cyclops cyclops = Cyclops.getInstance();
        Wolverine wolverine = Wolverine.getInstance();
        Shadowcat shadowcat = Shadowcat.getInstance();

        Mutant mutant = Mutant.getInstance();
        BetaMutant betaMutant = BetaMutant.getInstance();
        AlphaMutant alphaMutant = AlphaMutant.getInstance();
        OmegaMutant omegaMutant = OmegaMutant.getInstance();

        superpowerMap.put(storm.getSuperpowerId(), storm);
        superpowerMap.put(shadowcat.getSuperpowerId(), shadowcat);
        superpowerMap.put(wolverine.getSuperpowerId(), wolverine);
        superpowerMap.put(cyclops.getSuperpowerId(), cyclops);

        superpowerMap.put(mutant.getSuperpowerId(), mutant);
        superpowerMap.put(alphaMutant.getSuperpowerId(), alphaMutant);
        superpowerMap.put(betaMutant.getSuperpowerId(), betaMutant);
        superpowerMap.put(omegaMutant.getSuperpowerId(), omegaMutant);
    }

    public static int applySuperpower(ServerPlayer serverPlayer, UndeterminedSuperpower superpower, boolean testHuman) {
        if(!testHuman || serverPlayer.getData(SUPERPOWER_ID) == 0) {
            UndeterminedSuperpower temp = superpower;
            while (temp instanceof SuperpowerGroup superpowerGroup) {
                temp = superpowerGroup.getPossiblePowers().getRandom();
            }
            serverPlayer.setData(SUPERPOWER_ID, temp.getSuperpowerId());
            synchronizePowerList(serverPlayer);
            return temp.getSuperpowerId();
        }
        return serverPlayer.getData(SUPERPOWER_ID);
    }

    // TODO: Optimize
    public static void synchronizePowerList(ServerPlayer serverPlayer) {
        List<ClientPower> clientPowers = new ArrayList<>(serverPlayer.getData(CLIENT_POWER));
        int superpowerId = serverPlayer.getData(SUPERPOWER_ID);
        Superpower superpower;
        try {
            superpower = SuperpowerService.getSuperpower(superpowerId);
        } catch (Exception e) {
            return;
        }
        List<Power> powers = new ArrayList<>(superpower.getAvailablePowers(serverPlayer));
        powers.removeIf(Power::isPassive);
        for (Power currentPower : powers) {
            int currentPowerId = currentPower.getId();
            boolean exists = false;
            for (ClientPower clientPower : clientPowers) {
                if (clientPower.powerId() == currentPowerId) {
                    exists = true;
                    break;
                }
            }
            if (!exists) {
                clientPowers.add(new ClientPower(superpower.getSuperpowerId(), currentPowerId, 0, 0, false));
            }
        }
        serverPlayer.setData(CLIENT_POWER, clientPowers);
    }

    public static boolean hasUnlockedPower(Player p, Class<? extends PowerTypeArchetype> powerType) {
        int superpowerId = p.getData(SUPERPOWER_ID);
        System.out.println(superpowerId);
        Superpower superpower;
        try {
            superpower = SuperpowerService.getSuperpower(superpowerId);
        } catch (Exception e) {
            return false;
        }
        return superpower.getPowers().stream().anyMatch(x -> powerType.isInstance(x.getPowerType()) && x.canUse(p));
    }

    public static List<TickablePassivePowerType> getTickablePassivePowerTypes(ServerPlayer serverPlayer) {
        int superpowerId = serverPlayer.getData(SUPERPOWER_ID);
        Superpower superpower;
        try {
            superpower = SuperpowerService.getSuperpower(superpowerId);
        } catch (Exception e) {
            return new ArrayList<>();
        }
        return superpower.getPowers().stream().map(Power::getPowerType).filter(powerType -> powerType instanceof TickablePassivePowerType).map(x -> (TickablePassivePowerType) x).collect(Collectors.toList());
    }

    public static void notifyPowerTypeUser(ServerLevel serverLevel, Class<? extends PowerTypeArchetype> powerType, BiConsumer<ServerPlayer, ServerLevel> consumer) {
        List<ServerPlayer> players = serverLevel.getServer().getPlayerList().getPlayers();
        for (ServerPlayer player : players) {
            int superpowerId = player.getData(SUPERPOWER_ID);
            Superpower superpower;
            try {
                superpower = SuperpowerService.getSuperpower(superpowerId);
                if(superpower.getPowers().stream().anyMatch(x -> powerType.isInstance(x.getPowerType()))) {
                    consumer.accept(player,serverLevel);
                }
            } catch (Exception ignore) {

            }
        }
    }
}
