package com.art5019.art5019s_injustice.powers.power_types.abstractions;

import com.art5019.art5019s_injustice.powers.booster.PowerTypeBooster;
import net.minecraft.resources.Identifier;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

public abstract class PowerTypeArchetype {
    protected final String defaultTranslatable;
    protected final String defaultDescription;
    protected final Identifier defaultIconSource;

    public PowerTypeArchetype(String defaultTranslatable, String defaultDescription, Identifier defaultIconSource) {
        this.defaultTranslatable = defaultTranslatable;
        this.defaultDescription = defaultDescription;
        this.defaultIconSource = defaultIconSource;
    }

    public PowerTypeArchetype(String name) {
        this.defaultTranslatable = "art5019sinjustice.powertype."+name+".name";
        this.defaultDescription = "art5019sinjustice.powertype."+name+".description";
        this.defaultIconSource = Identifier.fromNamespaceAndPath(MODID,name);
    }

    public String getDefaultDescription() {
        return defaultDescription;
    }

    public Identifier getDefaultIconSource() {
        return defaultIconSource;
    }

    public String getDefaultTranslatable() {
        return defaultTranslatable;
    }

    public abstract PowerTypeBooster getBooster();
}
