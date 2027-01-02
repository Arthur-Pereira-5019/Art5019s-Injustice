package com.art5019.art5019s_injustice.powers;

import com.art5019.art5019s_injustice.powers.conditions.Condition;
import com.art5019.art5019s_injustice.powers.conditions.ConditionAlways;
import com.art5019.art5019s_injustice.powers.power_types.abstractions.PassivePowerType;
import com.art5019.art5019s_injustice.powers.power_types.abstractions.PowerTypeArchetype;
import com.art5019.art5019s_injustice.powers.power_types.abstractions.SelectablePowerType;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

import java.util.ArrayList;
import java.util.List;

public class Power {
    private final PowerTypeArchetype powerType;
    private final String translatable;
    private final String description;
    private final Integer defaultCooldown;
    private final Identifier iconSource;
    private final Power secondaryPower;
    private final List<Condition> conditions;
    private final int id;

    public Power(String translatable, Power secondaryPower, PowerTypeArchetype powerType, Identifier iconSource, String description, int defaultCooldown, List<Condition> conditions, int id) {
        if(translatable == null) {
            this.translatable = powerType.getDefaultTranslatable();
        } else {
            this.translatable = translatable;
        }
        if(iconSource == null) {
            this.iconSource = powerType.getDefaultIconSource();
        } else {
            this.iconSource = iconSource;
        }
        if(description == null) {
            this.description = powerType.getDefaultDescription();
        } else {
            this.description = description;
        }

        if(secondaryPower != null && secondaryPower.getSecondaryPower() != null) {
            throw new RuntimeException("Secondary power with secondary power.");
        }
        this.secondaryPower = secondaryPower;
        this.powerType = powerType;
        this.defaultCooldown = defaultCooldown;
        if(conditions == null) {
            ArrayList<Condition> defaultCondition = new ArrayList<>();
            defaultCondition.add(ConditionAlways::shouldUse);
            this.conditions = defaultCondition;
        } else {
            this.conditions = conditions;
        }
        this.id = id;
    }

    public Power(List<Condition> conditions, String description, Identifier iconSource, int id, PowerTypeArchetype powerType, String translatable) {
        this.id = id;
        if(translatable == null) {
            this.translatable = powerType.getDefaultTranslatable();
        } else {
            this.translatable = translatable;
        }
        if(iconSource == null) {
            this.iconSource = powerType.getDefaultIconSource();
        } else {
            this.iconSource = iconSource;
        }
        if(description == null) {
            this.description = powerType.getDefaultDescription();
        } else {
            this.description = description;
        }

        this.powerType = powerType;
        if(conditions == null) {
            ArrayList<Condition> defaultCondition = new ArrayList<>();
            defaultCondition.add(ConditionAlways::shouldUse);
            this.conditions = defaultCondition;
        } else {
            this.conditions = conditions;
        }

        this.defaultCooldown = 0;
        this.secondaryPower = null;
    }

    public Power(List<Condition> conditions, int id, PowerTypeArchetype powerType) {
        this.powerType = powerType;
        this.id = id;
        this.translatable = powerType.getDefaultTranslatable();
        this.description = powerType.getDefaultDescription();
        this.iconSource = powerType.getDefaultIconSource();
        this.defaultCooldown = 0;
        this.secondaryPower = null;

        if(conditions == null) {
            ArrayList<Condition> defaultCondition = new ArrayList<>();
            defaultCondition.add(ConditionAlways::shouldUse);
            this.conditions = defaultCondition;
        } else {
            this.conditions = conditions;
        }
    }

    public PowerUseAnswer use(ServerPlayer serverPlayer, boolean secondary, boolean active) {
        if(secondary && secondaryPower != null) {
            return secondaryPower.use(serverPlayer, false, active);
        }
        if(powerType instanceof SelectablePowerType selectablePowerType) {
            CooldownAnswer answer = selectablePowerType.use(serverPlayer, active);
            if(answer.cooldownType() == CooldownType.USE_WRAPPER) {
                return new PowerUseAnswer(answer.isActivate(), Math.max(0, defaultCooldown - selectablePowerType.getBooster().cooldownReducer(serverPlayer)));
            }
            return new PowerUseAnswer(answer.isActivate(), answer.cooldown());
        }
        throw new RuntimeException(powerType + " shouldn't be usable, show this log to a dev.");
    }

    public boolean canUse(Player player) {
        for(Condition c: conditions) {
            if(!c.shouldUse(player)) {
                return false;
            }
        }
        return true;
    }

    public int getId() {
        return id;
    }

    public String getTranslatable() {
        return translatable;
    }

    public Power getSecondaryPower() {
        return secondaryPower;
    }

    public boolean isPassive() {
        return powerType instanceof PassivePowerType;
    }

    public PowerTypeArchetype getPowerType() {
        return powerType;
    }

    public Identifier getIconSource() {
        return iconSource;
    }
}
