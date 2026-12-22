package com.agemod.item;

import com.agemod.AgeMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AgeMod.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> AGEMOD_TAB =
            CREATIVE_MODE_TABS.register("agemod_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.agemod"))
                    .withTabsBefore(CreativeModeTabs.COMBAT)
                    .icon(() -> ModItems.FLINT_AXE.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.PORTABLE_CRAFTING_TABLE.get());
                        output.accept(ModItems.FLINT_AXE.get());
                        output.accept(ModItems.FLINT_PICKAXE.get());
                        output.accept(ModItems.FLINT_SHOVEL.get());
                        output.accept(ModItems.FLINT_SWORD.get());
                    })
                    .build());

    private ModCreativeTabs() {
    }

    public static void register(IEventBus modEventBus) {
        CREATIVE_MODE_TABS.register(modEventBus);
        modEventBus.addListener(ModCreativeTabs::addToVanillaTabs);
    }

    private static void addToVanillaTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.PORTABLE_CRAFTING_TABLE);
            event.accept(ModItems.FLINT_SHOVEL);
            event.accept(ModItems.FLINT_PICKAXE);
            event.accept(ModItems.FLINT_AXE);
        } else if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(ModItems.FLINT_SWORD);
            event.accept(ModItems.FLINT_AXE);
        }
    }
}
