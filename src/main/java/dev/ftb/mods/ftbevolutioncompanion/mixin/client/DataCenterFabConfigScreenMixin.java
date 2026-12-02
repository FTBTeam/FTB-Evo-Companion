package dev.ftb.mods.ftbevolutioncompanion.mixin.client;

import dev.shadowsoffire.hostilenetworks.util.Templates;
import java.util.function.Function;
import java.util.stream.Stream;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Pseudo
@Mixin(targets = "dev.shadowsoffire.hostilenetworks.gui.DataCenterFabConfigScreen")
public abstract class DataCenterFabConfigScreenMixin {

    // This fixes a current issue with the Data Center not showing certain items, below is a link to the issue for this
    // https://github.com/Shadows-of-Fire/Hostile-Neural-Networks/issues/149

    @Redirect(
            method = {"renderHoverTooltip", "mouseClicked", "renderBg"},
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Ljava/util/stream/Stream;map(Ljava/util/function/Function;)Ljava/util/stream/Stream;"))
    private Stream<ItemStack> ftb$lenientDrops(
            Stream<ItemStackTemplate> stream, Function<ItemStackTemplate, ItemStack> strict) {
        return stream.map(Templates::create);
    }
}
