package dev.ftb.mods.ftbevolutioncompanion.mixin.compat.mahoutsukai;

import dev.ftb.mods.ftbevolutioncompanion.compat.mahoutsukai.MahouSpellRecipes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import stepsword.mahoutsukai.block.spells.MahoujinRecipeRegistrar;

@Mixin(value = MahoujinRecipeRegistrar.class, remap = false)
public abstract class MahoujinRecipeRegistrarMixin {
    @Inject(method = "init", at = @At("TAIL"))
    private static void ftbevo$swapSpellRecipes(CallbackInfo ci) {
        MahouSpellRecipes.applySwaps();
    }
}
