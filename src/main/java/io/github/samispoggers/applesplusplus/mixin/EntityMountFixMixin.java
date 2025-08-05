package io.github.samispoggers.applesplusplus.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Entity.class)
public class EntityMountFixMixin {

    @WrapOperation(
            method = "startRiding(Lnet/minecraft/entity/Entity;Z)Z",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/EntityType;isSaveable()Z")
    )
    private boolean allowPlayerRiding(EntityType<?> type, Operation<Boolean> original) {
        if (type == EntityType.PLAYER) {
            return true;
        }
        return original.call(type);
    }

}
