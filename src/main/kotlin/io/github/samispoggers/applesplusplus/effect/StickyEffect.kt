package io.github.samispoggers.applesplusplus.effect

import net.minecraft.entity.LivingEntity
import net.minecraft.entity.effect.StatusEffect
import net.minecraft.entity.effect.StatusEffectCategory
import net.minecraft.server.world.ServerWorld
import net.minecraft.util.math.Vec3d
import net.minecraft.util.math.BlockPos

class StickyEffect(category: StatusEffectCategory, color: Int) : StatusEffect(category, color) {

    companion object {
        private const val VELOCITY_DAMPENING = 0.98
        private const val VELOCITY_OFFSET = 0.08
        private const val MAX_SLIDE_VELOCITY = -0.13
        private const val SLIDE_VELOCITY_CAP = -0.05
        private const val HORIZONTAL_SLOWDOWN = 0.6 // How much to slow horizontal movement
        private const val JUMP_REDUCTION = 0.3 // How much to reduce jump height (more aggressive)
    }

    // Check if entity's expanded hitbox is colliding with solid blocks
    private fun isCollidingWithBlocks(entity: LivingEntity, world: ServerWorld): Boolean {
        val entityBox = entity.boundingBox
        val expandedBox = entityBox.expand(0.0625, 0.0, 0.0625)

        val minX = (expandedBox.minX - 0.001).toInt()
        val maxX = (expandedBox.maxX + 0.001).toInt()
        val minY = (expandedBox.minY - 0.001).toInt()
        val maxY = (expandedBox.maxY + 0.001).toInt()
        val minZ = (expandedBox.minZ - 0.001).toInt()
        val maxZ = (expandedBox.maxZ + 0.001).toInt()

        for (x in minX..maxX) {
            for (y in minY..maxY) {
                for (z in minZ..maxZ) {
                    val blockPos = BlockPos(x, y, z)
                    val blockState = world.getBlockState(blockPos)

                    if (blockState.isAir) continue

                    val collisionShape = blockState.getCollisionShape(world, blockPos)
                    if (collisionShape.isEmpty) continue

                    val blockCollisionBox = collisionShape.boundingBox.offset(blockPos)

                    if (expandedBox.intersects(blockCollisionBox)) {
                        return true
                    }
                }
            }
        }

        return false
    }

    override fun applyUpdateEffect(world: ServerWorld, entity: LivingEntity, amplifier: Int): Boolean {
        val currentVelocity = entity.velocity
        var newVelocity = currentVelocity

        newVelocity = Vec3d(
            currentVelocity.x * HORIZONTAL_SLOWDOWN,
            currentVelocity.y,
            currentVelocity.z * HORIZONTAL_SLOWDOWN
        )

        if (!entity.isOnGround && currentVelocity.y < 0) {
            if (isCollidingWithBlocks(entity, world)) {
                val transformedY = transformVelocity(currentVelocity.y)

                if (transformedY < MAX_SLIDE_VELOCITY) {
                    val dampening = SLIDE_VELOCITY_CAP / transformedY
                    newVelocity = Vec3d(
                        currentVelocity.x * dampening,
                        reverseTransformVelocity(SLIDE_VELOCITY_CAP),
                        currentVelocity.z * dampening
                    )
                } else {
                    newVelocity = Vec3d(
                        newVelocity.x,
                        reverseTransformVelocity(SLIDE_VELOCITY_CAP),
                        newVelocity.z
                    )
                }
            }
        }

        if (currentVelocity.y > 0.05) {
            newVelocity = Vec3d(
                newVelocity.x,
                currentVelocity.y * JUMP_REDUCTION,
                newVelocity.z
            )
        }

        entity.velocity = newVelocity
        entity.velocityModified = true

        return true
    }

    private fun transformVelocity(velocity: Double): Double {
        return velocity / VELOCITY_DAMPENING + VELOCITY_OFFSET
    }

    private fun reverseTransformVelocity(velocity: Double): Double {
        return (velocity - VELOCITY_OFFSET) * VELOCITY_DAMPENING
    }

    override fun canApplyUpdateEffect(duration: Int, amplifier: Int): Boolean {
        return true
    }
}