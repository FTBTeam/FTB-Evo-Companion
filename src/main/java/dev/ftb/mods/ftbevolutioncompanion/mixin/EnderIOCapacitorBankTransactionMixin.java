package dev.ftb.mods.ftbevolutioncompanion.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.neoforged.neoforge.transfer.transaction.SnapshotJournal;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;

@Mixin(targets = "com.enderio.enderio.content.machines.capacitor_bank.CapacitorBankNetwork", remap = false)
public abstract class EnderIOCapacitorBankTransactionMixin {
    @WrapOperation(
            method = {"receiveEnergy", "extractEnergy"},
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lcom/enderio/enderio/content/machines/capacitor_bank/CapacitorBankNetwork$EnergyJournal;createSnapshot()Ljava/lang/Long;"),
            require = 2)
    private Long ftbevo$joinTransaction(
            @Coerce SnapshotJournal<?> journal,
            Operation<Long> original,
            @Local(argsOnly = true) TransactionContext transaction) {
        journal.updateSnapshots(transaction);
        return original.call(journal);
    }
}
