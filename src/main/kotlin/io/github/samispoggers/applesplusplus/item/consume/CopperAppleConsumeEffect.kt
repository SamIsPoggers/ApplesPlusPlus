package io.github.samispoggers.applesplusplus.item.consume

import net.minecraft.entity.EntityType
import net.minecraft.entity.LightningEntity
import net.minecraft.entity.LivingEntity
import net.minecraft.entity.effect.StatusEffectInstance
import net.minecraft.entity.effect.StatusEffects
import net.minecraft.item.ItemStack
import net.minecraft.item.consume.ConsumeEffect
import net.minecraft.world.World

class CopperAppleConsumeEffect private constructor(): ConsumeEffect{

    companion object{
        val INSTANCE = CopperAppleConsumeEffect()
    }

    override fun getType(): ConsumeEffect.Type<out ConsumeEffect?>? {
        return ConsumeEffect.Type.APPLY_EFFECTS
    }

    override fun onConsume(
        world: World,
        stack: ItemStack?,
        user: LivingEntity
    ): Boolean {
        if (!world.isClient) {
            if (world.random.nextFloat() < 0.5f) {
                val lightning = LightningEntity(EntityType.LIGHTNING_BOLT, world)
                lightning.setPos(user.x, user.y, user.z)
                lightning.setCosmetic(false)
                world.spawnEntity(lightning)
            }
        }
        user.addStatusEffect(StatusEffectInstance(StatusEffects.POISON, 3*20))
        user.addStatusEffect(StatusEffectInstance(StatusEffects.ABSORPTION, 15*20, 9))
        return true
    }
}