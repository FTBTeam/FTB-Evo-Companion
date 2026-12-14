package dev.ftb.mods.ftbevolutioncompanion.compat.appflux;

import appeng.api.AECapabilities;
import appeng.api.behaviors.GenericInternalInventory;
import com.glodblock.github.appflux.util.AFUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import org.jspecify.annotations.Nullable;

final class InductionCardEnergy {
    private InductionCardEnergy() {}

    static void onRegisterCapabilities(RegisterCapabilitiesEvent event) {
        for (Block block : BuiltInRegistries.BLOCK) {
            if (event.isBlockRegistered(AECapabilities.GENERIC_INTERNAL_INV, block)) {
                event.registerBlock(Capabilities.Energy.BLOCK, InductionCardEnergy::find, block);
            }
        }
    }

    private static @Nullable EnergyHandler find(
            Level level, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity, @Nullable Direction side) {
        GenericInternalInventory inv =
                level.getCapability(AECapabilities.GENERIC_INTERNAL_INV, pos, state, blockEntity, side);
        return inv != null && AFUtil.shouldTryCast(blockEntity, side) ? new FeSlotEnergyHandler(inv) : null;
    }
}
