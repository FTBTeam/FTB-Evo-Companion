package dev.ftb.mods.ftbevolutioncompanion.mixin.compat.mahoutsukai;

import dev.ftb.mods.ftbevolutioncompanion.compat.mahoutsukai.MahouSpellRecipes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import stepsword.mahoutsukai.block.spells.MahoujinRecipeRegistrar;
import stepsword.mahoutsukai.item.guide.SpellPage;
import stepsword.mahoutsukai.util.UnorderedList;

@Mixin(value = SpellPage.class, remap = false)
public abstract class SpellPageRecipeMixin {
    @Shadow
    UnorderedList recipe;

    @Shadow
    String clothLang;

    @Inject(
            method = "<init>(Ljava/lang/String;Lstepsword/mahoutsukai/util/UnorderedList;Ljava/lang/String;)V",
            at = @At("RETURN"))
    private void ftbevo$showSwappedRecipe(String spellName, UnorderedList original, String langKey, CallbackInfo ci) {
        UnorderedList swapped = MahouSpellRecipes.remap(original);
        if (swapped == original) {
            return;
        }
        recipe = swapped;
        Boolean cloth = MahoujinRecipeRegistrar.needsCloth.get(swapped);
        if (cloth == null) {
            clothLang = "mahoutsukai.book.no_cloth.name";
        } else if (cloth) {
            clothLang = "mahoutsukai.book.cloth_required.name";
        } else {
            clothLang = "mahoutsukai.book.cloth_optional.name";
        }
    }
}
