package io.github.webexistence.anvilmaterialrepairfix.util;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.Map;
import java.util.Set;

public final class MaterialsHelper {
    public static final Map<Item, Integer> ITEM_TO_MATERIAL_COUNT = Map.<Item, Integer>ofEntries(
            // Shovels
            Map.entry(Items.WOODEN_SHOVEL, 1),
            Map.entry(Items.GOLDEN_SHOVEL, 1),
            Map.entry(Items.STONE_SHOVEL, 1),
            Map.entry(Items.COPPER_SHOVEL, 1),
            Map.entry(Items.IRON_SHOVEL, 1),
            Map.entry(Items.DIAMOND_SHOVEL, 1),
            Map.entry(Items.NETHERITE_SHOVEL, 1),
            // Spears
            Map.entry(Items.WOODEN_SPEAR, 1),
            Map.entry(Items.GOLDEN_SPEAR, 1),
            Map.entry(Items.STONE_SPEAR, 1),
            Map.entry(Items.COPPER_SPEAR, 1),
            Map.entry(Items.IRON_SPEAR, 1),
            Map.entry(Items.DIAMOND_SPEAR, 1),
            Map.entry(Items.NETHERITE_SPEAR, 1),
            // Hoes
            Map.entry(Items.WOODEN_HOE, 2),
            Map.entry(Items.GOLDEN_HOE, 2),
            Map.entry(Items.STONE_HOE, 2),
            Map.entry(Items.COPPER_HOE, 2),
            Map.entry(Items.IRON_HOE, 2),
            Map.entry(Items.DIAMOND_HOE, 2),
            Map.entry(Items.NETHERITE_HOE, 2),
            // Swords
            Map.entry(Items.WOODEN_SWORD, 2),
            Map.entry(Items.GOLDEN_SWORD, 2),
            Map.entry(Items.STONE_SWORD, 2),
            Map.entry(Items.COPPER_SWORD, 2),
            Map.entry(Items.IRON_SWORD, 2),
            Map.entry(Items.DIAMOND_SWORD, 2),
            Map.entry(Items.NETHERITE_SWORD, 2),
            // Axes
            Map.entry(Items.WOODEN_AXE, 3),
            Map.entry(Items.GOLDEN_AXE, 3),
            Map.entry(Items.STONE_AXE, 3),
            Map.entry(Items.COPPER_AXE, 3),
            Map.entry(Items.IRON_AXE, 3),
            Map.entry(Items.DIAMOND_AXE, 3),
            Map.entry(Items.NETHERITE_AXE, 3),
            // Pickaxes
            Map.entry(Items.WOODEN_PICKAXE, 3),
            Map.entry(Items.GOLDEN_PICKAXE, 3),
            Map.entry(Items.STONE_PICKAXE, 3),
            Map.entry(Items.COPPER_PICKAXE, 3),
            Map.entry(Items.IRON_PICKAXE, 3),
            Map.entry(Items.DIAMOND_PICKAXE, 3),
            Map.entry(Items.NETHERITE_PICKAXE, 3),
            // Boots
            Map.entry(Items.LEATHER_BOOTS, 4),
            Map.entry(Items.GOLDEN_BOOTS, 4),
            Map.entry(Items.CHAINMAIL_BOOTS, 4),
            Map.entry(Items.COPPER_BOOTS, 4),
            Map.entry(Items.IRON_BOOTS, 4),
            Map.entry(Items.DIAMOND_BOOTS, 4),
            Map.entry(Items.NETHERITE_BOOTS, 4),
            // Helmets
            Map.entry(Items.LEATHER_HELMET, 5),
            Map.entry(Items.GOLDEN_HELMET, 5),
            Map.entry(Items.CHAINMAIL_HELMET, 5),
            Map.entry(Items.COPPER_HELMET, 5),
            Map.entry(Items.IRON_HELMET, 5),
            Map.entry(Items.DIAMOND_HELMET, 5),
            Map.entry(Items.NETHERITE_HELMET, 5),
            // Leggings
            Map.entry(Items.LEATHER_LEGGINGS, 7),
            Map.entry(Items.GOLDEN_LEGGINGS, 7),
            Map.entry(Items.CHAINMAIL_LEGGINGS, 7),
            Map.entry(Items.COPPER_LEGGINGS, 7),
            Map.entry(Items.IRON_LEGGINGS, 7),
            Map.entry(Items.DIAMOND_LEGGINGS, 7),
            Map.entry(Items.NETHERITE_LEGGINGS, 7),
            // Chestplates
            Map.entry(Items.LEATHER_CHESTPLATE, 8),
            Map.entry(Items.GOLDEN_CHESTPLATE, 8),
            Map.entry(Items.CHAINMAIL_CHESTPLATE, 8),
            Map.entry(Items.COPPER_CHESTPLATE, 8),
            Map.entry(Items.IRON_CHESTPLATE, 8),
            Map.entry(Items.DIAMOND_CHESTPLATE, 8),
            Map.entry(Items.NETHERITE_CHESTPLATE, 8),
            // Non-tiered gear
            Map.entry(Items.MACE, 1),
            Map.entry(Items.TRIDENT, 3),
            Map.entry(Items.SHIELD, 6),
            Map.entry(Items.ELYTRA, 4)
    );

    // I considered making this part of the above map, so a `Map<Item, <Item, Integer>>`; however, most items already
    // have a reasonable repair material in the vanilla code. These are exceptions, so I put them in a separate map.
    public static final Map<Item, Item> ITEM_TO_MATERIAL_ITEM = Map.<Item, Item>ofEntries(
            Map.entry(Items.TRIDENT, Items.PRISMARINE_SHARD),
            Map.entry(Items.NETHERITE_SHOVEL, Items.DIAMOND),
            Map.entry(Items.NETHERITE_SPEAR, Items.DIAMOND),
            Map.entry(Items.NETHERITE_HOE, Items.DIAMOND),
            Map.entry(Items.NETHERITE_SWORD, Items.DIAMOND),
            Map.entry(Items.NETHERITE_AXE, Items.DIAMOND),
            Map.entry(Items.NETHERITE_PICKAXE, Items.DIAMOND),
            Map.entry(Items.NETHERITE_BOOTS, Items.DIAMOND),
            Map.entry(Items.NETHERITE_HELMET, Items.DIAMOND),
            Map.entry(Items.NETHERITE_LEGGINGS, Items.DIAMOND),
            Map.entry(Items.NETHERITE_CHESTPLATE, Items.DIAMOND)
    );
}
