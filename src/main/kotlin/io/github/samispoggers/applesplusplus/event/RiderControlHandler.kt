package io.github.samispoggers.applesplusplus.event

import io.github.samispoggers.applesplusplus.item.ModItems
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents
import net.minecraft.entity.Entity
import net.minecraft.server.network.ServerPlayerEntity
import net.minecraft.util.math.BlockPos
import net.minecraft.util.math.Box
import net.minecraft.world.World

object RiderControlHandler {
    fun register() {
        ServerTickEvents.END_SERVER_TICK.register { server ->

            for (rider in server.playerManager.playerList) {
                val mount = rider.vehicle
                if (mount is ServerPlayerEntity && rider.mainHandStack.item == ModItems.APPLE_ON_A_STICK) {

                    val speed = 0.25
                    val lookVec = rider.rotationVector.normalize()

                    val targetX: Double = mount.x + lookVec.x * speed
                    val targetZ: Double = mount.z + lookVec.z * speed
                    var targetY = mount.y

                    val world: World = mount.world
                    val stepHeight = 1.0

                    val currentPos = BlockPos(mount.x.toInt(), mount.y.toInt(), mount.z.toInt())
                    val targetPos = BlockPos(targetX.toInt(), mount.y.toInt(), targetZ.toInt())

                    val canMoveHorizontally = canMoveTo(world, mount, targetPos)

                    if (!canMoveHorizontally) {
                        val stepUpPos = BlockPos(targetX.toInt(), (mount.y + stepHeight).toInt(), targetZ.toInt())
                        if (canMoveTo(world, mount, stepUpPos)) {
                            targetY = mount.y + stepHeight
                        } else {
                            continue
                        }
                    }

                    mount.teleport(targetX, targetY, targetZ, false)
                }
            }
        }
    }

    private fun canMoveTo(world: World, entity: Entity, targetPos: BlockPos): Boolean {
        val offsetX = targetPos.x + 0.5 - entity.x
        val offsetY = targetPos.y - entity.y
        val offsetZ = targetPos.z + 0.5 - entity.z

        val movedBox: Box = entity.boundingBox.offset(offsetX, offsetY, offsetZ)
        val collisions = world.getBlockCollisions(entity, movedBox)

        return !collisions.iterator().hasNext()
    }
}