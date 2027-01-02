package com.art5019.art5019s_injustice.powers;

import java.util.Objects;

public final class CooldownAnswer {
    private int cooldown;
    private CooldownType cooldownType;
    private boolean activate = false;

    public static final CooldownAnswer ZERO = new CooldownAnswer(0,CooldownType.USE_THIS);
    public static final CooldownAnswer WRAPPER = new CooldownAnswer(0,CooldownType.USE_WRAPPER);

    public CooldownAnswer(int cooldown, CooldownType cooldownType) {
        this.cooldown = cooldown;
        this.cooldownType = cooldownType;
    }

    public CooldownAnswer(int cooldown, CooldownType cooldownType, boolean activate) {
        this.cooldown = cooldown;
        this.cooldownType = cooldownType;
        this.activate = activate;
    }



    public int cooldown() {
        return cooldown;
    }

    public CooldownType cooldownType() {
        return cooldownType;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (CooldownAnswer) obj;
        return this.cooldown == that.cooldown &&
                Objects.equals(this.cooldownType, that.cooldownType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cooldown, cooldownType);
    }

    @Override
    public String toString() {
        return "CooldownAnswer[" +
                "cooldown=" + cooldown + ", " +
                "cooldownType=" + cooldownType + ']';
    }

    public boolean isActivate() {
        return activate;
    }

    public void setActivate(boolean activate) {
        this.activate = activate;
    }
}
