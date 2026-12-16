package dev.ftb.mods.ftbevolutioncompanion.mixin.compat.mahoutsukai.client;

import dev.ftb.mods.ftbevolutioncompanion.compat.mahoutsukai.MahouSpellRecipes;
import java.awt.Color;
import java.util.ArrayList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import stepsword.mahoutsukai.render.tile.MahoujinRenderer;

@Mixin(value = MahoujinRenderer.class, remap = false)
public abstract class MahoujinRendererColorsMixin {
    @Inject(method = "getColors", at = @At("HEAD"), cancellable = true)
    private static void ftbevo$customCatalystColors(ArrayList<String> catalysts, CallbackInfoReturnable<Color[]> cir) {
        if (catalysts.stream().anyMatch(MahouSpellRecipes::isCustom)) {
            cir.setReturnValue(MahouSpellRecipes.colorsOf(catalysts));
        }
    }
}
