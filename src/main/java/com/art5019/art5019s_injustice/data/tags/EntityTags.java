package com.art5019.art5019s_injustice.data.tags;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.block.Block;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

public class EntityTags {
    public static final TagKey<EntityType<?>> BLIND_TOLERANCE = TagKey.create(
            Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(MODID, "blind_tolerance")
    );
}
