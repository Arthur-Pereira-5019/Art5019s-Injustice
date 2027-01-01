package com.art5019.art5019s_injustice.powers.power_types.abstractions;

import com.art5019.art5019s_injustice.powers.CooldownAnswer;
import com.art5019.art5019s_injustice.powers.CooldownType;
import com.art5019.art5019s_injustice.powers.booster.PowerTypeBooster;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

import java.util.ArrayList;
import java.util.List;

public class MultiPower extends SelectablePowerType {
    private List<? extends SelectablePowerType> powerList = new ArrayList<>();

    public MultiPower(String defaultTranslatable, Identifier defaultIconSource, String defaultDescription, SelectablePowerType... powerList) {
        super(defaultTranslatable, defaultIconSource, defaultDescription);
        this.powerList = List.of(powerList);
    }

    public MultiPower(String name, SelectablePowerType... powerList) {
        super(name);
        this.powerList = List.of(powerList);
    }

    @Override
    public CooldownAnswer use(ServerPlayer serverPlayer, boolean alreadyActive) {
        int cooldown = 0;
        for (SelectablePowerType selectablePowerType : powerList) {
            cooldown = Math.max(cooldown, selectablePowerType.use(serverPlayer,alreadyActive).cooldown());
        }
        return new CooldownAnswer(cooldown, CooldownType.USE_THIS);
    }

    @Override
    public PowerTypeBooster getBooster() {
        return null;
    }
}
