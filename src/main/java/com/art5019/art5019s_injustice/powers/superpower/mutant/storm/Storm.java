package com.art5019.art5019s_injustice.powers.superpower.mutant.storm;

import com.art5019.art5019s_injustice.data.common.TextDecoration;
import com.art5019.art5019s_injustice.data.emissors.Emissor;
import com.art5019.art5019s_injustice.powers.Power;
import com.art5019.art5019s_injustice.powers.power_types.*;
import com.art5019.art5019s_injustice.powers.power_types.emissor_summoning.*;
import com.art5019.art5019s_injustice.powers.power_types.resistances.ColdResistance;
import com.art5019.art5019s_injustice.powers.power_types.resistances.WindWithstanding;
import com.art5019.art5019s_injustice.powers.superpower.Superpower;
import net.minecraft.server.level.ServerPlayer;

import java.util.ArrayList;
import java.util.List;

public class Storm extends Superpower {
    private static Storm storm;
    private Storm() {
        List<Power> powers = new ArrayList<>();
        Power revokeTornado = new Power(null,
                null,
                new RevokeTornado(300, 8),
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
                1);
        Power summonLightning = new Power(null,
                null,
                new SummonLightning(300, 2, new StormLightningBooster()),
                null,
                null,
                2400,
                null,
                2);
        Power revokeMist = new Power(null,
                null,
                new RevokeMist(300, 32),
                null,
                null,
                1200,
                null,
                3);
        Power summonMist = new Power(null,
                revokeMist,
                new SummonMist(4800, 96),
                null,
                null,
                6000,
                null,
                4);
        Power reduceWeather = new Power(null,
                null,
                new WeatherShifting(-1),
                null,
                null,
                3600,
                null,
                5);
        Power addWeather = new Power(null,
                reduceWeather,
                new WeatherShifting(1),
                null,
                null,
                3600,
                null,
                6);
        Power revokeColdZone = new Power(null, null, new RevokeColdZone(1800,64), null, null, 2400, null, 7);
        Power addColdZone = new Power(null,
                revokeColdZone,
                new SummonColdZone(1800, 32),
                null,
                null,
                3600,
                null,
                8);
        Power devolveWeather = new Power(null,
                null,
                new DevolveWeather(32, 200, Emissor.class),
                null,
                null,
                800,
                null,
                9);
        Power evolveWeather = new Power(null,
                devolveWeather,
                new EnhanceWeather(32, 200, Emissor.class),
                null,
                null,
                800,
                null,
                10);
        Power superChargeBarrage = new Power(null,
                null,
                new WindChargeBarrage(2,30),
                null,
                null,
                900,
                null,
                11);
        Power windChargeBarrage = new Power(null,
                superChargeBarrage,
                new WindChargeBarrage(5,40),
                null,
                null,
                100,
                null,
                12);
        Power windWithstand = new Power(null, 13, new WindWithstanding(3));
        Power levitation = new Power(null,
                null,
                new LevitationPower(),
                null,
                null,
                800,
                null,
                13);
        Power summonWave = new Power(null,
                null,
                new SummonWave(400,1F,3,new StormTornadoBooster()),
                null,
                null,
                800,
                null,
                14);
        Power coldResistance = new Power(null, 15, new ColdResistance());
        Power weatherSensing = new Power(null, 16, new WeatherSensing());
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
