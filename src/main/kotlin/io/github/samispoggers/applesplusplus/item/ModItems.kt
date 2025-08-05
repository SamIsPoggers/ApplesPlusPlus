package io.github.samispoggers.applesplusplus.item

import io.github.samispoggers.applesplusplus.ApplesPlusPlus
import io.github.samispoggers.applesplusplus.fluid.ModFluids
import net.minecraft.component.type.FoodComponents
import net.minecraft.item.BucketItem
import net.minecraft.item.Item
import net.minecraft.item.equipment.EquipmentType
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry
import net.minecraft.registry.RegistryKey
import net.minecraft.registry.RegistryKeys
import net.minecraft.util.Identifier

object ModItems {

    val IRON_APPLE = registerItem("iron_apple") { Item(it.food(ModFoodComponents.IRON_APPLE,
        ModFoodComponents.IRON_APPLE_EFFECT)) }

    val DIAMOND_APPLE = registerItem("diamond_apple") { Item(it.food(ModFoodComponents.DIAMOND_APPLE,
        ModFoodComponents.DIAMOND_APPLE_EFFECT)) }

    val NETHERITE_APPLE = registerItem("netherite_apple") { Item(it.food(ModFoodComponents.NETHERITE_APPLE,
        ModFoodComponents.NETHERITE_APPLE_EFFECT)) }

    val NOTCH_APPLE = registerItem("notch_apple") { Item(it.food(ModFoodComponents.NOTCH_APPLE,
        ModFoodComponents.NOTCH_APPLE_EFFECT)) }

    val COPPER_APPLE = registerItem("copper_apple") { Item(it.food(ModFoodComponents.COPPER_APPLE,
        ModFoodComponents.COPPER_APPLE_EFFECT)) }

    val RAW_IRON_APPLE = registerItem("raw_iron_apple") { Item(it.food(ModFoodComponents.RAW_IRON_APPLE,
        ModFoodComponents.RAW_IRON_APPLE_EFFECT)) }

    val RAW_GOLD_APPLE = registerItem("raw_gold_apple") { Item(it.food(ModFoodComponents.RAW_GOLD_APPLE,
        ModFoodComponents.RAW_GOLD_APPLE_EFFECT)) }

    val RAW_COPPER_APPLE = registerItem("raw_copper_apple") { Item(it.food(ModFoodComponents.RAW_COPPER_APPLE,
        ModFoodComponents.RAW_COPPER_APPLE_EFFECT)) }

    val ORANGE_APPLE = registerItem("orange_apple") { Item(it.food(ModFoodComponents.ORANGE_APPLE)) }

    val RED_CARROT = registerItem("red_carrot") { Item(it.food(ModFoodComponents.RED_CARROT)) }

    val APPLE_ON_A_STICK = registerItem("apple_on_a_stick") { Item(it.maxCount(1)) }

    val APPLE_INGOT = registerItem("apple_ingot") { Item(it.food(FoodComponents.APPLE)) }

    val APPLE_NUGGET = registerItem("apple_nugget") { Item(it.food(FoodComponents.APPLE)) }

    val APPLE_SWORD = registerItem("apple_sword") { Item(it.sword(ModToolMaterials.APPLE, 3f, -2.4f)
        .food(FoodComponents.APPLE, ModFoodComponents.APPLE_SWORD_EFFECT)) }

    val BUCKET_OF_APPLE = registerItem("bucket_of_apple") { BucketItem(ModFluids.APPLE_STILL, it.maxCount(1)) }

    val LAPIS_APPLE = registerItem("lapis_apple") { Item(it.food(FoodComponents.GOLDEN_APPLE,
        ModFoodComponents.LAPIS_APPLE_EFFECT)) }

    val WHEN_YOU_DONT_HAVE_ENOUGH_GOLD_AND_YOU_USE_SOME_LAPIS_INSTEAD_APPLE = registerItem("when_you_dont_have_enough_gold_and_you_use_some_lapis_instead_apple") { Item(it
        .food(FoodComponents.GOLDEN_APPLE, ModFoodComponents.WHEN_YOU_DONT_HAVE_ENOUGH_GOLD_AND_YOU_USE_SOME_LAPIS_INSTEAD_APPLE_EFFECT)) }

    val PINEAPPLE = registerItem("pineapple") { Item(it.food(ModFoodComponents.PINEAPPLE)) }

    val OVERPRICED_APPLE = registerItem("overpriced_apple") { Item(it) }

    val SADDELMET = registerItem("saddelmet") { Item(it.armor(ModArmorMaterials.SADDELMET_ARMOR_MATERIAL, EquipmentType.HELMET)) }

    private fun registerItem(name: String, function: (Item.Settings) -> Item): Item {
        return Registry.register(
            Registries.ITEM,
            Identifier.of(ApplesPlusPlus.MOD_ID, name),
            function(Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(ApplesPlusPlus.MOD_ID, name))))
        )
    }

    fun registerModItems() {
        ApplesPlusPlus.LOGGER.info("Registering Mod Items for ${ApplesPlusPlus.MOD_ID}")
    }
}