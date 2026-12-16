package dev.ftb.mods.ftbevolutioncompanion.mixin.compat.industrialforegoing;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "com.buuz135.industrial.block.generator.tile.MycelialReactorTile", remap = false)
public abstract class MycelialReactorOutputMixin {
    private static final int FTBEVO$OUTPUT_PER_TICK = 1_000_000;

    @Inject(method = "getEnergyProducedEveryTick", at = @At("HEAD"), cancellable = true)
    private void ftbevo$lowerOutput(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(FTBEVO$OUTPUT_PER_TICK);
    }
}
