package io.github.samispoggers.applesplusplus.client

import io.github.samispoggers.applesplusplus.datagen.ModLanguageProvider
import io.github.samispoggers.applesplusplus.datagen.ModModelProvider
import io.github.samispoggers.applesplusplus.datagen.ModRecipeProvider
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator

class ApplesPlusPlusDataGenerator : DataGeneratorEntrypoint {
    override fun onInitializeDataGenerator(fabricDataGenerator: FabricDataGenerator) {
        val pack = fabricDataGenerator.createPack()

        pack.addProvider(::ModModelProvider)
        pack.addProvider(::ModRecipeProvider)
        pack.addProvider(::ModLanguageProvider)
    }
}
