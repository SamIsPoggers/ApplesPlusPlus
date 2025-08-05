package io.github.samispoggers.applesplusplus.client

import io.github.samispoggers.applesplusplus.ApplesPlusPlus
import io.github.samispoggers.applesplusplus.fluid.ModFluids
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry
import net.fabricmc.fabric.api.client.render.fluid.v1.SimpleFluidRenderHandler
import net.minecraft.util.Identifier

class ApplesPlusPlusClient : ClientModInitializer {

    override fun onInitializeClient() {
        ApplesPlusPlus.LOGGER.info("Apples++ Initialized on Client!")

        FluidRenderHandlerRegistry.INSTANCE.register(
            ModFluids.APPLE_STILL,
            ModFluids.APPLE_FLOWING,
            SimpleFluidRenderHandler(
                Identifier.of("minecraft", "block/water_still"), // Still texture
                Identifier.of("minecraft", "block/water_flow"),  // Flow texture
                0xFF8C42
            )
        )
    }
}
