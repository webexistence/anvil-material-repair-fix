package io.github.webexistence.anvilmaterialrepairfix.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import io.github.webexistence.anvilmaterialrepairfix.AnvilMaterialRepairFix;
import io.github.webexistence.anvilmaterialrepairfix.util.MaterialsHelper;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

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

    /**
     * Cancels out the vanilla `price++` increase for each repair material (resides in the `repairAmount` loop).
     * `LocalIntRef` is used to set the variable. `@ModifyVariable` will not work here as it cannot target
     * a variable being set via unary operator (e.g., `++`).
     * Currently, this hardcodes an XP price of 2 points, which effectively matches the vanilla cost when repairing via new gear item.
     *   // TODO: Consider a greater rebalance that changes the cost calculation for both: repair via material; repair via new gear item.
     * @param ci CallbackInfo
     * @param price Original 'price' variable from source.
     */
    @Inject(
            method = "createResult()V",
            at = @At(value = "INVOKE", target = "java/lang/Math.min (II)I", ordinal = 1)
    )
    private void changeMaterialCountCost(CallbackInfo ci, @Local(name = "price") LocalIntRef price) {
        LOGGER.info("running changeMaterialCountCost()");
        // TODO: add constant to AnvilMaterialRepairFix.java to replace redundant instances of '4', in reference to the vanilla material repair amount.
        price.set(2);
    }
}