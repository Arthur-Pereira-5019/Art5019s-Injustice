package com.art5019.art5019s_injustice.powers.superpower.mutant.storm;

import com.art5019.art5019s_injustice.data.common.TextDecoration;
import com.art5019.art5019s_injustice.data.emissors.Emissor;
import com.art5019.art5019s_injustice.data.emissors.MistEmissor;
import com.art5019.art5019s_injustice.powers.Power;
import com.art5019.art5019s_injustice.powers.power_types.*;
import com.art5019.art5019s_injustice.powers.power_types.abstractions.MultiPower;
import com.art5019.art5019s_injustice.powers.power_types.emissor_summoning.*;
import com.art5019.art5019s_injustice.powers.power_types.resistances.ColdResistance;
import com.art5019.art5019s_injustice.powers.power_types.resistances.WindWithstanding;
import com.art5019.art5019s_injustice.powers.superpower.Superpower;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

import java.util.ArrayList;
import java.util.List;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

public class Storm extends Superpower {
    private static Storm storm;
    private Storm() {
        List<Power> powers = new ArrayList<>();
        Power revokeTornado = new Power(null,
                null,
                new MultiPower("revoke_multi_vortex",
                        new RevokeTornado(300,8),
                        new RevokeVortex(300,8)),
                null,
                null,
                1200,
                null,
                1);
        Power summonTornado = new Power(null,
                revokeTornado,
                new SummonTornado(500, 3F, new StormTornadoBooster(), true),
                null,
                null,
                6000,
                null,
                2);
        Power summonLightningStrong = new Power("art5019sinjustice.superpower.storm.power.summon_strong_lightning",
                null,
                new SummonLightning(300, 3, new StormLightningBooster()),
                Identifier.fromNamespaceAndPath(MODID,"textures/gui/power_icons/summon_stronger_lightning.png"),
                null,
                3200,
                null,
                3);
        Power summonLightning = new Power(null,
                summonLightningStrong,
                new SummonLightning(300, 2, new StormLightningBooster()),
                null,
                null,
                2400,
                null,
                4);
        Power revokeMist = new Power(null,
                null,
                new MultiPower("revoke_mist",
                        new RevokeMist(300, 32),
                        new RevokeEmissorIfAffecting(MistEmissor.class)),
                null,
                null,
                1200,
                null,
                5);
        Power summonMist = new Power(null,
                revokeMist,
                new SummonMist(4800, 96),
                null,
                null,
                6000,
                null,
                6);
        Power reduceWeather = new Power(null,
                null,
                new WeatherShifting(-1),
                Identifier.fromNamespaceAndPath(MODID,"textures/gui/power_icons/weather_shifting_2.png"),
                null,
                3600,
                null,
                7);
        Power addWeather = new Power(null,
                reduceWeather,
                new WeatherShifting(1),
                null,
                null,
                3600,
                null,
                8);
        Power revokeColdZone = new Power(null, null, new RevokeColdZone(1800,64), null, null, 2400, null, 9);
        Power addColdZone = new Power(null,
                revokeColdZone,
                new SummonColdZone(1800, 32),
                null,
                null,
                3600,
                null,
                10);
        Power devolveWeather = new Power(null,
                null,
                new DevolveWeather(32, 200, Emissor.class),
                null,
                null,
                800,
                null,
                11);
        Power evolveWeather = new Power(null,
                devolveWeather,
                new EnhanceWeather(32, 200, Emissor.class),
                null,
                null,
                800,
                null,
                12);
        Power superChargeBarrage = new Power("art5019sinjustice.superpower.storm.power.super_charge_barrage",
                null,
                new WindChargeBarrage(2,30),
                null,
                null,
                900,
                null,
                13);
        Power windChargeBarrage = new Power(null,
                superChargeBarrage,
                new WindChargeBarrage(5,40),
                null,
                null,
                100,
                null,
                14);
        Power windWithstand = new Power(null, 15, new WindWithstanding(3));
        Power levitation = new Power(null,
                null,
                new FlightPower(),
                null,
                null,
                800,
                null,
                16);
        Power summonWave = new Power(null,
                null,
                new SummonWave(400,1F,3,new StormTornadoBooster()),
                null,
                null,
                800,
                null,
                17);
        Power coldResistance = new Power(null, 18, new ColdResistance());
        Power weatherSensing = new Power(null, 19, new WeatherSensing());
        powers.add(summonTornado);
        powers.add(summonLightning);
        powers.add(summonMist);
        powers.add(addWeather);
        powers.add(addColdZone);
        powers.add(evolveWeather);
        powers.add(windChargeBarrage);
        powers.add(levitation);
        powers.add(summonWave);
        powers.add(windWithstand);
        powers.add(coldResistance);
        powers.add(coldResistance);
        powers.add(weatherSensing);
        super(powers, 1, TextDecoration.PURPLE, "storm", 2);
    }


    @Override
    public void onGain(ServerPlayer serverPlayer) {

    }

    public static Storm getInstance() {
        if(storm == null) {
            storm = new Storm();
        }
        return storm;
    }
}
