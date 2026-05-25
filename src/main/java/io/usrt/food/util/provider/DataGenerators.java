package io.usrt.food.util.provider;

import io.usrt.food.FoodForMood;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = FoodForMood.MODID)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        var generator = event.getGenerator();
        var packOutput = generator.getPackOutput();
        var existingFileHelper = event.getExistingFileHelper();

        // Регистрируем провайдер моделей (относится к клиентским ассетам)
        generator.addProvider(
                event.includeClient(),
                new CropBlockStateProvider(packOutput, existingFileHelper)
        );

        generator.addProvider(
                event.includeServer(),
                CropLootTableProvider.create(packOutput, event.getLookupProvider())
        );
    }
}
