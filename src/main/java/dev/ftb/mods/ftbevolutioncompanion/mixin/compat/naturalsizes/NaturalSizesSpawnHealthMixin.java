package dev.ftb.mods.ftbevolutioncompanion.mixin.compat.naturalsizes;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalFloatRef;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "com.baranhan123.naturalsizes.EventHandler", remap = false)
public abstract class NaturalSizesSpawnHealthMixin {
    @Inject(method = "onMobSpawn", at = @At("HEAD"))
    private void ftbevo$captureHealthRatio(
            EntityJoinLevelEvent event, CallbackInfo ci, @Share("healthRatio") LocalFloatRef healthRatio) {
        if (event.getEntity() instanceof LivingEntity living && living.getMaxHealth() > 0.0F) {
            healthRatio.set(Math.min(1.0F, living.getHealth() / living.getMaxHealth()));
        } else {
            healthRatio.set(1.0F);
        }
    }

    @WrapOperation(
            method = "onMobSpawn",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;setHealth(F)V"))
    private void ftbevo$keepHealthRatio(
            LivingEntity entity,
            float health,
            Operation<Void> original,
            @Share("healthRatio") LocalFloatRef healthRatio) {
        original.call(entity, entity.getMaxHealth() * healthRatio.get());
    }
}
