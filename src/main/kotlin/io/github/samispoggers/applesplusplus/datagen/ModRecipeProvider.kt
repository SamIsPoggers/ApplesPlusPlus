package io.github.samispoggers.applesplusplus.datagen

import io.github.samispoggers.applesplusplus.item.ModItems
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider
import net.minecraft.data.recipe.RecipeExporter
import net.minecraft.data.recipe.RecipeGenerator
import net.minecraft.data.recipe.ShapedRecipeJsonBuilder
import net.minecraft.item.Item
import net.minecraft.item.ItemStack
import net.minecraft.item.Items
import net.minecraft.recipe.book.RecipeCategory
import net.minecraft.registry.RegistryWrapper
import java.util.concurrent.CompletableFuture

class ModRecipeProvider(
    output: FabricDataOutput,
    registriesFuture: CompletableFuture<RegistryWrapper.WrapperLookup>
) : FabricRecipeProvider(output, registriesFuture) {

    override fun getRecipeGenerator(
        wrapperLookup: RegistryWrapper.WrapperLookup,
        recipeExporter: RecipeExporter
    ): RecipeGenerator {
        return object : RecipeGenerator(wrapperLookup, recipeExporter) {
            override fun generate() {
                fun createApple(input: Item, result: Item) {
                    createShaped(RecipeCategory.FOOD, result)
                        .pattern("MMM")
                        .pattern("MAM")
                        .pattern("MMM")
                        .input('M', input)
                        .input('A', Items.APPLE)
                        .criterion(hasItem(input), conditionsFromItem(input))
                        .offerTo(recipeExporter)
                }

                createApple(Items.IRON_INGOT, ModItems.IRON_APPLE)
                createApple(Items.DIAMOND, ModItems.DIAMOND_APPLE)
                createApple(Items.COPPER_INGOT, ModItems.COPPER_APPLE)
                createApple(Items.RAW_IRON, ModItems.RAW_IRON_APPLE)
                createApple(Items.RAW_GOLD, ModItems.RAW_GOLD_APPLE)
                createApple(Items.RAW_COPPER, ModItems.RAW_COPPER_APPLE)

                createShapeless(RecipeCategory.FOOD, ModItems.ORANGE_APPLE)
                    .input(Items.APPLE)
                    .input(Items.ORANGE_DYE)
                    .criterion(hasItem(Items.APPLE), conditionsFromItem(Items.APPLE))
                    .offerTo(recipeExporter)
                createShapeless(RecipeCategory.MISC, ModItems.APPLE_ON_A_STICK)
                    .input(Items.APPLE)
                    .input(Items.FISHING_ROD)
                    .criterion(hasItem(Items.APPLE), conditionsFromItem(Items.APPLE))
                    .offerTo(recipeExporter)
                createShapeless(RecipeCategory.COMBAT, ModItems.SADDELMET)
                    .input(Items.SADDLE)
                    .input(Items.LEATHER_HELMET)
                    .criterion(hasItem(Items.SADDLE), conditionsFromItem(Items.SADDLE))
                    .offerTo(recipeExporter)
                createShapeless(RecipeCategory.MISC, ModItems.BUCKET_OF_APPLE)
                    .input(Items.WATER_BUCKET)
                    .input(Items.APPLE)
                    .input(Items.SUGAR)
                    .criterion(hasItem(Items.APPLE), conditionsFromItem(Items.APPLE))
                    .offerTo(recipeExporter)
                offerNetheriteUpgradeRecipe(ModItems.DIAMOND_APPLE, RecipeCategory.FOOD, ModItems.NETHERITE_APPLE)
                createShaped(RecipeCategory.FOOD, ModItems.RED_CARROT)
                    .pattern("MMM")
                    .pattern("MAM")
                    .pattern("MMM")
                    .input('M', ModItems.APPLE_NUGGET)
                    .input('A', Items.CARROT)
                    .criterion(hasItem(ModItems.APPLE_NUGGET), conditionsFromItem(ModItems.APPLE_NUGGET))
                    .offerTo(recipeExporter)
                offerReversibleCompactingRecipes(RecipeCategory.MISC, ModItems.APPLE_NUGGET,
                    RecipeCategory.MISC, ModItems.APPLE_INGOT)
                createShaped(RecipeCategory.COMBAT, ModItems.APPLE_SWORD)
                    .pattern("M")
                    .pattern("M")
                    .pattern("S")
                    .input('M', ModItems.APPLE_INGOT)
                    .input('S', Items.STICK)
                    .criterion(hasItem(ModItems.APPLE_INGOT), conditionsFromItem(ModItems.APPLE_INGOT))
                    .offerTo(recipeExporter)
            }
        }
    }

    override fun getName(): String {
        return "ApplesPlusPlus Recipes"
    }
}