package dev.ftb.mods.ftbevolutioncompanion.compat.appflux;

import appeng.api.behaviors.GenericInternalInventory;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.GenericStack;
import appeng.helpers.ResourceConversion;
import appeng.helpers.externalstorage.GenericStackInvHandler;
import com.glodblock.github.appflux.common.me.inventory.EnergyResource;
import com.glodblock.github.appflux.common.me.key.FluxKey;
import com.glodblock.github.appflux.common.me.key.type.EnergyType;
import com.glodblock.github.appflux.common.me.key.type.FluxKeyType;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;
import org.jspecify.annotations.Nullable;

final class FeSlotEnergyHandler implements EnergyHandler {
    private final GenericInternalInventory inv;
    private final GenericStackInvHandler<EnergyResource> slots;

    FeSlotEnergyHandler(GenericInternalInventory inv) {
        this.inv = inv;
        this.slots = new GenericStackInvHandler<>(FeOnlyConversion.INSTANCE, FluxKeyType.TYPE, inv);
    }

    private static AEKey fe() {
        return FluxKey.of(EnergyType.FE);
    }

    @Override
    public long getAmountAsLong() {
        AEKey fe = fe();
        long amount = 0L;
        for (int slot = 0; slot < inv.size(); slot++) {
            GenericStack stack = inv.getStack(slot);
            if (stack != null && fe.equals(stack.what())) {
                amount += stack.amount();
            }
        }
        return amount;
    }

    @Override
    public long getCapacityAsLong() {
        AEKey fe = fe();
        long usable = 0L;
        for (int slot = 0; slot < inv.size(); slot++) {
            GenericStack stack = inv.getStack(slot);
            if (stack == null || fe.equals(stack.what())) {
                usable++;
            }
        }
        return usable * inv.getMaxAmount(fe);
    }

    @Override
    public int insert(int amount, TransactionContext transaction) {
        return slots.insert(EnergyResource.INSTANCE, amount, transaction);
    }

    @Override
    public int extract(int amount, TransactionContext transaction) {
        return slots.extract(EnergyResource.INSTANCE, amount, transaction);
    }

    private static final class FeOnlyConversion implements ResourceConversion<EnergyResource> {
        private static final FeOnlyConversion INSTANCE = new FeOnlyConversion();

        @Override
        public AEKeyType getKeyType() {
            return FluxKeyType.TYPE;
        }

        @Override
        public EnergyResource getVariant(@Nullable AEKey key) {
            return fe().equals(key) ? EnergyResource.INSTANCE : EnergyResource.EMPTY;
        }

        @Override
        public @Nullable AEKey getKey(EnergyResource variant) {
            return variant.isEmpty() ? null : fe();
        }

        @Override
        public long getBaseSlotSize(EnergyResource variant) {
            return 1_000_000L;
        }
    }
}
