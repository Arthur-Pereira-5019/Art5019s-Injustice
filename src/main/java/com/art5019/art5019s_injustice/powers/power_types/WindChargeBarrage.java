package com.art5019.art5019s_injustice.powers.power_types;

import com.art5019.art5019s_injustice.powers.CooldownAnswer;
import com.art5019.art5019s_injustice.powers.CooldownType;
import com.art5019.art5019s_injustice.powers.booster.EmptyPowerBooster;
import com.art5019.art5019s_injustice.powers.booster.PowerTypeBooster;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.hurtingprojectile.windcharge.WindCharge;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.WindChargeItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;
import static com.art5019.art5019s_injustice.common.event.ServerLevelTick.queueServerWork;
import static net.minecraft.world.item.Items.WIND_CHARGE;

public class WindChargeBarrage extends PowerType{
    private int cadency;
    private int duration;

    public WindChargeBarrage(String defaultTranslatable, Identifier defaultIconSource, String defaultDescription, int cadency, int duration) {
        super(defaultTranslatable, defaultIconSource, defaultDescription);
    }

    public WindChargeBarrage(int cadency, int duration) {
        this.cadency = cadency;
        this.duration = duration;
        super("art5019sinjustice.powertype.wind_charge_barrage.name",
                Identifier.fromNamespaceAndPath(MODID,""),
                "art5019sinjustice.powertype.wind_charge_barrage.description");
    }

    @Override
    public CooldownAnswer use(ServerPlayer serverPlayer) {
        for(int i = 0; i < duration/cadency; i++) {
            queueServerWork(i*cadency, () -> attack(serverPlayer));
        }
        return new CooldownAnswer(0, CooldownType.USE_WRAPPER);
    }

    @Override
    public PowerTypeBooster getBooster() {
        return new EmptyPowerBooster();
    }

    private void attack(ServerPlayer serverPlayer) {
        Level level = serverPlayer.level();
        if(level instanceof ServerLevel serverLevel) {
            WindCharge windCharge = new WindCharge(serverPlayer, level, serverPlayer.position().x(), serverPlayer.getEyePosition().y(), serverPlayer.position().z());
            Projectile.spawnProjectileFromRotation(
                    (source, l, itemStack) -> windCharge,
                    serverLevel,
                    new ItemStack(WIND_CHARGE),
                    serverPlayer,
                    0.0F,
                    1.5F,
                    1.0F
            );
        }
    }
}
