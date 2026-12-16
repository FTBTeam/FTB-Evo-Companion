package dev.ftb.mods.ftbevolutioncompanion.mixin.client;

import com.enderio.enderio.compat.jei_machines_to_merge.category.VATCategory;
import com.enderio.enderio.content.machines.vat.FermentingRecipe;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotView;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.material.Fluid;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = VATCategory.class, remap = false)
public abstract class EnderIOVatJeiOutputMixin {

    @Inject(
            method =
                    "setRecipe(Lmezz/jei/api/gui/builder/IRecipeLayoutBuilder;Lnet/minecraft/world/item/crafting/RecipeHolder;Lmezz/jei/api/recipe/IFocusGroup;)V",
            at = @At("HEAD"),
            cancellable = true)
    private void ftbevo$scaledOutput(
            IRecipeLayoutBuilder builder, RecipeHolder<FermentingRecipe> holder, IFocusGroup focuses, CallbackInfo ci) {
        FermentingRecipe recipe = holder.value();
        List<ItemStack> firsts = ftbevo$stacks(recipe.firstReagent());
        List<ItemStack> seconds = ftbevo$stacks(recipe.secondReagent());
        if (firsts.isEmpty() || seconds.isEmpty()) {
            return;
        }

        Fluid outputFluid = recipe.output().fluid().value();
        int baseAmount = recipe.output().amount();
        List<ItemStack> firstColumn = new ArrayList<>();
        List<ItemStack> secondColumn = new ArrayList<>();
        List<Integer> amounts = new ArrayList<>();
        for (ItemStack first : firsts) {
            double firstModifier = FermentingRecipe.getModifier(first, recipe.firstReagent());
            for (ItemStack second : seconds) {
                firstColumn.add(first);
                secondColumn.add(second);
                amounts.add((int)
                        (baseAmount * (firstModifier * FermentingRecipe.getModifier(second, recipe.secondReagent()))));
            }
        }

        IRecipeSlotBuilder firstSlot = builder.addSlot(RecipeIngredientRole.INPUT, 28, 2)
                .addItemStacks(firstColumn)
                .addRichTooltipCallback((view, tooltip) -> ftbevo$modifierLine(view, tooltip, recipe.firstReagent()));
        IRecipeSlotBuilder secondSlot = builder.addSlot(RecipeIngredientRole.INPUT, 77, 2)
                .addItemStacks(secondColumn)
                .addRichTooltipCallback((view, tooltip) -> ftbevo$modifierLine(view, tooltip, recipe.secondReagent()));

        for (Holder<Fluid> input : recipe.input().ingredient().fluids()) {
            builder.addSlot(RecipeIngredientRole.INPUT, 2, 2)
                    .add(input.value(), recipe.input().amount())
                    .setFluidRenderer(16000, false, 15, 47);
        }

        IRecipeSlotBuilder outputSlot = builder.addSlot(RecipeIngredientRole.OUTPUT, 104, 2);
        for (int amount : amounts) {
            outputSlot.add(outputFluid, amount);
        }
        outputSlot.setFluidRenderer(16000, false, 15, 47);

        builder.createFocusLink(firstSlot, secondSlot, outputSlot);
        ci.cancel();
    }

    private static List<ItemStack> ftbevo$stacks(TagKey<Item> tag) {
        return BuiltInRegistries.ITEM
                .get(tag)
                .map(set -> set.stream().map(ItemStack::new).toList())
                .orElse(List.of());
    }

    private static void ftbevo$modifierLine(IRecipeSlotView view, ITooltipBuilder tooltip, TagKey<Item> tag) {
        view.getDisplayedItemStack()
                .ifPresent(stack -> tooltip.add(Component.literal("x" + FermentingRecipe.getModifier(stack, tag))));
    }
}
