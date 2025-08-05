package io.github.samispoggers.applesplusplus.fluid

import io.github.samispoggers.applesplusplus.block.ModBlocks
import io.github.samispoggers.applesplusplus.item.ModItems
import net.minecraft.block.BlockState
import net.minecraft.block.FluidBlock
import net.minecraft.fluid.FlowableFluid
import net.minecraft.fluid.Fluid
import net.minecraft.fluid.FluidState
import net.minecraft.item.Item
import net.minecraft.server.world.ServerWorld
import net.minecraft.state.StateManager
import net.minecraft.util.math.BlockPos
import net.minecraft.util.math.Direction
import net.minecraft.world.BlockView
import net.minecraft.world.WorldAccess
import net.minecraft.world.WorldView

abstract class AppleFluid : FlowableFluid() {

    override fun matchesType(fluid: Fluid): Boolean {
        return fluid == getStill() || fluid == getFlowing()
    }

    override fun canBeReplacedWith(
        state: FluidState,
        world: BlockView,
        pos: BlockPos,
        fluid: Fluid,
        direction: Direction
    ): Boolean {
        return !matchesType(fluid)
    }

    override fun getTickRate(world: WorldView): Int {
        return 5
    }

    override fun getBlastResistance(): Float {
        return 100.0f
    }

    override fun isInfinite(world: ServerWorld): Boolean {
        return false
    }

    override fun beforeBreakingBlock(world: WorldAccess, pos: BlockPos, state: BlockState) {
    }

    class Still : AppleFluid() {
        override fun getLevel(state: FluidState): Int = 8
        override fun isStill(state: FluidState): Boolean = true
    }

    class Flowing : AppleFluid() {
        override fun getLevel(state: FluidState): Int = state.get(LEVEL)
        override fun isStill(state: FluidState): Boolean = false

        override fun appendProperties(builder: StateManager.Builder<Fluid, FluidState>) {
            super.appendProperties(builder)
            builder.add(LEVEL)
        }
    }

    override fun getStill(): Fluid = ModFluids.APPLE_STILL
    override fun getFlowing(): Fluid = ModFluids.APPLE_FLOWING
    override fun toBlockState(state: FluidState): BlockState = ModBlocks.APPLE_FLUID.defaultState.with(FluidBlock.LEVEL, getBlockStateLevel(state))
    override fun getBucketItem(): Item = ModItems.BUCKET_OF_APPLE

    override fun getLevelDecreasePerBlock(world: WorldView): Int = 1
    override fun getMaxFlowDistance(world: WorldView): Int = 4
}