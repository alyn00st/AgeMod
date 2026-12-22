package com.agemod.item;

import com.agemod.inventory.PortableCraftingMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class PortableCraftingTableItem extends Item {
    private static final Component CONTAINER_TITLE = Component.translatable("container.agemod.portable_crafting_table");

    public PortableCraftingTableItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            player.openMenu(new SimpleMenuProvider(
                    (containerId, playerInventory, p) -> new PortableCraftingMenu(
                            containerId,
                            playerInventory,
                            ContainerLevelAccess.create(level, p.blockPosition())
                    ),
                    CONTAINER_TITLE
            ));
            player.awardStat(Stats.INTERACT_WITH_CRAFTING_TABLE);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
