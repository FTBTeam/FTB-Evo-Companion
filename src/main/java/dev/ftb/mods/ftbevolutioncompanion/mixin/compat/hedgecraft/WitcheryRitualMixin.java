package dev.ftb.mods.ftbevolutioncompanion.mixin.compat.hedgecraft;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.ftb.mods.ftbevolutioncompanion.magic.hedgecraft.CovenMagic;
import dev.sterner.witchery.content.block.ritual.GoldenRitualChalkBlockEntity;
import dev.sterner.witchery.content.recipe.ritual.RitualRecipe;
import dev.sterner.witchery.feature.ritual.ActiveRitual;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = GoldenRitualChalkBlockEntity.class, remap = false)
public abstract class WitcheryRitualMixin {
    @WrapMethod(
            method =
                    "validateConditions(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/server/level/ServerLevel;"
                            + "Ldev/sterner/witchery/content/recipe/ritual/RitualRecipe;)Z")
    private boolean ftbevo$trackStarter(
            Player player, ServerLevel level, RitualRecipe recipe, Operation<Boolean> original) {
        CovenMagic.beginRiteStart(player);
        try {
            return original.call(player, level, recipe);
        } finally {
            CovenMagic.endRiteStart();
        }
    }

    @Inject(method = "finishRitual(Ldev/sterner/witchery/feature/ritual/ActiveRitual;)V", at = @At("HEAD"))
    private void ftbevo$awardRite(ActiveRitual ritual, CallbackInfo ci) {
        CovenMagic.awardRite(ritual);
    }
}
