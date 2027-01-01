package com.art5019.art5019s_injustice.powers.power_types.emissor_summoning;

import com.art5019.art5019s_injustice.helper.EmissorHelper;
import com.art5019.art5019s_injustice.helper.GeoHelper;
import com.art5019.art5019s_injustice.powers.CooldownAnswer;
import com.art5019.art5019s_injustice.powers.CooldownType;
import com.art5019.art5019s_injustice.powers.booster.EmptyPowerBooster;
import com.art5019.art5019s_injustice.powers.booster.PowerTypeBooster;
import com.art5019.art5019s_injustice.powers.power_types.abstractions.SelectablePowerType;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

public class SummonColdZone extends SelectablePowerType {
    private int zoneDuration;
    private int zoneRadius;

    public SummonColdZone(int zoneDuration, int zoneRadius) {
        this.zoneDuration = zoneDuration;
        this.zoneRadius = zoneRadius;
        super("art5019sinjustice.powertype.summon_cold_zone.name",
                Identifier.fromNamespaceAndPath(MODID,""),
                "art5019sinjustice.powertype.summon_cold_zone.description");
    }

    public SummonColdZone(String defaultTranslatable, Identifier defaultIconSource, String defaultDescription, int zoneDuration, int zoneRadius) {
        super(defaultTranslatable, defaultIconSource, defaultDescription);
        this.zoneDuration = zoneDuration;
        this.zoneRadius = zoneRadius;
    }

    @Override
    public CooldownAnswer use(ServerPlayer serverPlayer, boolean alreadyActive) {
        if(serverPlayer.level() instanceof ServerLevel serverLevel) {
            Vec3 collision = GeoHelper.rayCastTillHit(300, 0.5F, serverPlayer, serverLevel);
            if(collision == null) {
                return new CooldownAnswer(0, CooldownType.USE_THIS);
            }
            BlockPos hit = new BlockPos((int) collision.x, (int) collision.y, (int) collision.z);
            EmissorHelper.appendColdZone(serverLevel, hit, zoneDuration, zoneRadius);
            return new CooldownAnswer(0, CooldownType.USE_WRAPPER);
        }
        return new CooldownAnswer(0, CooldownType.USE_THIS);
    }

    @Override
    public PowerTypeBooster getBooster() {
        return new EmptyPowerBooster();
    }
}

