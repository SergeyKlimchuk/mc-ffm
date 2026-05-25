package io.usrt.food.util.provider;

import io.usrt.food.FoodForMood;
import io.usrt.food.api.FfmCropBlock;
import io.usrt.food.common.registry.ModBlocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class CropBlockStateProvider extends BlockStateProvider {

    public CropBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, FoodForMood.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        getVariantBuilder(ModBlocks.TOMATO_CROP.get()).forAllStates(state -> {
            var age = state.getValue(FfmCropBlock.AGE);

            // 1. Имя самого JSON-файла модели, который сгенерируется в папке models/block/crops/
            var modelName = "tomato_crop_stage" + age;

            // 2. Путь к твоей реальной картинке (без расширения .png).
            // modLoc() автоматически превратит эту строку в "foodformood:block/crops/tomato_stageX"
            var texturePath = "block/crops/tomato_stage" + age;

            // 3. Создаем модель "крестиком" и привязываем именно твою текстуру
            var model = models().cross(modelName, modLoc(texturePath)).renderType("cutout");

            return new ConfiguredModel[]{new ConfiguredModel(model)};
        });
    }
}
