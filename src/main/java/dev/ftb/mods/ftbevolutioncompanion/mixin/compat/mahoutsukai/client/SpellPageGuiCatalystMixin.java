package dev.ftb.mods.ftbevolutioncompanion.mixin.compat.mahoutsukai.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.ftb.mods.ftbevolutioncompanion.compat.mahoutsukai.MahouSpellRecipes;
import java.util.HashMap;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import stepsword.mahoutsukai.item.ItemBase;
import stepsword.mahoutsukai.render.gui.guide.SpellPageGui;

@Mixin(value = SpellPageGui.class, remap = false)
public abstract class SpellPageGuiCatalystMixin {
    private static final String RENDER = "extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V";
    private static final String MAP_GET = "Ljava/util/HashMap;get(Ljava/lang/Object;)Ljava/lang/Object;";

    @WrapOperation(
            method = RENDER,
            at = {
                @At(value = "INVOKE", target = MAP_GET, ordinal = 0),
                @At(value = "INVOKE", target = MAP_GET, ordinal = 1),
                @At(value = "INVOKE", target = MAP_GET, ordinal = 2),
                @At(value = "INVOKE", target = MAP_GET, ordinal = 4)
            })
    private Object ftbevo$customCatalystItem(HashMap<?, ?> map, Object key, Operation<Object> original) {
        Object item = original.call(map, key);
        return item != null ? item : MahouSpellRecipes.itemFor(key);
    }

    @WrapOperation(
            method = RENDER,
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lstepsword/mahoutsukai/item/ItemBase;getName(Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/network/chat/Component;"))
    private Component ftbevo$customCatalystName(ItemBase item, ItemStack stack, Operation<Component> original) {
        return item != null ? original.call(item, stack) : stack.getHoverName();
    }
}
