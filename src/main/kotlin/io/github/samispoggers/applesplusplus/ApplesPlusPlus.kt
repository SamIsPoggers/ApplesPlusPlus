package io.github.samispoggers.applesplusplus

import io.github.samispoggers.applesplusplus.block.ModBlocks
import io.github.samispoggers.applesplusplus.effect.ModEffects
import io.github.samispoggers.applesplusplus.event.DismountSyncHandler
import io.github.samispoggers.applesplusplus.event.OverpricedAppleHandler
import io.github.samispoggers.applesplusplus.event.PlayerMountHandler
import io.github.samispoggers.applesplusplus.event.RiderControlHandler
import io.github.samispoggers.applesplusplus.event.SaddelmetMonitor
import io.github.samispoggers.applesplusplus.fluid.ModFluids
import io.github.samispoggers.applesplusplus.item.ModItemGroups
import io.github.samispoggers.applesplusplus.item.ModItems
import io.github.samispoggers.applesplusplus.item.consume.DiamondAppleConsumeEffect
import net.fabricmc.api.ModInitializer
import net.fabricmc.fabric.api.loot.v3.LootTableEvents
import net.minecraft.loot.LootPool
import net.minecraft.loot.condition.RandomChanceLootCondition
import net.minecraft.loot.entry.ItemEntry
import net.minecraft.loot.provider.number.ConstantLootNumberProvider
import net.minecraft.util.Identifier
import org.slf4j.Logger
import org.slf4j.LoggerFactory


class ApplesPlusPlus : ModInitializer {

    companion object{
        const val MOD_ID = "applesplusplus"
        val LOGGER: Logger = LoggerFactory.getLogger(MOD_ID)
    }

    override fun onInitialize() {
        LOGGER.info("Initializing Apples++")

        ModItems.registerModItems()
        ModItemGroups.registerItemGroups()
        ModEffects.registerEffects()
        ModFluids.registerModFluids()
        ModBlocks.registerModBlocks()

        OverpricedAppleHandler.initialize()
        DiamondAppleConsumeEffect.TickScheduler.init()
        PlayerMountHandler.register()
        RiderControlHandler.register()
        DismountSyncHandler.register()
        SaddelmetMonitor.register()

        LootTableEvents.MODIFY.register(LootTableEvents.Modify { key, tableBuilder, source, registries ->
            if (source!!.isBuiltin
                && key!!.value == Identifier.of("minecraft", "chests/desert_pyramid")
            ) {
                val pool = LootPool.builder()
                    .rolls(ConstantLootNumberProvider.create(1f))
                    .conditionally(RandomChanceLootCondition.builder(0.01f))
                    .with(ItemEntry.builder(ModItems.NOTCH_APPLE))

                tableBuilder!!.pool(pool)
            }
        })

        LootTableEvents.MODIFY.register(LootTableEvents.Modify { key, tableBuilder, source, registries ->
            if (source!!.isBuiltin
                && key!!.value == Identifier.of("minecraft", "blocks/jungle_leaves")
            ) {
                val pool = LootPool.builder()
                    .rolls(ConstantLootNumberProvider.create(1f))
                    .conditionally(RandomChanceLootCondition.builder(0.25f))
                    .with(ItemEntry.builder(ModItems.PINEAPPLE))

                tableBuilder!!.pool(pool)
            }
        })
    }
}