package com.art5019.art5019s_injustice.data.damage;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.level.LevelAccessor;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;
import static net.minecraft.world.damagesource.DamageTypes.GENERIC;

public class ModDamageTypes {
    public static final ResourceKey<DamageType> PRESSURE_DAMAGE = ResourceKey.create(Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath(MODID, "air_pressure"));
    public static final ResourceKey<DamageType> ACID_DAMAGE = ResourceKey.create(Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath(MODID, "acid"));

    private static DamageSource TORNADO_DAMAGE;
    private static DamageSource ACID_RAIN_DAMAGE;

    public static void bootstrap(LevelAccessor levelAccessor) {
         TORNADO_DAMAGE = new DamageSource(levelAccessor.holderLookup(Registries.DAMAGE_TYPE).getOrThrow(PRESSURE_DAMAGE));
         ACID_RAIN_DAMAGE = new DamageSource(levelAccessor.holderLookup(Registries.DAMAGE_TYPE).getOrThrow(ACID_DAMAGE));
    }

    public static DamageSource getTornadoDamage() {
        return TORNADO_DAMAGE;
    }

    public static DamageSource getAcidDamage() {
        return ACID_RAIN_DAMAGE;
    }
}
