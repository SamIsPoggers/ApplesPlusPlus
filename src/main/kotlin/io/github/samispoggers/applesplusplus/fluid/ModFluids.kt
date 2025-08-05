package io.github.samispoggers.applesplusplus.fluid

import io.github.samispoggers.applesplusplus.ApplesPlusPlus
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry
import net.minecraft.util.Identifier
import net.minecraft.fluid.FlowableFluid

object ModFluids {
    val APPLE_STILL: FlowableFluid = Registry.register(
        Registries.FLUID,
        Identifier.of(ApplesPlusPlus.MOD_ID, "apple_still"),
        AppleFluid.Still()
    )

    val APPLE_FLOWING: FlowableFluid = Registry.register(
        Registries.FLUID,
        Identifier.of(ApplesPlusPlus.MOD_ID, "apple_flowing"),
        AppleFluid.Flowing()
    )

    fun registerModFluids() {
        ApplesPlusPlus.LOGGER.info("Registering Mod Fluids!")
    }
}