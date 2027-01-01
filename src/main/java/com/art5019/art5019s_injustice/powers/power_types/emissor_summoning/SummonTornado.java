package com.art5019.art5019s_injustice.powers.power_types.emissor_summoning;

import com.art5019.art5019s_injustice.helper.EmissorHelper;
import com.art5019.art5019s_injustice.helper.GeoHelper;
import com.art5019.art5019s_injustice.powers.CooldownAnswer;
import com.art5019.art5019s_injustice.powers.CooldownType;
import com.art5019.art5019s_injustice.powers.booster.PowerTypeBooster;
import com.art5019.art5019s_injustice.powers.booster.SummonTornadoBooster;
import com.art5019.art5019s_injustice.powers.power_types.abstractions.SelectablePowerType;
import com.art5019.art5019s_injustice.powers.superpower.mutant.storm.StormTornadoBooster;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.Vec3;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;
import static com.art5019.art5019s_injustice.data.emissors.VortexEmissor.calculateStartingPower;
import static net.minecraft.world.level.block.Blocks.WATER;

public class SummonTornado extends SelectablePowerType {
    private int tornadoDuration;
    private float
            tornadoStrength;
    private boolean canBeVortex;
    private SummonTornadoBooster booster;

    public SummonTornado(int tornadoDuration, float tornadoStrength, SummonTornadoBooster booster, boolean canBeVortex) {
        super("art5019sinjustice.powertype.summon_tornado.name",
                Identifier.fromNamespaceAndPath(MODID,""),
                "art5019sinjustice.powertype.summon_tornado.description");
        this.tornadoDuration = tornadoDuration;
        this.tornadoStrength = tornadoStrength;
        this.booster = booster;
        this.canBeVortex = canBeVortex;
    }

    public SummonTornado(String defaultTranslatable, Identifier defaultIconSource, String defaultDescription, int tornadoDuration, float tornadoStrength, SummonTornadoBooster booster) {
        super(defaultTranslatable, defaultIconSource, defaultDescription);
        this.tornadoDuration = tornadoDuration;
        this.tornadoStrength = tornadoStrength;
        this.booster = booster;
    }

    @Override
    public CooldownAnswer use(ServerPlayer serverPlayer, boolean alreadyActive) {
        if(serverPlayer.level() instanceof ServerLevel serverLevel) {
            Vec3 collision = GeoHelper.rayCastTillHit(300, 0.5F, serverPlayer, serverLevel, ClipContext.Fluid.SOURCE_ONLY);
            if(collision == null) {
                return new CooldownAnswer(0, CooldownType.USE_THIS);
            }
            BlockPos hit = new BlockPos((int) collision.x, (int) collision.y, (int) collision.z);
            if(serverLevel.getBlockState(hit).is(WATER)) {
                for (int i = 0; i < 60; i++) {
                    if(!serverLevel.getBlockState(hit.offset(0,-i,0)).is(WATER)) {
                        EmissorHelper.appendVortex(serverLevel, hit.offset(0,-i+1,0), tornadoDuration, calculateStartingPower(serverLevel, hit.offset(0,-i+1,0), tornadoStrength + booster.strengthModifier(serverPlayer)));
                        break;
                    }
                }
            } else {
                EmissorHelper.appendTornado(serverLevel, hit, tornadoDuration, tornadoStrength + booster.strengthModifier(serverPlayer), serverPlayer.yHeadRot);
            }
            return new CooldownAnswer(0, CooldownType.USE_WRAPPER);
        }
        return new CooldownAnswer(0, CooldownType.USE_THIS);
    }

    @Override
    public PowerTypeBooster getBooster() {
        return new StormTornadoBooster();
    }
}
