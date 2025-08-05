package io.github.samispoggers.applesplusplus.event

import io.github.samispoggers.applesplusplus.item.ModItems
import net.fabricmc.fabric.api.event.player.UseEntityCallback
import net.minecraft.entity.EquipmentSlot
import net.minecraft.entity.LivingEntity
import net.minecraft.item.ItemStack
import net.minecraft.network.packet.s2c.play.EntityPassengersSetS2CPacket
import net.minecraft.server.network.ServerPlayerEntity
import net.minecraft.util.ActionResult

object PlayerMountHandler {
    fun register() {
        UseEntityCallback.EVENT.register(UseEntityCallback { player, world, hand, entity, hitResult ->
            if (!world.isClient && entity is LivingEntity) {
                val targetPlayer = entity
                val helmet: ItemStack = targetPlayer.getEquippedStack(EquipmentSlot.HEAD)

                if (helmet.item == ModItems.SADDELMET && !player.hasVehicle() && player.mainHandStack.isEmpty) {

                    player.startRiding(targetPlayer)

                    if (targetPlayer is ServerPlayerEntity) {
                        targetPlayer.networkHandler.sendPacket(EntityPassengersSetS2CPacket(targetPlayer))

                    }

                    return@UseEntityCallback ActionResult.SUCCESS
                }
            }

            ActionResult.PASS
        })
    }
}