package io.github.samispoggers.applesplusplus.event

import io.github.samispoggers.applesplusplus.item.ModItems
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents
import net.minecraft.entity.EquipmentSlot
import net.minecraft.network.packet.s2c.play.EntityPassengersSetS2CPacket
import net.minecraft.server.network.ServerPlayerEntity

object SaddelmetMonitor {
    fun register() {
        ServerTickEvents.END_SERVER_TICK.register { server ->
            for (player in server.playerManager.playerList) {
                val helmet = player.getEquippedStack(EquipmentSlot.HEAD)

                if (player.hasPassengers() && helmet.item != ModItems.SADDELMET) {
                    player.removeAllPassengers()

                    if (player is ServerPlayerEntity) {
                        player.networkHandler.sendPacket(EntityPassengersSetS2CPacket(player))
                    }
                }
            }
        }
    }
}
