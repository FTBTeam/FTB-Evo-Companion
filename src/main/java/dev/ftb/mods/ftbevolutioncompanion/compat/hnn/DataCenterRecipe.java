package dev.ftb.mods.ftbevolutioncompanion.compat.hnn;

import dev.shadowsoffire.hostilenetworks.Hostile;
import dev.shadowsoffire.hostilenetworks.HostileNetworks;
import dev.shadowsoffire.hostilenetworks.data.DataModel;
import dev.shadowsoffire.hostilenetworks.data.ModelTier;
import dev.shadowsoffire.hostilenetworks.data.ModelTierRegistry;
import dev.shadowsoffire.hostilenetworks.item.DataModelItem;
import dev.shadowsoffire.hostilenetworks.util.Templates;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

public class DataCenterRecipe {

    public final ItemStack input;
    public final ItemStack output;

    private static final Identifier SELF_AWARE = HostileNetworks.loc("self_aware");

    public DataCenterRecipe(DataModel model, int idx) {
        this.input = new ItemStack(Hostile.Items.DATA_MODEL);
        DataModelItem.setStoredModel(this.input, model);

        ModelTier selfAware = ModelTierRegistry.INSTANCE.getValue(SELF_AWARE);
        DataModelItem.setData(this.input, model.getRequiredData(selfAware));

        this.output = Templates.create(model.fabDrops().get(idx));
    }
}
