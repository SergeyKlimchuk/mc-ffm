package io.usrt.food.common.registry;

import io.usrt.food.FoodForMood;
import io.usrt.food.api.FfmFoodItem;
import io.usrt.food.api.FfmSeedItem;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FoodForMood.MODID);

    // Seeds
    public static final DeferredItem<Item> TOMATO_SEEDS = ITEMS.register("seeds/tomato",
            () -> new FfmSeedItem(ModBlocks.TOMATO_CROP.get(), new Item.Properties().stacksTo(64)));

    // Vegetables
    public static final DeferredItem<Item> TOMATO = ITEMS.register("food/tomato",
            () -> new FfmFoodItem(new Item.Properties().food(new FoodProperties.Builder()
                    .alwaysEdible().nutrition(3).saturationModifier(0.3f).fast().build())));
}
