package io.github.samispoggers.applesplusplus.block

import io.github.samispoggers.applesplusplus.ApplesPlusPlus
import io.github.samispoggers.applesplusplus.fluid.ModFluids
import net.minecraft.block.AbstractBlock
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry
import net.minecraft.registry.RegistryKey
import net.minecraft.registry.RegistryKeys
import net.minecraft.util.Identifier

object ModBlocks {
    val APPLE_FLUID: AppleFluidBlock = Registry.register(
        Registries.BLOCK,
        Identifier.of(ApplesPlusPlus.MOD_ID, "apple_fluid"),
        AppleFluidBlock(
            ModFluids.APPLE_STILL,
            AbstractBlock.Settings.create()
                .noCollision()
                .strength(100.0f)
                .dropsNothing()
                .liquid()
                .registryKey(RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(ApplesPlusPlus.MOD_ID, "apple_fluid")))
        )
    )

    fun registerModBlocks() {
        ApplesPlusPlus.LOGGER.info("Registering Mod Blocks!")
    }
}