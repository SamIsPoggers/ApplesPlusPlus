package io.github.samispoggers.applesplusplus.item.consume

import net.minecraft.entity.LivingEntity
import net.minecraft.entity.effect.StatusEffectInstance
import net.minecraft.entity.effect.StatusEffects
import net.minecraft.item.ItemStack
import net.minecraft.item.consume.ConsumeEffect
import net.minecraft.world.World

class NotchAppleConsumeEffect private constructor() : ConsumeEffect {

    companion object {
        @JvmField
        val INSTANCE = NotchAppleConsumeEffect()
    }

    override fun getType(): ConsumeEffect.Type<out ConsumeEffect?>? {
        return ConsumeEffect.Type.APPLY_EFFECTS
    }

    override fun onConsume(
        world: World,
        stack: ItemStack,
        user: LivingEntity
    ): Boolean {
        return user.addStatusEffect(StatusEffectInstance(StatusEffects.NAUSEA, 10*20, 1)) and
                user.addStatusEffect(StatusEffectInstance(StatusEffects.SPEED, 15*20, 4)) and
                user.addStatusEffect(StatusEffectInstance(StatusEffects.RESISTANCE, 15*20, 3))
    }
}