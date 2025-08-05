package io.github.samispoggers.applesplusplus.datagen

import io.github.samispoggers.applesplusplus.item.ModItems
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput
import net.minecraft.client.data.BlockStateModelGenerator
import net.minecraft.client.data.ItemModelGenerator
import net.minecraft.client.data.Models

class ModModelProvider(output: FabricDataOutput) : FabricModelProvider(output) {

    override fun generateBlockStateModels(blockStateModelGenerator: BlockStateModelGenerator) {
    }

    override fun generateItemModels(itemModelGenerator: ItemModelGenerator) {
        itemModelGenerator.register(ModItems.IRON_APPLE, Models.GENERATED)
        itemModelGenerator.register(ModItems.DIAMOND_APPLE, Models.GENERATED)
        itemModelGenerator.register(ModItems.NETHERITE_APPLE, Models.GENERATED)
        itemModelGenerator.register(ModItems.NOTCH_APPLE, Models.GENERATED)
        itemModelGenerator.register(ModItems.COPPER_APPLE, Models.GENERATED)
        itemModelGenerator.register(ModItems.RAW_IRON_APPLE, Models.GENERATED)
        itemModelGenerator.register(ModItems.RAW_GOLD_APPLE, Models.GENERATED)
        itemModelGenerator.register(ModItems.RAW_COPPER_APPLE, Models.GENERATED)
        itemModelGenerator.register(ModItems.ORANGE_APPLE, Models.GENERATED)
        itemModelGenerator.register(ModItems.RED_CARROT, Models.GENERATED)
        itemModelGenerator.register(ModItems.APPLE_INGOT, Models.GENERATED)
        itemModelGenerator.register(ModItems.APPLE_NUGGET, Models.GENERATED)
        itemModelGenerator.register(ModItems.BUCKET_OF_APPLE, Models.GENERATED)
        itemModelGenerator.register(ModItems.LAPIS_APPLE, Models.GENERATED)
        itemModelGenerator.register(ModItems.WHEN_YOU_DONT_HAVE_ENOUGH_GOLD_AND_YOU_USE_SOME_LAPIS_INSTEAD_APPLE, Models.GENERATED)
        itemModelGenerator.register(ModItems.PINEAPPLE, Models.GENERATED)
        itemModelGenerator.register(ModItems.OVERPRICED_APPLE, Models.GENERATED)
        itemModelGenerator.register(ModItems.SADDELMET, Models.GENERATED)

        itemModelGenerator.register(ModItems.APPLE_ON_A_STICK, Models.HANDHELD)
        itemModelGenerator.register(ModItems.APPLE_SWORD, Models.HANDHELD)
    }
}