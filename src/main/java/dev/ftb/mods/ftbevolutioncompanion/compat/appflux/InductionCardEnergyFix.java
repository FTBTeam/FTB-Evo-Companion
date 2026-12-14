package dev.ftb.mods.ftbevolutioncompanion.compat.appflux;

import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;

public final class InductionCardEnergyFix {
    private static final String APPFLUX = "appflux";

    private InductionCardEnergyFix() {}

    public static void register(IEventBus eventBus) {
        if (ModList.get().isLoaded(APPFLUX)) {
            eventBus.addListener(EventPriority.LOW, InductionCardEnergy::onRegisterCapabilities);
        }
    }
}
