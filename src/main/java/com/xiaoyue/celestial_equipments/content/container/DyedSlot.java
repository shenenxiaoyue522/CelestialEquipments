package com.xiaoyue.celestial_equipments.content.container;

import com.xiaoyue.celestial_equipments.content.library.DyeAttribute;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class DyedSlot extends Slot {

    public DyedSlot(Container container, int index, int x, int y) {
        super(container, index, x, y);
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return DyeAttribute.byStack(stack) != null;
    }

    @Override
    public int getMaxStackSize() {
        return 1;
    }
}
