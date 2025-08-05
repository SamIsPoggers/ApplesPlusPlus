package io.github.samispoggers.applesplusplus.event

import io.github.samispoggers.applesplusplus.item.ModItems
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents
import net.minecraft.entity.damage.DamageSource
import net.minecraft.item.Items
import net.minecraft.server.MinecraftServer
import net.minecraft.text.Text
import net.minecraft.registry.RegistryKeys
import net.minecraft.registry.RegistryKey
import net.minecraft.util.Identifier

object OverpricedAppleHandler {
    private var lastDayTime = -1L
    private const val DAY_LENGTH = 24000L

    fun initialize() {
        ServerTickEvents.END_SERVER_TICK.register { server ->
            checkDailyApplePayment(server)
        }
    }

    private fun checkDailyApplePayment(server: MinecraftServer) {
        val overworld = server.getWorld(net.minecraft.world.World.OVERWORLD) ?: return
        val currentTime = overworld.timeOfDay
        val currentDay = currentTime / DAY_LENGTH
        val lastDay = lastDayTime / DAY_LENGTH

        if (lastDayTime != -1L && currentDay > lastDay) {
            // New day started, check all players
            for (player in server.playerManager.playerList) {
                if (hasOverpricedApple(player)) {
                    val appleCount = countApples(player)

                    if (appleCount >= 5) {
                        // Player has enough apples, subtract 5
                        removeApples(player, 5)
                        player.sendMessage(
                            Text.literal("§6Daily apple payment of 5 apples deducted for your Overpriced Apple!"),
                            false
                        )
                    } else {
                        killPlayerForInsufficientApples(player, server)

                        val deathMessage = Text.literal("§c${player.gameProfile.name} didn't have enough apples")
                        server.playerManager.broadcast(deathMessage, false)
                    }
                }
            }
        }

        lastDayTime = currentTime
    }

    private fun hasOverpricedApple(player: net.minecraft.server.network.ServerPlayerEntity): Boolean {
        val inventory = player.inventory

        for (i in 0 until inventory.size()) {
            val stack = inventory.getStack(i)
            if (stack.item == ModItems.OVERPRICED_APPLE) {
                return true
            }
        }

        return false
    }

    private fun countApples(player: net.minecraft.server.network.ServerPlayerEntity): Int {
        val inventory = player.inventory
        var appleCount = 0

        for (i in 0 until inventory.size()) {
            val stack = inventory.getStack(i)
            if (stack.item == Items.APPLE) {
                appleCount += stack.count
            }
        }

        return appleCount
    }

    private fun removeApples(player: net.minecraft.server.network.ServerPlayerEntity, amountToRemove: Int) {
        val inventory = player.inventory
        var remaining = amountToRemove

        for (i in 0 until inventory.size()) {
            if (remaining <= 0) break

            val stack = inventory.getStack(i)
            if (stack.item == Items.APPLE) {
                val toRemove = minOf(remaining, stack.count)
                stack.decrement(toRemove)
                remaining -= toRemove

                if (stack.isEmpty) {
                    inventory.setStack(i, net.minecraft.item.ItemStack.EMPTY)
                }
            }
        }

        inventory.markDirty()
    }

    private fun killPlayerForInsufficientApples(
        player: net.minecraft.server.network.ServerPlayerEntity,
        server: MinecraftServer
    ) {
        val damageTypeRegistry = server.registryManager.getOrThrow(RegistryKeys.DAMAGE_TYPE)
        val genericDamageType = damageTypeRegistry.getOrThrow(
            RegistryKey.of(RegistryKeys.DAMAGE_TYPE, Identifier.of("generic"))
        )

        val damageSource = DamageSource(genericDamageType)

        player.damage(player.world, damageSource, Float.MAX_VALUE)
    }
}