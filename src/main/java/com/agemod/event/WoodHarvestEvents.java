package com.agemod.event;

import com.agemod.Config;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

public final class WoodHarvestEvents {
    private WoodHarvestEvents() {
    }

    public static void onHarvestCheck(PlayerEvent.HarvestCheck event) {
        if (!Config.REQUIRE_AXE_FOR_LOGS.getAsBoolean()) {
            return;
        }

        BlockState state = event.getTargetBlock();
        if (!state.is(BlockTags.LOGS)) {
            return;
        }

        Player player = event.getEntity();
        ItemStack heldItem = player.getMainHandItem();
        if (!isAxe(heldItem)) {
            event.setCanHarvest(false);
        }
    }

    private static boolean isAxe(ItemStack stack) {
        return !stack.isEmpty()
                && (stack.is(ItemTags.AXES) || stack.canPerformAction(ItemAbilities.AXE_DIG));
    }
}
