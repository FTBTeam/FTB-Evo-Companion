package dev.ftb.mods.ftbevolutioncompanion.mixin.compat.mahoutsukai;

import dev.ftb.mods.ftbevolutioncompanion.compat.mahoutsukai.MahouSpellRecipes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import stepsword.mahoutsukai.block.spells.Mahoujin;
import stepsword.mahoutsukai.dataattachments.mahou.IMahou;
import stepsword.mahoutsukai.tile.MahoujinTileEntity;
import stepsword.mahoutsukai.util.UnorderedList;
import stepsword.mahoutsukai.util.Utils;

@Mixin(value = Mahoujin.class, remap = false)
public abstract class MahoujinCustomCatalystMixin {
    @Inject(method = "useItemOn", at = @At("HEAD"), cancellable = true)
    private void ftbevo$placeCustomCatalyst(
            ItemStack stack,
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            InteractionHand hand,
            BlockHitResult hitResult,
            CallbackInfoReturnable<InteractionResult> cir) {
        String catalyst = MahouSpellRecipes.customCatalystOf(stack);
        if (catalyst == null
                || !(level.getBlockEntity(pos) instanceof MahoujinTileEntity tile)
                || tile.getNumCatalysts() >= 3) {
            return;
        }
        if (!level.isClientSide()) {
            tile.setCasterUUID(player.getUUID());
            tile.getCatalysts().add(catalyst, true);
            tile.setCatalysts(tile.getCatalysts());
            stack.shrink(1);
            ((Mahoujin) (Object) this).transformToSpell(tile, level, player, pos);
        }
        cir.setReturnValue(InteractionResult.SUCCESS);
    }

    @Inject(method = "useWithoutItem", at = @At("HEAD"), cancellable = true)
    private void ftbevo$redrawCustomRecipe(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            BlockHitResult hitResult,
            CallbackInfoReturnable<InteractionResult> cir) {
        if (level.isClientSide()
                || !(level.getBlockEntity(pos) instanceof MahoujinTileEntity tile)
                || tile.getNumCatalysts() != 0) {
            return;
        }
        IMahou mahou = Utils.getPlayerMahou(player);
        if (mahou == null
                || mahou.getLastRecipe() == null
                || mahou.getLastRecipe().size() != 3) {
            return;
        }
        UnorderedList recipe = MahouSpellRecipes.remap(mahou.getLastRecipe());
        if (MahouSpellRecipes.hasCustom(recipe)) {
            cir.setReturnValue(MahouSpellRecipes.redraw(
                    (Mahoujin) (Object) this, tile, level, player, pos, recipe, mahou.getLastRecipeCloth()));
        }
    }
}
