package com.art5019.art5019s_injustice.powers;

public class PowerUseAnswer {
    private int cooldown;
    private boolean activate;

    public PowerUseAnswer(boolean activate, int cooldown) {
        this.activate = activate;
        this.cooldown = cooldown;
    }

    public boolean isActivate() {
        return activate;
    }

    public void setActivate(boolean activate) {
        this.activate = activate;
    }

    public int getCooldown() {
        return cooldown;
    }

    public void setCooldown(int cooldown) {
        this.cooldown = cooldown;
    }
}
