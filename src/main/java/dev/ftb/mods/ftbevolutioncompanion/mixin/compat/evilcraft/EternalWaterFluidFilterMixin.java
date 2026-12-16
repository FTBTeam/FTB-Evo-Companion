package dev.ftb.mods.ftbevolutioncompanion.mixin.compat.evilcraft;

import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;
import org.cyclops.evilcraft.blockentity.BlockEntityEternalWater;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = BlockEntityEternalWater.InfiniteWaterFluidCapability.class, remap = false)
public abstract class EternalWaterFluidFilterMixin {
    @Shadow
    public abstract FluidResource getResource(int index);

    @Inject(
            method =
                    "extract(ILnet/neoforged/neoforge/transfer/fluid/FluidResource;ILnet/neoforged/neoforge/transfer/transaction/TransactionContext;)I",
            at = @At("HEAD"),
            cancellable = true)
    private void ftbevo$onlyWater(
            int index,
            FluidResource resource,
            int amount,
            TransactionContext transaction,
            CallbackInfoReturnable<Integer> cir) {
        if (!resource.equals(getResource(index))) {
            cir.setReturnValue(0);
        }
    }
}
