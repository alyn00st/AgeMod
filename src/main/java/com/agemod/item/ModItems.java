package com.agemod.item;

import com.agemod.AgeMod;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AgeMod.MODID);

    public static final DeferredItem<PortableCraftingTableItem> PORTABLE_CRAFTING_TABLE = ITEMS.register(
            "portable_crafting_table",
            () -> new PortableCraftingTableItem(new Item.Properties().stacksTo(1))
    );

    public static final DeferredItem<SwordItem> FLINT_SWORD = ITEMS.register(
            "flint_sword",
            () -> new SwordItem(
                    ModToolTiers.FLINT,
                    new Item.Properties().attributes(SwordItem.createAttributes(ModToolTiers.FLINT, 3, -2.4F))
            )
    );

    public static final DeferredItem<ShovelItem> FLINT_SHOVEL = ITEMS.register(
            "flint_shovel",
            () -> new ShovelItem(
                    ModToolTiers.FLINT,
                    new Item.Properties().attributes(ShovelItem.createAttributes(ModToolTiers.FLINT, 1.5F, -3.0F))
            )
    );

    public static final DeferredItem<PickaxeItem> FLINT_PICKAXE = ITEMS.register(
            "flint_pickaxe",
            () -> new PickaxeItem(
                    ModToolTiers.FLINT,
                    new Item.Properties().attributes(PickaxeItem.createAttributes(ModToolTiers.FLINT, 1.0F, -2.8F))
            )
    );

    public static final DeferredItem<AxeItem> FLINT_AXE = ITEMS.register(
            "flint_axe",
            () -> new AxeItem(
                    ModToolTiers.FLINT,
                    new Item.Properties().attributes(AxeItem.createAttributes(ModToolTiers.FLINT, 6.5F, -3.2F))
            )
    );

    private ModItems() {
    }

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
