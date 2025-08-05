package io.github.samispoggers.applesplusplus.datagen

import io.github.samispoggers.applesplusplus.item.ModItems
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider
import net.minecraft.registry.RegistryWrapper
import java.util.concurrent.CompletableFuture

class ModLanguageProvider(
    dataOutput: FabricDataOutput,
    registryLookup: CompletableFuture<RegistryWrapper.WrapperLookup>
) : FabricLanguageProvider(dataOutput, registryLookup) {

    override fun generateTranslations(
        wrapperLookup: RegistryWrapper.WrapperLookup,
        translationBuilder: TranslationBuilder
    ) {
        translationBuilder.add("itemgroup.applesplusplus.applesplusplus_items", "Apples++")

        translationBuilder.add(ModItems.IRON_APPLE, "Iron Apple")
        translationBuilder.add(ModItems.DIAMOND_APPLE, "Diamond Apple")
        translationBuilder.add(ModItems.NETHERITE_APPLE, "Netherite Apple")
        translationBuilder.add(ModItems.NOTCH_APPLE, "Notch Apple")
        translationBuilder.add(ModItems.COPPER_APPLE, "Copper Apple")
        translationBuilder.add(ModItems.RAW_IRON_APPLE, "Raw Iron Apple")
        translationBuilder.add(ModItems.RAW_GOLD_APPLE, "Raw Gold Apple")
        translationBuilder.add(ModItems.RAW_COPPER_APPLE, "Raw Copper Apple")
        translationBuilder.add(ModItems.ORANGE_APPLE, "Orange Apple")
        translationBuilder.add(ModItems.RED_CARROT, "Red Carrot")
        translationBuilder.add(ModItems.APPLE_ON_A_STICK, "Apple on a Stick")
        translationBuilder.add(ModItems.APPLE_INGOT, "Apple Ingot")
        translationBuilder.add(ModItems.APPLE_NUGGET, "Apple Nugget")
        translationBuilder.add(ModItems.APPLE_SWORD, "Apple Sword")
        translationBuilder.add(ModItems.BUCKET_OF_APPLE, "Bucket of Apple")
        translationBuilder.add(ModItems.LAPIS_APPLE, "Lapis Apple")
        translationBuilder.add(ModItems.WHEN_YOU_DONT_HAVE_ENOUGH_GOLD_AND_YOU_USE_SOME_LAPIS_INSTEAD_APPLE, "When-you-don't-have-enough-gold-and-you-use-some-lapis-instead Apple")
        translationBuilder.add(ModItems.PINEAPPLE, "Pineapple")
        translationBuilder.add(ModItems.OVERPRICED_APPLE, "Overpriced Apple")
        translationBuilder.add(ModItems.SADDELMET, "Saddelmet")
    }
}