package com.agemod.item;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public final class ModToolTiers {
    public static final Tier FLINT = new SimpleTier(
            BlockTags.INCORRECT_FOR_WOODEN_TOOL,
            90,
            3.5F,
            0.5F,
            10,
            () -> Ingredient.of(Items.FLINT)
    );

    private ModToolTiers() {
    }
}
