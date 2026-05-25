package io.usrt.food.common.registry;

import io.usrt.food.FoodForMood;
import io.usrt.food.api.FfmCropBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(FoodForMood.MODID);

    public static final DeferredBlock<FfmCropBlock> TOMATO_CROP = BLOCKS.register("crops/tomato",
            () -> new FfmCropBlock(BlockBehaviour.Properties.of().noCollission().randomTicks().sound(SoundType.CROP)));

}
