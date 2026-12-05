package com.art5019.art5019s_injustice.powers.power_types;

import com.art5019.art5019s_injustice.powers.booster.PowerTypeBooster;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

public class WindWithstanding extends PowerType{
    private int intensity;

    public WindWithstanding(int intensity) {
        this.intensity = intensity;
        super("art5019sinjustice.powertype.summon_mist.name",
                Identifier.fromNamespaceAndPath(MODID,""),
                "art5019sinjustice.powertype.summon_mist.description",
                0);
    }

    public WindWithstanding(String defaultTranslatable, Identifier defaultIconSource, String defaultDescription, int defaultCooldownTicks, int intensity) {
        super(defaultTranslatable, defaultIconSource, defaultDescription, defaultCooldownTicks);
        this.intensity = intensity;
    }

    @Override
    public int use(ServerPlayer serverPlayer) {
        return this.getDefaultCooldownTicks();
    }

    @Override
    public PowerTypeBooster getBooster() {
        return null;
    }

    public int getIntensity() {
        return intensity;
    }
}
