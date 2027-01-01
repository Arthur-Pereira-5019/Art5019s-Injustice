package com.art5019.art5019s_injustice.powers.power_types;

import com.art5019.art5019s_injustice.powers.booster.EmptyPowerBooster;
import com.art5019.art5019s_injustice.powers.booster.PowerTypeBooster;
import com.art5019.art5019s_injustice.powers.power_types.abstractions.ToggleableTickablePower;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.phys.Vec3;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

public class FlightPower extends ToggleableTickablePower {
    public FlightPower(String defaultTranslatable, Identifier defaultIconSource, String defaultDescription) {
        super(defaultTranslatable, defaultIconSource, defaultDescription);
    }

    public FlightPower() {
        super("art5019sinjustice.powertype.levitate.name",
                Identifier.fromNamespaceAndPath(MODID,""),
                "art5019sinjustice.powertype.levitate.description");
    }

    @Override
    public void tick(ServerPlayer serverPlayer) {

    }


    @Override
    public PowerTypeBooster getBooster() {
        return new  EmptyPowerBooster();
    }
}
