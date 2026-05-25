package io.usrt.food.util.provider;

import io.usrt.food.api.FfmCropBlock;
import io.usrt.food.common.registry.ModBlocks;
import io.usrt.food.common.registry.ModItems;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.Set;

public class CropBlockLootTables extends BlockLootSubProvider {

    public CropBlockLootTables(HolderLookup.Provider provider) {
        // Передаем пустой сет и стандартные флаги
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), provider);
    }

    @Override
    protected void generate() {

        // 1. УСЛОВИЕ ДЛЯ ТОМАТОВ: Блок должен иметь максимальный возраст (age = 3)
        var tomatoGrownCondition = LootItemBlockStatePropertyCondition
                .hasBlockStateProperties(ModBlocks.TOMATO_CROP.get())
                .setProperties(StatePropertiesPredicate.Builder.properties()
                        .hasProperty(FfmCropBlock.AGE, FfmCropBlock.MAX_AGE));

        // 2. ГЕНЕРАЦИЯ ЛУТА
        // Если использовать стандартный createCropDrops, выпадет 1 Томат и 1-4 семечка (с Удачей).
        // Но ты хотел "как у картошки" (выпадает несколько плодов N раз).
        // Для этого мы берем ванильный метод createCropDrops и модифицируем количество плодов.

        this.add(ModBlocks.TOMATO_CROP.get(),
                createCropDrops(
                        ModBlocks.TOMATO_CROP.get(), // Сам блок
                        ModItems.TOMATO.get(),       // Плод
                        ModItems.TOMATO_SEEDS.get(), // Семена
                        tomatoGrownCondition         // Условие (если выросло)
                ).apply(
                        // Добавляем функцию: если условие выполнено, плодов будет от 1 до 3 штук
                        SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F))
                                .when(tomatoGrownCondition)
                )
        );

        // --- Пример для Капусты (где MAX_AGE = 5), стандартный дроп (1 капуста, 1-2 семени) ---
//        var cabbageCondition = LootItemBlockStatePropertyCondition
//                .hasBlockStateProperties(ModBlocks.CABBAGE_CROP.get())
//                .setProperties(StatePropertiesPredicate.Builder.properties()
//                        .hasProperty(CropBlock6Stages.AGE, CropBlock6Stages.MAX_AGE));
//
//        this.add(ModBlocks.CABBAGE_CROP.get(),
//                createCropDrops(ModBlocks.CABBAGE_CROP.get(), ModItems.CABBAGE.get(), ModItems.CABBAGE_SEEDS.get(), cabbageCondition));

        // Если у тебя есть обычные блоки (например, руда или механизмы), они добавляются в 1 строчку:
        // this.dropSelf(ModBlocks.TITANIUM_BLOCK.get()); // Падает сам блок
    }

    // Этот метод обязателен: он говорит генератору, для каких блоков мы ДОЛЖНЫ создать лут-таблицы.
    // Если мы забудем прописать лут для какого-то блока из этого списка, игра выдаст ошибку при компиляции!
    @Override
    protected Iterable<Block> getKnownBlocks() {
        return (Iterable<Block>) ModBlocks.BLOCKS.getEntries().stream().map(DeferredHolder::get).toList();
    }
}
