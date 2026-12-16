package dev.ftb.mods.ftbevolutioncompanion.mixin.compat.mahoutsukai.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.ftb.mods.ftbevolutioncompanion.compat.mahoutsukai.MahouSpellRecipes;
import java.util.HashMap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import stepsword.mahoutsukai.integration.jei.MahouJeiPlugin;

@Mixin(value = MahouJeiPlugin.class, remap = false)
public abstract class MahouJeiCatalystStacksMixin {
    @WrapOperation(
            method = "catalystStacks",
            at = @At(value = "INVOKE", target = "Ljava/util/HashMap;get(Ljava/lang/Object;)Ljava/lang/Object;"))
    private static Object ftbevo$customCatalystItem(HashMap<?, ?> map, Object key, Operation<Object> original) {
        Object item = original.call(map, key);
        return item != null ? item : MahouSpellRecipes.itemFor(key);
    }
}
