package io.github.samispoggers.applesplusplus.item.consume

import net.minecraft.component.DataComponentTypes
import net.minecraft.component.type.ItemEnchantmentsComponent
import net.minecraft.entity.LivingEntity
import net.minecraft.entity.player.PlayerEntity
import net.minecraft.item.ItemStack
import net.minecraft.item.consume.ConsumeEffect
import net.minecraft.registry.RegistryKeys
import net.minecraft.sound.SoundEvents

class LapisAppleConsumeEffect private constructor(): ConsumeEffect{
    companion object{
        @JvmField
        val INSTANCE = LapisAppleConsumeEffect()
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
            randomlyEnchantPlayerItem(user)
            user.playSound(SoundEvents.BLOCK_ENCHANTMENT_TABLE_USE, 100F, 1F)
        }
        return true
    }

    fun randomlyEnchantPlayerItem(player: PlayerEntity) {
        val inventory = player.inventory

        // Get all non-empty inventory slots using getStack method
        val nonEmptyStacks = mutableListOf<ItemStack>()

        // Check all inventory slots (0-40: main inventory, armor, and offhand)
        // Main inventory: slots 0-35 (hotbar 0-8, main inventory 9-35)
        // Armor: slots 36-39 (boots, leggings, chestplate, helmet)
        // Offhand: slot 40
        for (i in 0 until inventory.size()) {
            val stack = inventory.getStack(i)
            if (!stack.isEmpty) {
                nonEmptyStacks.add(stack)
            }
        }

        // If no items found, return
        if (nonEmptyStacks.isEmpty()) {
            return
        }

        // Pick a random item stack
        val randomItemStack = nonEmptyStacks.random()

        // Get all available enchantments from the world's registry manager
        val enchantmentRegistry = player.world.registryManager.getOrThrow(RegistryKeys.ENCHANTMENT)
        val allEnchantments = enchantmentRegistry.streamEntries().toList()

        if (allEnchantments.isEmpty()) {
            return
        }

        // Pick a random enchantment
        val randomEnchantmentEntry = allEnchantments.random()

        // Get current enchantments on the item using the data component system
        val currentEnchantments = randomItemStack.getOrDefault(DataComponentTypes.ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT)

        // Check if the enchantment already exists on the item
        val currentLevel = currentEnchantments.getLevel(randomEnchantmentEntry)
        val newLevel = if (currentLevel > 0) currentLevel + 1 else 1

        // Create new enchantments component with the added/updated enchantment
        val enchantmentsBuilder = ItemEnchantmentsComponent.Builder(currentEnchantments)
        enchantmentsBuilder.set(randomEnchantmentEntry, newLevel)

        // Apply the new enchantments to the item
        randomItemStack.set(DataComponentTypes.ENCHANTMENTS, enchantmentsBuilder.build())

        println("Applied ${randomEnchantmentEntry.value().description().string} level $newLevel to ${randomItemStack.item.name.string}")
    }
}