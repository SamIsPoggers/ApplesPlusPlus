package io.github.samispoggers.applesplusplus.event

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents
import net.minecraft.network.packet.s2c.play.EntityPassengersSetS2CPacket

object DismountSyncHandler {
    private val lastMounts = mutableMapOf<Int, Int?>()

    fun register() {
        ServerTickEvents.END_SERVER_TICK.register { server ->
            for (player in server.playerManager.playerList) {
                val currentPassenger = player.firstPassenger
                val lastPassengerId = lastMounts[player.id]

                if (currentPassenger?.id != lastPassengerId) {
                    player.networkHandler.sendPacket(EntityPassengersSetS2CPacket(player))
                    lastMounts[player.id] = currentPassenger?.id
                }
            }
        }
    }
}
