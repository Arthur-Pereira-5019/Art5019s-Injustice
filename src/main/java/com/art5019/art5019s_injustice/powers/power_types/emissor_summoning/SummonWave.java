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
import static net.minecraft.world.level.block.Blocks.WATER;

public class SummonWave extends SelectablePowerType {
    private SummonTornadoBooster booster;
    private float waveSpeed;
    private float waveStrength;
    private int waveDuration;

    public SummonWave(int waveDuration, float waveSpeed, float waveStrength, SummonTornadoBooster booster) {
        super("art5019sinjustice.powertype.summon_wave.name",
                Identifier.fromNamespaceAndPath(MODID,""),
                "art5019sinjustice.powertype.summon_wave.description");
        this.booster = booster;
        this.waveDuration = waveDuration;
        this.waveStrength = waveStrength;
        this.waveSpeed = waveSpeed;
    }

    public SummonWave(String defaultTranslatable, Identifier defaultIconSource, String defaultDescription, int waveDuration, float waveSpeed, float waveStrength, SummonTornadoBooster booster) {
        super(defaultTranslatable, defaultIconSource, defaultDescription);
        this.waveDuration = waveDuration;
        this.waveStrength = waveStrength;
        this.waveSpeed = waveSpeed;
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
                EmissorHelper.appendWave(serverLevel, hit, waveDuration, waveSpeed, waveStrength, serverPlayer.yHeadRot);
                System.out.println("folkswagen");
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
