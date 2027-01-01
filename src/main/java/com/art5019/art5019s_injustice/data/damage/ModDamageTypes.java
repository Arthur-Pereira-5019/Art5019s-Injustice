package com.art5019.art5019s_injustice.data.damage;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.level.LevelAccessor;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

public class ModDamageTypes {
    public static final ResourceKey<DamageType> AIR_PRESSURE_DAMAGE = ResourceKey.create(Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath(MODID, "air_pressure"));
    public static final ResourceKey<DamageType> WATER_PRESSURE_DAMAGE = ResourceKey.create(Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath(MODID, "water_pressure"));
    public static final ResourceKey<DamageType> ACID_DAMAGE = ResourceKey.create(Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath(MODID, "acid"));

    private static DamageSource AIR_PRESSURE_DAMAGE_SOURCE;
    private static DamageSource ACID_RAIN_DAMAGE_SOURCE;
    private static DamageSource WATER_PRESSURE_DAMAGE_SOURCE;

    public static void bootstrap(LevelAccessor levelAccessor) {
         AIR_PRESSURE_DAMAGE_SOURCE = new DamageSource(levelAccessor.holderLookup(Registries.DAMAGE_TYPE).getOrThrow(AIR_PRESSURE_DAMAGE));
         ACID_RAIN_DAMAGE_SOURCE = new DamageSource(levelAccessor.holderLookup(Registries.DAMAGE_TYPE).getOrThrow(ACID_DAMAGE));
         WATER_PRESSURE_DAMAGE_SOURCE = new DamageSource(levelAccessor.holderLookup(Registries.DAMAGE_TYPE).getOrThrow(WATER_PRESSURE_DAMAGE));
    }

    public static DamageSource getAirPressureDamageSource() {
        return AIR_PRESSURE_DAMAGE_SOURCE;
    }

    public static DamageSource getAcidDamage() {
        return ACID_RAIN_DAMAGE_SOURCE;
    }


    public static DamageSource getWaterPressureDamageSource() {
        return WATER_PRESSURE_DAMAGE_SOURCE;
    }
}
