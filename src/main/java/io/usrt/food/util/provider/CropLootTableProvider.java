package io.usrt.food.util.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class CropLootTableProvider {
    public static LootTableProvider create(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
        return new LootTableProvider(
                output,
                Set.of(), // Пустой сет (не требует валидации внешних таблиц)
                List.of(
                        // Регистрируем наш генератор лута для блоков!
                        new LootTableProvider.SubProviderEntry(CropBlockLootTables::new, LootContextParamSets.BLOCK)
                ),
                provider
        );
    }
}
