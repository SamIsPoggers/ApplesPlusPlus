package io.github.samispoggers.applesplusplus.block

import io.github.samispoggers.applesplusplus.effect.ModEffects
import net.minecraft.block.BlockState
import net.minecraft.block.FluidBlock
import net.minecraft.entity.Entity
import net.minecraft.entity.EntityCollisionHandler
import net.minecraft.entity.LivingEntity
import net.minecraft.entity.effect.StatusEffectInstance
import net.minecraft.fluid.FlowableFluid
import net.minecraft.item.ItemPlacementContext
import net.minecraft.util.math.BlockPos
import net.minecraft.world.World

class AppleFluidBlock(fluid: FlowableFluid, settings: Settings) : FluidBlock(fluid, settings) {

    override fun onEntityCollision(
        state: BlockState,
        world: World,
        pos: BlockPos,
        entity: Entity,
        handler: EntityCollisionHandler
    ) {
        if (!world.isClient && entity is LivingEntity) {
            entity.addStatusEffect(
                StatusEffectInstance(
                    ModEffects.STICKY,
                    1200,
                    0,
                    false,
                    false,
                    false
                )
            )
        }
        super.onEntityCollision(state, world, pos, entity, handler)
    }

    override fun canReplace(state: BlockState?, context: ItemPlacementContext?): Boolean {
        return true
    }
}
