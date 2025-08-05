package io.github.samispoggers.applesplusplus.effect

import io.github.samispoggers.applesplusplus.ApplesPlusPlus
import net.minecraft.entity.effect.StatusEffect
import net.minecraft.entity.effect.StatusEffectCategory
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry
import net.minecraft.registry.entry.RegistryEntry

object ModEffects {

    val STICKY: RegistryEntry<StatusEffect> = registerStatusEffect("sticky",
        StickyEffect(StatusEffectCategory.NEUTRAL, 0x36ebab)
    )

    private fun registerStatusEffect(name: String, statusEffect: StatusEffect) : RegistryEntry<StatusEffect> {
        return Registry.registerReference(Registries.STATUS_EFFECT, net.minecraft.util.Identifier.of(ApplesPlusPlus.MOD_ID, name), statusEffect)
    }

    fun registerEffects() {
        ApplesPlusPlus.LOGGER.info("Registering Status Effects!")
    }
}