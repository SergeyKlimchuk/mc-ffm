package io.usrt.food.api;

import io.usrt.food.common.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public class FfmCropBlock extends CropBlock {
    // 1. Задаем наш новый максимальный возраст (3)
    public static final int MAX_AGE = 3;

    // 2. Создаем новое свойство "age", которое принимает значения только от 0 до 3
    public static final IntegerProperty AGE = IntegerProperty.create("age", 0, MAX_AGE);

    public FfmCropBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected ItemLike getBaseSeedId() {
        return ModItems.TOMATO_SEEDS.get();
    }

    // 3. Говорим движку, что максимальный возраст теперь 3
    @Override
    public int getMaxAge() {
        return MAX_AGE;
    }

    // 4. Говорим движку использовать НАШЕ свойство AGE вместо ванильного
    @Override
    public IntegerProperty getAgeProperty() {
        return AGE;
    }

    // 5. КРИТИЧЕСКИ ВАЖНО: Регистрируем наше свойство в определении состояний блока
    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        // Добавляем именно наше свойство AGE (0-3)
        builder.add(AGE);
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        int currentAge = state.getValue(getAgeProperty());

         int newAge = currentAge + random.nextInt(2) + 1;

        // Защита от переполнения: следим, чтобы новый возраст не превысил максимальный
        if (newAge > getMaxAge()) {
            newAge = getMaxAge();
        }

        // Применяем новое состояние блока к миру (цифра 2 означает, что мы хотим обновить мир на клиентах)
        level.setBlock(pos, state.setValue(getAgeProperty(), newAge), 2);
    }
}
