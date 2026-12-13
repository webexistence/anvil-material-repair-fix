package io.github.webexistence.anvilmaterialrepairfix.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import io.github.webexistence.anvilmaterialrepairfix.util.MaterialsHelper;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {

    @ModifyReturnValue(
            method = "isValidRepairItem",
            at = @At("RETURN")
    )
    public boolean isValidRepairItem(boolean original) {
        ItemStack thisItemStack = (ItemStack) (Object) this;
        Item itemAlternateRepairMaterial = MaterialsHelper.ITEM_TO_MATERIAL_ITEM.get(thisItemStack.getItem());
        boolean foundMaterial = itemAlternateRepairMaterial != null;
        return original || foundMaterial;
    }
}
