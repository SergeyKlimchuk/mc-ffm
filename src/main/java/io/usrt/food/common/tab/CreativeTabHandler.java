package io.usrt.food.common.tab;

import io.usrt.food.FoodForMood;
import io.usrt.food.common.registry.ModBlocks;
import io.usrt.food.common.registry.ModItems;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

@EventBusSubscriber(modid = FoodForMood.MODID, value = Dist.CLIENT)
public class CreativeTabHandler {
    private CreativeTabHandler() { }

    @SubscribeEvent
    public static void addItemsToTabs(BuildCreativeModeTabContentsEvent event) {

        // 1. СТРОГО ПРОВЕРЯЕМ вкладку!
        // Если не сделать эту проверку, твоя еда/блоки добавятся абсолютно во ВСЕ вкладки (включая зелья, механизмы и спавнеры).
        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) { // Или BUILDING_BLOCKS

            // Метод getEntries() возвращает коллекцию всех зарегистрированных холдеров.
            // Перебираем их и добавляем каждый в текущую вкладку.
            ModItems.ITEMS.getEntries().forEach(deferredItem -> {
                event.accept(deferredItem.get()); // .get() достает сам Item из оболочки DeferredItem
            });

        }

        // Пример добавления в другую ванильную вкладку
        if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            // Если в будущем тебе понадобится добавить из реестра блоков:
            ModBlocks.BLOCKS.getEntries().forEach(deferredBlock -> {
                event.accept(deferredBlock.get());
            });
        }
    }
}
