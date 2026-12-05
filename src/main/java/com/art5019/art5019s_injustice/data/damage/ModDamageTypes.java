package com.art5019.art5019s_injustice.data.damage;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.item.properties.numeric.Damage;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.damagesource.DamageSource;

public class ModDamageTypes {
    public static final Damage TORNADO_DAMAGE = new DamageSource(reg.holderLookup(Registries.DAMAGE_TYPE).getOrThrow(GENERIC));

}
