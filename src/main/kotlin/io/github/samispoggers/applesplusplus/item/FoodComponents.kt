package io.github.samispoggers.applesplusplus.item

import io.github.samispoggers.applesplusplus.item.consume.CopperAppleConsumeEffect
import io.github.samispoggers.applesplusplus.item.consume.DiamondAppleConsumeEffect
import io.github.samispoggers.applesplusplus.item.consume.IronAppleConsumeEffect
import io.github.samispoggers.applesplusplus.item.consume.LapisAppleConsumeEffect
import io.github.samispoggers.applesplusplus.item.consume.NetheriteAppleConsumeEffect
import io.github.samispoggers.applesplusplus.item.consume.NotchAppleConsumeEffect
import io.github.samispoggers.applesplusplus.item.consume.RawIronAppleConsumeEffect
import io.github.samispoggers.applesplusplus.item.consume.WhenYouDontHaveEnoughGoldAndYouUseSomeLapisInsteadAppleEffect
import net.minecraft.component.type.ConsumableComponent
import net.minecraft.component.type.ConsumableComponents
import net.minecraft.component.type.FoodComponent
import net.minecraft.entity.effect.StatusEffectInstance
import net.minecraft.entity.effect.StatusEffects
import net.minecraft.item.consume.ApplyEffectsConsumeEffect

object ModFoodComponents {
    val IRON_APPLE: FoodComponent = FoodComponent.Builder()
        .nutrition(4)
        .saturationModifier(0.3f)
        .alwaysEdible()
        .build()

    val IRON_APPLE_EFFECT: ConsumableComponent = ConsumableComponents.food()
        .consumeEffect(ApplyEffectsConsumeEffect(StatusEffectInstance(StatusEffects.RESISTANCE, 15*20, 1), 1.0f))
        .consumeEffect(IronAppleConsumeEffect.INSTANCE)
        .build()

    val DIAMOND_APPLE: FoodComponent = FoodComponent.Builder()
        .nutrition(4)
        .saturationModifier(0.3f)
        .alwaysEdible()
        .build()

    val DIAMOND_APPLE_EFFECT: ConsumableComponent = ConsumableComponents.food()
        .consumeEffect(DiamondAppleConsumeEffect.INSTANCE)
        .build()

    val NETHERITE_APPLE: FoodComponent = FoodComponent.Builder()
        .nutrition(4)
        .saturationModifier(0.3f)
        .alwaysEdible()
        .build()

    val NETHERITE_APPLE_EFFECT: ConsumableComponent = ConsumableComponents.food()
        .consumeEffect(NetheriteAppleConsumeEffect.INSTANCE)
        .build()

    val NOTCH_APPLE: FoodComponent = FoodComponent.Builder()
        .nutrition(1)
        .alwaysEdible()
        .build()

    val NOTCH_APPLE_EFFECT: ConsumableComponent = ConsumableComponents.food()
        .consumeEffect(NotchAppleConsumeEffect.INSTANCE)
        .build()

    val COPPER_APPLE: FoodComponent = FoodComponent.Builder()
        .nutrition(4)
        .alwaysEdible()
        .saturationModifier(0.3f)
        .build()

    val COPPER_APPLE_EFFECT: ConsumableComponent = ConsumableComponents.food()
        .consumeEffect(CopperAppleConsumeEffect.INSTANCE)
        .build()

    val RAW_IRON_APPLE: FoodComponent = FoodComponent.Builder()
        .nutrition(2)
        .alwaysEdible()
        .build()

    val RAW_IRON_APPLE_EFFECT: ConsumableComponent = ConsumableComponents.food()
        .consumeEffect(ApplyEffectsConsumeEffect(StatusEffectInstance(StatusEffects.RESISTANCE, 7*20), 1.0f))
        .consumeEffect(RawIronAppleConsumeEffect.INSTANCE)
        .build()

    val RAW_GOLD_APPLE: FoodComponent = FoodComponent.Builder()
        .nutrition(2)
        .alwaysEdible()
        .build()

    val RAW_GOLD_APPLE_EFFECT: ConsumableComponent = ConsumableComponents.food()
        .consumeEffect(
            ApplyEffectsConsumeEffect(
                listOf(StatusEffectInstance(StatusEffects.REGENERATION, 50),
                    StatusEffectInstance(StatusEffects.ABSORPTION, 1000),
                StatusEffectInstance(StatusEffects.HUNGER, 15*20, 1))
            )
        ).build()

    val APPLE_SWORD_EFFECT: ConsumableComponent = ConsumableComponents.food()
        .consumeEffect(ApplyEffectsConsumeEffect(StatusEffectInstance(StatusEffects.INSTANT_DAMAGE, 1, 1)))
        .build()

    val RAW_COPPER_APPLE: FoodComponent = FoodComponent.Builder()
        .nutrition(2)
        .alwaysEdible()
        .build()

    val RAW_COPPER_APPLE_EFFECT: ConsumableComponent = ConsumableComponents.food()
        .consumeEffect(CopperAppleConsumeEffect.INSTANCE)
        .consumeEffect(ApplyEffectsConsumeEffect(StatusEffectInstance(StatusEffects.HUNGER, 10*20, 1)))
        .build()

    val ORANGE_APPLE: FoodComponent = FoodComponent.Builder()
        .nutrition(4)
        .saturationModifier(0.3f)
        .build()

    val RED_CARROT: FoodComponent = FoodComponent.Builder()
        .nutrition(3)
        .saturationModifier(0.7f)
        .build()

    val PINEAPPLE: FoodComponent = FoodComponent.Builder()
        .nutrition(6)
        .saturationModifier(0.7f)
        .build()

    val LAPIS_APPLE_EFFECT: ConsumableComponent = ConsumableComponents.food()
        .consumeEffect(LapisAppleConsumeEffect.INSTANCE)
        .build()

    val WHEN_YOU_DONT_HAVE_ENOUGH_GOLD_AND_YOU_USE_SOME_LAPIS_INSTEAD_APPLE_EFFECT: ConsumableComponent =
        ConsumableComponents.food()
            .consumeEffect(WhenYouDontHaveEnoughGoldAndYouUseSomeLapisInsteadAppleEffect.INSTANCE)
            .build()
}