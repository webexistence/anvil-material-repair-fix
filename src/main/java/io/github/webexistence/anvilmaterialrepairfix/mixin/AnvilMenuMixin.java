package io.github.webexistence.anvilmaterialrepairfix.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import io.github.webexistence.anvilmaterialrepairfix.AnvilMaterialRepairFix;
import io.github.webexistence.anvilmaterialrepairfix.util.MaterialsHelper;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(AnvilMenu.class)
public abstract class AnvilMenuMixin {
    @Unique
    private static final Logger LOGGER = AnvilMaterialRepairFix.LOGGER;


    /**
     * Sets the amount of material required to repair an item in the anvil.
     * @param originalMaterialCount Vanilla material repair count (4).
     * @param input Item in first anvil slot.
     * @param addition Item in second anvil slot.
     * @param result Item in third anvil slot (output slot).
     * @return Integer replacing 'originalRepairAmount'.
     */
    @ModifyConstant(
            method = "createResult()V",
            constant = @Constant(intValue = 4)
    )
    private int changeMaterialCount(
            int originalMaterialCount,
            @Local(name = "input") ItemStack input,
            @Local(name = "addition") ItemStack addition,
            @Local(name = "result") ItemStack result
    ) {
        int itemMaterialCount = MaterialsHelper.ITEM_TO_MATERIAL_COUNT.getOrDefault(input.getItem(), originalMaterialCount);
        LOGGER.info("Initial itemMaterialCount: {}", itemMaterialCount);
        if (addition.getItem().equals(Items.NETHERITE_INGOT)) {
            // special case: repairing netherite gear with netherite ingot costs only ONE material.
            itemMaterialCount = 1;
            LOGGER.info("Overrode itemMaterialCount: {}", itemMaterialCount);
        }
        return itemMaterialCount;
    }

    //TODO: cases that require multiple items to repair currently costs more for each item. I plan to address this.
}