package io.github.samispoggers.applesplusplus.item.consume

import io.github.samispoggers.applesplusplus.ApplesPlusPlus
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents
import net.minecraft.entity.LivingEntity
import net.minecraft.entity.attribute.EntityAttributeModifier
import net.minecraft.entity.attribute.EntityAttributes
import net.minecraft.entity.effect.StatusEffectInstance
import net.minecraft.entity.effect.StatusEffects
import net.minecraft.item.ItemStack
import net.minecraft.item.consume.ConsumeEffect
import net.minecraft.util.Identifier
import net.minecraft.world.World

class DiamondAppleConsumeEffect private constructor() : ConsumeEffect {

    companion object {
        @JvmField
        val INSTANCE = DiamondAppleConsumeEffect()
        val HEARTS_REDUCTION_ID = Identifier.of(ApplesPlusPlus.MOD_ID, "temp_half_hearts")
    }

    override fun getType(): ConsumeEffect.Type<out ConsumeEffect?> {
        return ConsumeEffect.Type.APPLY_EFFECTS
    }

    override fun onConsume(
        world: World?,
        stack: ItemStack?,
        user: LivingEntity
    ): Boolean {
        return applyTemporaryHalfHealth(user) and user.addStatusEffect(StatusEffectInstance(StatusEffects.STRENGTH, 15*20), user) and
                user.addStatusEffect(StatusEffectInstance(StatusEffects.HASTE, 15*20), user)
    }

    fun applyTemporaryHalfHealth(entity: LivingEntity?): Boolean {
        if (entity == null || entity.world.isClient || entity !is net.minecraft.server.network.ServerPlayerEntity) return false

        val attribute = entity.getAttributeInstance(EntityAttributes.MAX_HEALTH) ?: return false
        val targetHealth = 10.0 // 5 hearts

        if (attribute.value <= targetHealth) return false

        attribute.removeModifier(HEARTS_REDUCTION_ID)

        val reductionAmount = targetHealth - attribute.baseValue

        val modifier = EntityAttributeModifier(
            HEARTS_REDUCTION_ID,
            reductionAmount,
            EntityAttributeModifier.Operation.ADD_VALUE
        )

        attribute.addTemporaryModifier(modifier)

        if (entity.health > targetHealth.toFloat()) {
            entity.health = targetHealth.toFloat()
        }

        val server = entity.world?.server ?: return false

        TickScheduler.schedule(15 * 20) {
            val attr = entity.getAttributeInstance(EntityAttributes.MAX_HEALTH)
            attr?.removeModifier(HEARTS_REDUCTION_ID)

            val restoredMax = attr?.value ?: 20.0
            if (entity.health > restoredMax.toFloat()) {
                entity.health = restoredMax.toFloat()
            }
        }

        return true
    }

    object TickScheduler {
        private val tasks = mutableListOf<Pair<Int, () -> Unit>>()

        fun schedule(ticks: Int, action: () -> Unit) {
            tasks.add(Pair(ticks, action))
        }

        fun init() {
            ServerTickEvents.END_SERVER_TICK.register {
                val iterator = tasks.iterator()
                val updated = mutableListOf<Pair<Int, () -> Unit>>()

                while (iterator.hasNext()) {
                    val (ticksLeft, action) = iterator.next()
                    if (ticksLeft <= 1) {
                        action()
                    } else {
                        updated.add(Pair(ticksLeft - 1, action))
                    }
                }

                tasks.clear()
                tasks.addAll(updated)
            }
        }
    }
}
