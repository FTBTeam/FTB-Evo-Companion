package dev.ftb.mods.ftbevolutioncompanion.mixin.compat.industrialforegoing;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "com.buuz135.industrial.block.agriculturehusbandry.tile.HydroponicBedTile", remap = false)
public abstract class HydroponicBedReplantMixin {
    @ModifyExpressionValue(
            method =
                    "tryToHarvestAndReplant(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/neoforged/neoforge/transfer/ResourceHandler;Lcom/hrznstudio/titanium/component/progress/ProgressBarComponent;Lcom/buuz135/industrial/block/tile/IndustrialWorkingTile;Ljava/util/function/Supplier;Lnet/minecraft/world/item/ItemStack;)Z",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lcom/buuz135/industrial/api/plant/PlantRecollectable;getSeedDrop(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)Lnet/minecraft/world/item/ItemStack;"))
    private static ItemStack ftbevo$replantVegetation(
            ItemStack seedDrop,
            @Local(argsOnly = true) Level level,
            @Local(argsOnly = true) BlockPos up,
            @Local(argsOnly = true) BlockState state,
            @Local List<ItemStack> drops) {
        if (!seedDrop.isEmpty()) {
            return seedDrop;
        }
        if (level.isEmptyBlock(up)) {
            for (ItemStack drop : drops) {
                if (!drop.isEmpty()
                        && drop.getItem() instanceof BlockItem blockItem
                        && blockItem.getBlock() instanceof VegetationBlock) {
                    ItemStack planted = drop.copyWithCount(1);
                    level.setBlockAndUpdate(up, blockItem.getBlock().defaultBlockState());
                    drop.shrink(1);
                    return planted;
                }
            }
        }
        if (state.getBlock() instanceof VegetationBlock && state.getBlock().asItem() instanceof BlockItem) {
            return new ItemStack(state.getBlock().asItem());
        }
        return seedDrop;
    }
}
