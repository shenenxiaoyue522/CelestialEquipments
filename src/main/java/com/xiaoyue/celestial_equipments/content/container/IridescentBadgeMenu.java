package com.xiaoyue.celestial_equipments.content.container;

import com.xiaoyue.celestial_equipments.content.items.curios.IridescentBadge;
import com.xiaoyue.celestial_equipments.register.CEItems;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class IridescentBadgeMenu extends AbstractContainerMenu {

    public static final int COLS = 5;
    public static final int ROWS = 4;
    public static final int GRID_X = (176 - COLS * 18) / 2;
    public static final int GRID_Y = 18;
    public static final int INV_Y = 104;

    public final ItemStack badge;
    public final Container badgeInv;

    public IridescentBadgeMenu(MenuType<?> type, int id, Inventory inv, ItemStack badge) {
        super(type, id);
        this.badge = badge;
        this.badgeInv = new SimpleInventory(badge, IridescentBadge.SLOTS);
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                addSlot(new DyedSlot(badgeInv, col + row * COLS, GRID_X + col * 18, GRID_Y + row * 18));
            }
        }
        addPlayerSlots(inv);
    }

    public static IridescentBadgeMenu fromNetwork(MenuType<?> type, int windowId, Inventory inv, FriendlyByteBuf buf) {
        return new IridescentBadgeMenu(type, windowId, inv, CEItems.IRIDESCENT_BADGE.asStack());
    }

    private void addPlayerSlots(Container playerInv) {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                addSlot(new Slot(playerInv, col + row * 9 + 9, 8 + col * 18, INV_Y + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            addSlot(new Slot(playerInv, col, 8 + col * 18, INV_Y + 58));
        }
    }

    @Override
    public @NotNull ItemStack quickMoveStack(Player player, int index) {
        ItemStack stack;
        Slot slot = slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;
        ItemStack slotItem = slot.getItem();
        stack = slotItem.copy();
        int size = badgeInv.getContainerSize();
        if (index < size) {
            if (!moveItemStackTo(slotItem, size, slots.size(), true)) {
                return ItemStack.EMPTY;
            }
        } else if (!moveItemStackTo(slotItem, 0, size, false)) {
            return ItemStack.EMPTY;
        }
        if (slotItem.isEmpty()) {
            slot.set(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }
        return stack;
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        if (!player.level().isClientSide()) {
            IridescentBadge.refresh(player);
        }
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }
}
