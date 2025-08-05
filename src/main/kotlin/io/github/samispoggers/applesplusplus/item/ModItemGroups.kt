package io.github.samispoggers.applesplusplus.item

import io.github.samispoggers.applesplusplus.ApplesPlusPlus
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup
import net.minecraft.item.ItemGroup
import net.minecraft.item.ItemStack
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry
import net.minecraft.text.Text
import net.minecraft.util.Identifier

object ModItemGroups {

    val APPLES_PLUS_PLUS_GROUP: ItemGroup = Registry.register(
        Registries.ITEM_GROUP,
        Identifier.of(ApplesPlusPlus.MOD_ID, "applesplusplus_items"),
        FabricItemGroup.builder()
            .icon { ItemStack(ModItems.IRON_APPLE) } // Change this to your main item
            .displayName(Text.translatable("itemgroup.applesplusplus.applesplusplus_items"))
            .entries { displayContext, entries ->
                // Add all your items here
                entries.add(ModItems.IRON_APPLE)
                entries.add(ModItems.DIAMOND_APPLE)
                entries.add(ModItems.NETHERITE_APPLE)
                entries.add(ModItems.NOTCH_APPLE)
                entries.add(ModItems.COPPER_APPLE)
                entries.add(ModItems.RAW_IRON_APPLE)
                entries.add(ModItems.RAW_GOLD_APPLE)
                entries.add(ModItems.RAW_COPPER_APPLE)
                entries.add(ModItems.ORANGE_APPLE)
                entries.add(ModItems.RED_CARROT)
                entries.add(ModItems.APPLE_ON_A_STICK)
                entries.add(ModItems.APPLE_INGOT)
                entries.add(ModItems.APPLE_NUGGET)
                entries.add(ModItems.APPLE_SWORD)
                entries.add(ModItems.BUCKET_OF_APPLE)
                entries.add(ModItems.LAPIS_APPLE)
                entries.add(ModItems.WHEN_YOU_DONT_HAVE_ENOUGH_GOLD_AND_YOU_USE_SOME_LAPIS_INSTEAD_APPLE)
                entries.add(ModItems.PINEAPPLE)
                entries.add(ModItems.OVERPRICED_APPLE)
                entries.add(ModItems.SADDELMET)
            }
            .build()
    )

    fun registerItemGroups() {
        ApplesPlusPlus.LOGGER.info("Registering Item Groups for ${ApplesPlusPlus.MOD_ID}")
    }
}