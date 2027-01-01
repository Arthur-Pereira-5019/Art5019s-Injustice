package com.art5019.art5019s_injustice.powers.power_types;

import com.art5019.art5019s_injustice.helper.GeoHelper;
import com.art5019.art5019s_injustice.powers.CooldownAnswer;
import com.art5019.art5019s_injustice.powers.CooldownType;
import com.art5019.art5019s_injustice.powers.booster.PowerTypeBooster;
import com.art5019.art5019s_injustice.powers.booster.SummonLightningBooster;
import com.art5019.art5019s_injustice.powers.power_types.abstractions.SelectablePowerType;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

public class SummonLightning extends SelectablePowerType {
    private int radius;
    private int lightningPower;
    private SummonLightningBooster summonLightningBooster;


    public SummonLightning(String defaultTranslatable, Identifier defaultIconSource, String defaultDescription, int radius, int lightningPower, @Nullable SummonLightningBooster summonLightningBooster) {
        super(defaultTranslatable, defaultIconSource, defaultDescription);
        this.radius = radius;
        this.lightningPower = lightningPower;
        this.summonLightningBooster = summonLightningBooster;
    }

    public SummonLightning(int radius, int lightningPower, @Nullable SummonLightningBooster summonLightningBooster) {
        this.lightningPower = lightningPower;
        this.radius = radius;
        this.summonLightningBooster = summonLightningBooster;
        super("art5019sinjustice.powertype.summon_lightning.name",
                Identifier.fromNamespaceAndPath(MODID,""),
                "art5019sinjustice.powertype.summon_lightning.description");
    }

    @Override
    public CooldownAnswer use(ServerPlayer serverPlayer, boolean alreadyActive) {
        if(serverPlayer.level() instanceof ServerLevel serverLevel) {
            int radiusBoost = 0;
            int powerBoost = 0;
            if(summonLightningBooster != null) {
                radiusBoost = summonLightningBooster.radiusModifier(serverPlayer);
                powerBoost = summonLightningBooster.lightningPowerModifier(serverPlayer);
            }
            Vec3 collision = GeoHelper.rayCastTillHit(radius+radiusBoost, 0.5F, serverPlayer, serverLevel);
            if(collision == null || !serverLevel.canSeeSky(new BlockPos((int) collision.x, (int) collision.y + 1, (int) collision.z))) {
                return new CooldownAnswer(0, CooldownType.USE_THIS);
            }
            double x = collision.x;
            double y = collision.y;
            double z = collision.z;
            LightningBolt lightningBolt = EntityTypes.LIGHTNING_BOLT.create(serverLevel, EntitySpawnReason.TRIGGERED);
            if(lightningBolt != null) {
                serverLevel.explode(null, x, y+1, z, lightningPower+powerBoost, true, Level.ExplosionInteraction.MOB);
                serverLevel.addFreshEntity(lightningBolt);
                lightningBolt.snapTo(x, y, z, serverLevel.getRandom().nextFloat() * 360.0F, 0.0F);
                return new CooldownAnswer(0, CooldownType.USE_WRAPPER);
            } else {
                return new CooldownAnswer(0, CooldownType.USE_THIS);
            }
        }
        return new CooldownAnswer(0, CooldownType.USE_THIS);
    }

    @Override
    public PowerTypeBooster getBooster() {
        return this.summonLightningBooster;
    }
}
