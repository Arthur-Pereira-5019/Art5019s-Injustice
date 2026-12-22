package com.art5019.art5019s_injustice.powers.power_types;

import com.art5019.art5019s_injustice.powers.CooldownAnswer;
import com.art5019.art5019s_injustice.powers.booster.EmptyPowerBooster;
import com.art5019.art5019s_injustice.powers.booster.PowerTypeBooster;
import com.art5019.art5019s_injustice.powers.booster.SummonLightningBooster;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

public class LevitationPower extends ToggleablePower{
    public LevitationPower(String defaultTranslatable, Identifier defaultIconSource, String defaultDescription) {
        super(defaultTranslatable, defaultIconSource, defaultDescription);
    }

    public LevitationPower() {
        super("art5019sinjustice.powertype.levitate.name",
                Identifier.fromNamespaceAndPath(MODID,""),
                "art5019sinjustice.powertype.levitate.description");
    }

    @Override
    public void tick(ServerPlayer serverPlayer) {
        serverPlayer.addDeltaMovement(new Vec3(0,0.4,0));
        serverPlayer.hurtMarked = true;
        serverPlayer.setPose(Pose.SLIDING);
    }


    @Override
    public PowerTypeBooster getBooster() {
        return new  EmptyPowerBooster();
    }
}
