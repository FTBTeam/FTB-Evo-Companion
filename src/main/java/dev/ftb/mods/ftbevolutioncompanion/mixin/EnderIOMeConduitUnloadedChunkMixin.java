package dev.ftb.mods.ftbevolutioncompanion.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "com.enderio.modded_conduits.common.modules.appeng.GridNodeListener", remap = false)
public abstract class EnderIOMeConduitUnloadedChunkMixin {
    @Redirect(
            method =
                    "onInWorldConnectionChanged(Lcom/enderio/modded_conduits/common/modules/appeng/MEConduitNodeData;Lappeng/api/networking/IGridNode;)V",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/server/level/ServerLevel;getBlockEntity(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/entity/BlockEntity;"))
    private BlockEntity ftbevo$skipUnloadedChunk(ServerLevel level, BlockPos pos) {
        return level.isLoaded(pos) ? level.getBlockEntity(pos) : null;
    }
}
