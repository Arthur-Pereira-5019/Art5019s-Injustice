package com.art5019.art5019s_injustice.powers.power_types;

import com.art5019.art5019s_injustice.data.emissors.Emissor;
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
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

public class EnhanceWeather extends SelectablePowerType {
    private int searchRadius;
    private int radius;
    private final Class<? extends Emissor> searchFor;

    public EnhanceWeather(String defaultTranslatable, Identifier defaultIconSource, String defaultDescription, int searchRadius, int radius, Class<? extends Emissor> searchFor) {
        super(defaultTranslatable, defaultIconSource, defaultDescription);
        this.searchRadius = searchRadius;
        this.radius = radius;
        this.searchFor = searchFor;
    }

    public EnhanceWeather(int searchRadius, int radius, Class<? extends Emissor> searchFor) {
        super("art5019sinjustice.powertype.enhance_weather.name", Identifier.fromNamespaceAndPath(MODID,""), "art5019sinjustice.powertype.revoke_tornado.description");
        this.searchRadius = searchRadius;
        this.radius = radius;
        this.searchFor = searchFor;
    }

    public int getRadius() {
        return radius;
    }

    public int getSearchRadius() {
        return searchRadius;
    }

    @Override
    public CooldownAnswer use(ServerPlayer serverPlayer, boolean alreadyActive) {
        if(serverPlayer.level() instanceof ServerLevel serverLevel) {
            Vec3 collision = GeoHelper.rayCastTillHit(this.getSearchRadius(), 0.5F, serverPlayer, serverLevel);
            if(collision == null) {
                return new CooldownAnswer(0, CooldownType.USE_THIS);
            }
            BlockPos hit = new BlockPos((int) collision.x, (int) collision.y, (int) collision.z);

            if(GeoHelper.findBlockInRadius(hit, serverLevel, 4, Blocks.POTENT_SULFUR)) {
                EmissorHelper.appendAcidRain(serverLevel, hit.offset(0,8,0), 400, 2);
                return new CooldownAnswer(0, CooldownType.USE_WRAPPER);
            }
            if(EmissorHelper.enhanceNearestEmissor(serverLevel, hit, this.getRadius(), searchFor, 1)) {
                return new CooldownAnswer(0, CooldownType.USE_WRAPPER);
            }

        }
        return new CooldownAnswer(0, CooldownType.USE_THIS);
    }

    @Override
    public PowerTypeBooster getBooster() {
        return new EmptyPowerBooster();
    }
}
