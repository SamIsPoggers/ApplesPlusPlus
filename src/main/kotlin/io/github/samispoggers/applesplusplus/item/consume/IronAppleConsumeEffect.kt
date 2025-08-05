package io.github.samispoggers.applesplusplus.item.consume

import net.minecraft.entity.LivingEntity
import net.minecraft.entity.effect.StatusEffects
import net.minecraft.item.ItemStack
import net.minecraft.item.consume.ConsumeEffect
import net.minecraft.world.World

class IronAppleConsumeEffect private constructor() : ConsumeEffect{

    companion object {
        @JvmField
        val INSTANCE = IronAppleConsumeEffect()
    }

    override fun getType(): ConsumeEffect.Type<out ConsumeEffect?>? {
        return ConsumeEffect.Type.REMOVE_EFFECTS
    }

    override fun onConsume(
        world: World,
        stack: ItemStack,
        user: LivingEntity
    ): Boolean {
        return user.removeStatusEffect(StatusEffects.WEAKNESS) or user.removeStatusEffect(StatusEffects.MINING_FATIGUE)
    }
}