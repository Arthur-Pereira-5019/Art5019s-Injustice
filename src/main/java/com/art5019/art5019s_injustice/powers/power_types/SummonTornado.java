package com.art5019.art5019s_injustice.powers.power_types;

import com.art5019.art5019s_injustice.helper.EmissorHelper;
import com.art5019.art5019s_injustice.helper.GeoHelper;
import com.art5019.art5019s_injustice.powers.CooldownAnswer;
import com.art5019.art5019s_injustice.powers.CooldownType;
import com.art5019.art5019s_injustice.powers.booster.EmptyPowerBooster;
import com.art5019.art5019s_injustice.powers.booster.PowerTypeBooster;
import com.art5019.art5019s_injustice.powers.booster.SummonTornadoBooster;
import com.art5019.art5019s_injustice.powers.superpower.mutant.storm.StormTornadoBooster;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

public class SummonTornado extends PowerType {
    private int tornadoDuration;
    private float tornadoStrength;
    private SummonTornadoBooster booster;

    public SummonTornado(int tornadoDuration, float tornadoStrength, SummonTornadoBooster booster) {
        this.tornadoDuration = tornadoDuration;
        this.tornadoStrength = tornadoStrength;
        this.booster = booster;
        super("art5019sinjustice.powertype.summon_tornado.name",
                Identifier.fromNamespaceAndPath(MODID,""),
                "art5019sinjustice.powertype.summon_tornado.description");
    }

    public SummonTornado(String defaultTranslatable, Identifier defaultIconSource, String defaultDescription, int tornadoDuration, float tornadoStrength, SummonTornadoBooster booster) {
        super(defaultTranslatable, defaultIconSource, defaultDescription);
        this.tornadoDuration = tornadoDuration;
        this.tornadoStrength = tornadoStrength;
        this.booster = booster;
    }

    @Override
    public CooldownAnswer use(ServerPlayer serverPlayer) {
        if(serverPlayer.level() instanceof ServerLevel serverLevel) {
            Vec3 collision = GeoHelper.rayCastTillHit(300, 0.5F, serverPlayer, serverLevel);
            if(collision == null) {
                return new CooldownAnswer(0, CooldownType.USE_THIS);
            }
            BlockPos hit = new BlockPos((int) collision.x, (int) collision.y, (int) collision.z);
            EmissorHelper.appendTornado(serverLevel, hit, tornadoDuration, tornadoStrength + booster.strengthModifier(serverPlayer), serverPlayer.yHeadRot);
            return new CooldownAnswer(0, CooldownType.USE_WRAPPER);
        }
        return new CooldownAnswer(0, CooldownType.USE_THIS);
    }

    @Override
    public PowerTypeBooster getBooster() {
        return new StormTornadoBooster();
    }
}
