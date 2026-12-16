package dev.ftb.mods.ftbevolutioncompanion.compat.mahoutsukai;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.neoforged.fml.ModList;
import stepsword.mahoutsukai.block.BlockBase;
import stepsword.mahoutsukai.block.ModBlocks;
import stepsword.mahoutsukai.block.spells.Mahoujin;
import stepsword.mahoutsukai.block.spells.MahoujinRecipeRegistrar;
import stepsword.mahoutsukai.item.ModItems;
import stepsword.mahoutsukai.item.catalysts.PowderedCatalyst;
import stepsword.mahoutsukai.tile.MahoujinTileEntity;
import stepsword.mahoutsukai.util.UnorderedList;

public final class MahouSpellRecipes {
    public static final String AETERNIUM = "ftbevo_aeternium";
    public static final String ADAMANTITE = "ftbevo_adamantite";

    private static final Map<String, Identifier> CUSTOM_ITEMS = Map.of(
            AETERNIUM, Identifier.fromNamespaceAndPath("ftbarmory", "aeternium_dust"),
            ADAMANTITE, Identifier.fromNamespaceAndPath("ftbarmory", "adamantite_dust"));

    private static final Map<String, Color> CUSTOM_COLORS =
            Map.of(AETERNIUM, new Color(121, 71, 162), ADAMANTITE, new Color(74, 99, 102));

    private static final Color NO_COLOR = new Color(0, 0, 0, 0);

    private static List<Swap> swaps;

    private MahouSpellRecipes() {}

    private record Swap(UnorderedList from, UnorderedList to) {}

    private static synchronized List<Swap> swaps() {
        if (swaps == null) {
            List<Swap> list = new ArrayList<>();
            if (ModList.get().isLoaded("ftbarmory")) {
                String iron = MahoujinRecipeRegistrar.POWDERED_IRON;
                String gold = MahoujinRecipeRegistrar.POWDERED_GOLD;
                String diamond = MahoujinRecipeRegistrar.POWDERED_DIAMOND;
                String emerald = MahoujinRecipeRegistrar.POWDERED_EMERALD;
                String eye = MahoujinRecipeRegistrar.POWDERED_EYE;
                list.add(swap(eye, eye, iron, eye, eye, AETERNIUM));
                list.add(swap(iron, iron, emerald, iron, AETERNIUM, emerald));
                list.add(swap(gold, emerald, diamond, gold, ADAMANTITE, diamond));
                list.add(swap(emerald, iron, diamond, emerald, ADAMANTITE, diamond));
            }
            swaps = List.copyOf(list);
        }
        return swaps;
    }

    private static Swap swap(String a, String b, String c, String x, String y, String z) {
        return new Swap(MahoujinRecipeRegistrar.makeRecipe(a, b, c), MahoujinRecipeRegistrar.makeRecipe(x, y, z));
    }

    public static void applySwaps() {
        for (Swap swap : swaps()) {
            BlockBase block = MahoujinRecipeRegistrar.recipes.remove(swap.from());
            Boolean cloth = MahoujinRecipeRegistrar.needsCloth.remove(swap.from());
            if (block != null) {
                MahoujinRecipeRegistrar.recipes.put(copy(swap.to()), block);
            }
            if (cloth != null) {
                MahoujinRecipeRegistrar.needsCloth.put(copy(swap.to()), cloth);
            }
        }
    }

    public static UnorderedList remap(UnorderedList recipe) {
        if (recipe == null) {
            return null;
        }
        for (Swap swap : swaps()) {
            if (swap.from().equals(recipe)) {
                return copy(swap.to());
            }
        }
        return recipe;
    }

    public static UnorderedList copy(UnorderedList recipe) {
        return new UnorderedList(new ArrayList<>(recipe.getOrder()));
    }

    public static boolean isCustom(String catalyst) {
        return CUSTOM_ITEMS.containsKey(catalyst);
    }

