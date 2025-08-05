package io.github.samispoggers.applesplusplus.item.consume

import net.minecraft.entity.LivingEntity
import net.minecraft.entity.effect.StatusEffectInstance
import net.minecraft.entity.effect.StatusEffects
import net.minecraft.item.ItemStack
import net.minecraft.item.consume.ConsumeEffect
import net.minecraft.world.World

class RawIronAppleConsumeEffect private constructor() : ConsumeEffect{

    companion object {
        @JvmField
        val INSTANCE = RawIronAppleConsumeEffect()
    }

    override fun getType(): ConsumeEffect.Type<out ConsumeEffect?>? {
        return ConsumeEffect.Type.REMOVE_EFFECTS
    }

    override fun onConsume(
        world: World,
        stack: ItemStack,
        user: LivingEntity
    ): Boolean {
        user.addStatusEffect(StatusEffectInstance(StatusEffects.HUNGER, 15*20, 1))
        return user.removeStatusEffect(StatusEffects.WEAKNESS) or user.removeStatusEffect(StatusEffects.MINING_FATIGUE)
    }
}