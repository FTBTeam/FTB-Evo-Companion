package dev.ftb.mods.ftbevolutioncompanion.mixin.compat.mahoutsukai;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import stepsword.mahoutsukai.datacomponents.strengthening.StrengtheningMahou;
import stepsword.mahoutsukai.effects.projection.StrengtheningSpellEffect;

@Mixin(value = StrengtheningSpellEffect.class, remap = false)
public abstract class StrengtheningUnbreakableMixin {
    @Inject(method = "setStrengthened", at = @At("HEAD"))
    private static void ftbevo$keepUnbreakable(ItemStack stack, Level level, CallbackInfoReturnable<Boolean> cir) {
        if (!level.isClientSide()
                && StrengtheningSpellEffect.canStrengthen(stack, level)
                && stack.has(DataComponents.UNBREAKABLE)
                && !stack.has(stepsword.mahoutsukai.datacomponents.DataComponents.STRENGTHENING_COMPONENT)) {
            stack.set(
                    stepsword.mahoutsukai.datacomponents.DataComponents.STRENGTHENING_COMPONENT,
                    new StrengtheningMahou(true, 0));
        }
    }
}
