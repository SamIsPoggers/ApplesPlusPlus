package io.github.samispoggers.applesplusplus.item.consume

import net.minecraft.entity.LivingEntity
import net.minecraft.entity.effect.StatusEffectInstance
import net.minecraft.entity.effect.StatusEffects
import net.minecraft.item.ItemStack
import net.minecraft.item.consume.ConsumeEffect
import net.minecraft.world.World

class NetheriteAppleConsumeEffect private constructor(): ConsumeEffect{
    companion object{
        @JvmField
        val INSTANCE = NetheriteAppleConsumeEffect()
    }

    override fun getType(): ConsumeEffect.Type<out ConsumeEffect?>? {
        return ConsumeEffect.Type.APPLY_EFFECTS
    }

    override fun onConsume(
        world: World?,
        stack: ItemStack?,
        user: LivingEntity
    ): Boolean {
        return user.addStatusEffect(StatusEffectInstance(StatusEffects.STRENGTH, 15*20, 1)) and
                user.addStatusEffect(StatusEffectInstance(StatusEffects.HASTE, 15*20, 1)) and
                user.addStatusEffect(StatusEffectInstance(StatusEffects.SLOWNESS, 15*20, 1)) and
                user.addStatusEffect(StatusEffectInstance(StatusEffects.BLINDNESS, 5*20)) and
                user.addStatusEffect(StatusEffectInstance(StatusEffects.RESISTANCE, 15*20, 1))
    }
}