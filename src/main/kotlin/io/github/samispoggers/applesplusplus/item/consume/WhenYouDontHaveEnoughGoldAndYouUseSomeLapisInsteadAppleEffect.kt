package io.github.samispoggers.applesplusplus.item.consume

import net.minecraft.component.DataComponentTypes
import net.minecraft.component.type.ItemEnchantmentsComponent
import net.minecraft.entity.LivingEntity
import net.minecraft.entity.player.PlayerEntity
import net.minecraft.item.ItemStack
import net.minecraft.item.consume.ConsumeEffect
import net.minecraft.registry.entry.RegistryEntry
import net.minecraft.enchantment.Enchantment

class WhenYouDontHaveEnoughGoldAndYouUseSomeLapisInsteadAppleEffect private constructor(): ConsumeEffect {
    companion object {
        @JvmField
        val INSTANCE = WhenYouDontHaveEnoughGoldAndYouUseSomeLapisInsteadAppleEffect()
    }

    override fun getType(): ConsumeEffect.Type<out ConsumeEffect?>? {
        return ConsumeEffect.Type.PLAY_SOUND
    }

    override fun onConsume(
        world: net.minecraft.world.World?,
        stack: ItemStack?,
        user: LivingEntity
    ): Boolean {
        if (user is PlayerEntity) {
            removeRandomEnchantmentFromPlayer(user)
        }
        return true
    }

    fun removeRandomEnchantmentFromPlayer(player: PlayerEntity) {
        val inventory = player.inventory

        // Find all enchanted items
        val enchantedItems = mutableListOf<ItemStack>()

        // Check all inventory slots for enchanted items
        for (i in 0 until inventory.size()) {
            val stack = inventory.getStack(i)
            if (!stack.isEmpty) {
                val enchantments = stack.get(DataComponentTypes.ENCHANTMENTS)
                if (enchantments != null && !enchantments.isEmpty) {
                    enchantedItems.add(stack)
                }
            }
        }

        // If no enchanted items found, take 5 exp levels away
        if (enchantedItems.isEmpty()) {
            val currentLevel = player.experienceLevel
            val newLevel = (currentLevel - 5).coerceAtLeast(0)
            player.experienceLevel = newLevel

            // Also reset experience progress to 0 when removing levels
            if (newLevel == 0) {
                player.experienceProgress = 0.0f
            }

            println("No enchanted items found! Removed ${currentLevel - newLevel} experience levels from player")
            return
        }

        // Pick a random enchanted item
        val randomEnchantedItem = enchantedItems.random()
        val currentEnchantments = randomEnchantedItem.getOrDefault(DataComponentTypes.ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT)

        // Get all enchantments on this item as a list
        val enchantmentEntries = mutableListOf<Pair<RegistryEntry<Enchantment>, Int>>()

        // Iterate through all enchantments on the item
        for (entry in currentEnchantments.enchantmentEntries) {
            enchantmentEntries.add(Pair(entry.key, entry.intValue))
        }

        if (enchantmentEntries.isEmpty()) {
            // This shouldn't happen but just in case
            println("Selected item has no enchantments (this shouldn't happen)")
            return
        }

        // Pick a random enchantment from this item
        val randomEnchantmentPair = enchantmentEntries.random()
        val enchantmentEntry = randomEnchantmentPair.first
        val currentLevel = randomEnchantmentPair.second

        // Create new enchantments component
        val enchantmentsBuilder = ItemEnchantmentsComponent.Builder(currentEnchantments)

        if (currentLevel > 1) {
            // Reduce level by 1
            val newLevel = currentLevel - 1
            enchantmentsBuilder.set(enchantmentEntry, newLevel)
            println("Reduced ${enchantmentEntry.value().description().string} from level $currentLevel to level $newLevel on ${randomEnchantedItem.item.name.string}")
        } else {
            // Remove the enchantment completely
            enchantmentsBuilder.remove { entry -> entry == enchantmentEntry }
            println("Completely removed ${enchantmentEntry.value().description().string} from ${randomEnchantedItem.item.name.string}")
        }

        // Apply the new enchantments to the item
        randomEnchantedItem.set(DataComponentTypes.ENCHANTMENTS, enchantmentsBuilder.build())
    }
}