package com.agemod.tag;

import com.agemod.AgeMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public final class ModBlockTags {
    public static final TagKey<Block> FLINT_DIRT = TagKey.create(
            Registries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(AgeMod.MODID, "flint_dirt")
    );

    private ModBlockTags() {
    }
}