    public static boolean hasCustom(UnorderedList recipe) {
        return recipe != null && recipe.getKeys().stream().anyMatch(MahouSpellRecipes::isCustom);
    }

    public static String customCatalystOf(ItemStack stack) {
        if (stack.isEmpty()) {
            return null;
        }
        Identifier id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        for (Map.Entry<String, Identifier> entry : CUSTOM_ITEMS.entrySet()) {
            if (entry.getValue().equals(id)) {
                return entry.getKey();
            }
        }
        return null;
    }

    public static String catalystOf(ItemStack stack) {
        if (stack.getItem() instanceof PowderedCatalyst catalyst) {
            return catalyst.getCatalystName();
        }
        return customCatalystOf(stack);
    }

    public static Item itemFor(Object catalyst) {
        if (!(catalyst instanceof String name)) {
            return null;
        }
        Identifier id = CUSTOM_ITEMS.get(name);
        if (id == null) {
            return MahoujinRecipeRegistrar.ingredients.get(name);
        }
        Item item = BuiltInRegistries.ITEM.getValue(id);
        return item == Items.AIR ? null : item;
    }

    public static Color colorOf(String catalyst) {
        Color custom = CUSTOM_COLORS.get(catalyst);
        if (custom != null) {
            return custom;
        }
        return ModItems.catalystMap.get(catalyst) instanceof PowderedCatalyst powder ? powder.COLOR : NO_COLOR;
    }

    public static Color[] colorsOf(List<String> catalysts) {
        Color[] colors = new Color[] {NO_COLOR, NO_COLOR, NO_COLOR};
        for (int i = 0; i < Math.min(3, catalysts.size()); i++) {
            colors[i] = colorOf(catalysts.get(i));
        }
        return colors;
    }

    public static Item spellCloth() {
        return Item.byBlock((Block) ModBlocks.spellClothBlock.get());
    }

    public static boolean hasMaterials(Player player, UnorderedList recipe, boolean cloth) {
        Map<String, Integer> counts = new HashMap<>();
        boolean hasCloth = false;
        Inventory inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            ItemStack stack = inventory.getItem(i);
            String catalyst = catalystOf(stack);
            if (catalyst != null) {
                counts.merge(catalyst, stack.getCount(), Integer::sum);
            }
            if (stack.is(spellCloth())) {
                hasCloth = true;
            }
        }
        if (cloth && !hasCloth) {
            return false;
        }
        for (String catalyst : recipe.getKeys()) {
            if (counts.getOrDefault(catalyst, 0) < recipe.get(catalyst)) {
                return false;
            }
        }
        return true;
    }

    private static void consume(Player player, UnorderedList recipe, boolean cloth) {
        Map<String, Integer> remaining = new HashMap<>();
        for (String catalyst : recipe.getKeys()) {
            remaining.put(catalyst, recipe.get(catalyst));
        }
        boolean clothLeft = cloth;
        Inventory inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            ItemStack stack = inventory.getItem(i);
            if (clothLeft && stack.is(spellCloth())) {
                stack.shrink(1);
                clothLeft = false;
                continue;
            }
            String catalyst = catalystOf(stack);
            int needed = catalyst == null ? 0 : remaining.getOrDefault(catalyst, 0);
            if (needed > 0) {
                int taken = Math.min(needed, stack.getCount());
                stack.shrink(taken);
                remaining.put(catalyst, needed - taken);
            }
        }
        inventory.setChanged();
    }

    public static InteractionResult redraw(
            Mahoujin circle,
            MahoujinTileEntity tile,
            Level level,
            Player player,
            BlockPos pos,
            UnorderedList recipe,
            boolean cloth) {
        if (!hasMaterials(player, recipe, cloth)) {
            return InteractionResult.FAIL;
        }
        consume(player, recipe, cloth);
        if (cloth) {
            tile.setCloth(true);
        }
        tile.setCatalysts(copy(recipe));
        circle.transformToSpell(tile, level, player, pos);
        return InteractionResult.SUCCESS;
    }
}
