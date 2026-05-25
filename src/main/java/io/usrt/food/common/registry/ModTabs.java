package io.usrt.food.common.registry;

import io.usrt.food.FoodForMood;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModTabs {
    // Create a Deferred Register to hold CreativeModeTabs which will all be registered under the "foodformood" namespace
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FoodForMood.MODID);

    // Creates a creative tab with the id "foodformood:example_tab" for the example item, that is placed after the combat tab
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> EXAMPLE_TAB = CREATIVE_MODE_TABS.register("ffm_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.foodformood")) //The language key for the title of your CreativeModeTab
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> ModItems.TOMATO.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(ModItems.TOMATO.get()); // Add the example item to the tab. For your own tabs, this method is preferred over the event
            }).build());
}
