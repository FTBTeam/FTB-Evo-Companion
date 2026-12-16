package dev.ftb.mods.ftbevolutioncompanion.mixin.compat.mahoutsukai.client;

import dev.ftb.mods.ftbevolutioncompanion.compat.mahoutsukai.MahouSpellRecipes;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import stepsword.mahoutsukai.dataattachments.mahou.IMahou;
import stepsword.mahoutsukai.render.gui.MahoujinHUD;
import stepsword.mahoutsukai.util.UnorderedList;
import stepsword.mahoutsukai.util.Utils;

@Mixin(value = MahoujinHUD.class, remap = false)
public abstract class MahoujinHUDMixin {
    @Inject(method = "renderHUD", at = @At("HEAD"), cancellable = true)
    private static void ftbevo$customRecipeHud(GuiGraphicsExtractor graphics, Minecraft mc, CallbackInfo ci) {
        Player player = mc.player;
        IMahou mahou = player == null ? null : Utils.getPlayerMahou(player);
        if (mahou == null || mahou.getLastRecipe() == null) {
            return;
        }
        UnorderedList recipe = MahouSpellRecipes.remap(mahou.getLastRecipe());
        if (!MahouSpellRecipes.hasCustom(recipe)) {
            return;
        }
        ci.cancel();
        if (recipe.size() != 3 || recipe.getOrder().size() != 3) {
            return;
        }
        int x = mc.getWindow().getGuiScaledWidth() / 2 + 24;
        int y = mc.getWindow().getGuiScaledHeight() / 2;
        boolean cloth = mahou.getLastRecipeCloth();
        if (MahouSpellRecipes.hasMaterials(player, recipe, cloth)) {
            for (String catalyst : recipe.getOrder()) {
                Item item = MahouSpellRecipes.itemFor(catalyst);
                if (item != null) {
                    graphics.item(new ItemStack(item), x + 32, y - 8);
                }
                y -= 11;
            }
            if (cloth) {
                graphics.item(new ItemStack(MahouSpellRecipes.spellCloth()), x + 32, y - 8);
                y -= 8;
            }
        }
        graphics.text(mc.font, "+", x + 14, y + 10, -1, true);
    }
}
