package com.art5019.art5019s_injustice.data.tags;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.neoforged.fml.common.Mod;

import static com.art5019.art5019s_injustice.Art5019sInjustice.MODID;

@Mod(MODID)
public class BlockTags {
    public static final TagKey<Block> FOREST_BLOCKS = TagKey.create(
            Registries.BLOCK,
            Identifier.fromNamespaceAndPath(MODID, "forest_blocks")
    );
}
