package io.github.webexistence.anvilmaterialrepairfix.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import io.github.webexistence.anvilmaterialrepairfix.AnvilMaterialRepairFix;
import io.github.webexistence.anvilmaterialrepairfix.util.MaterialsHelper;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(AnvilMenu.class)
public abstract class AnvilMenuMixin {
    @Unique
    private static final Logger LOGGER = AnvilMaterialRepairFix.LOGGER;


    /**
     * // TODO: maybe this can use ModifyConstant instead?
     * @param originalRepairAmount original 'repairAmount' variable.
     * @param input Item in first anvil slot.
     * @param addition Item in second anvil slot.
     * @param result Item in third anvil slot (output slot).
     * @return Integer replacing 'originalRepairAmount'.
     */
    @ModifyVariable(
            method = "createResult()V",
            at = @At(value = "STORE", ordinal = 0),
            name = "repairAmount"
    )
    private int createResult(
            int originalRepairAmount,
            @Local(name = "input") ItemStack input,
            @Local(name = "addition") ItemStack addition,
            @Local(name = "result") ItemStack result
    ) {
        int itemMaterialCount = MaterialsHelper.ITEM_TO_MATERIAL_COUNT.getOrDefault(input.getItem(), 4);
        LOGGER.info("Initial itemMaterialCount: {}", itemMaterialCount);
        if (addition.getItem().equals(Items.NETHERITE_INGOT)) {
            // special case: repairing netherite gear with netherite ingot costs only ONE material.
            itemMaterialCount = 1;
            LOGGER.info("Overrode itemMaterialCount: {}", itemMaterialCount);
        }
        return Math.min(result.getDamageValue(), result.getMaxDamage() / itemMaterialCount);
    }

    //TODO: cases that require multiple items to repair is bugged in how much it repairs due to a loop in the original code, just below where our existing mixin is targeting. Fix this.
}