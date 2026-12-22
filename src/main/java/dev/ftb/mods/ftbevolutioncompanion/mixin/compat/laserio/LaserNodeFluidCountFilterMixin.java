package dev.ftb.mods.ftbevolutioncompanion.mixin.compat.laserio;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(targets = "com.direwolf20.laserio.common.blockentities.LaserNodeBE", remap = false)
public abstract class LaserNodeFluidCountFilterMixin {
    @ModifyVariable(
            method = {
                "extractFluidStack(Lcom/direwolf20/laserio/util/ExtractorCardCache;Lnet/neoforged/neoforge/transfer/ResourceHandler;Lnet/neoforged/neoforge/fluids/FluidStack;)Z",
                "extractFluidStackExact(Lcom/direwolf20/laserio/util/ExtractorCardCache;Lnet/neoforged/neoforge/transfer/ResourceHandler;Lnet/neoforged/neoforge/fluids/FluidStack;)Z"
            },
            at = @At("STORE"),
            name = "neededAmt",
            require = 2)
    private int ftbevo$clampNeededAmt(int neededAmt) {
        return Math.max(0, neededAmt);
    }
}
