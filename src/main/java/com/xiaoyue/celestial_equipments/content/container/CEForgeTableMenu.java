package com.xiaoyue.celestial_equipments.content.container;

import com.xiaoyue.celestial_equipments.content.recipes.CEForgeRecipe;
import com.xiaoyue.celestial_equipments.register.CEMenus;
import com.xiaoyue.celestial_equipments.register.CERecipes;
import com.xiaoyue.celestial_invoker.content.generic.shared.IControlSlotMenu;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LevelEvent;

import static com.xiaoyue.celestial_equipments.content.recipes.CEForgeRecipe.Inv.OUTPUT;

public class CEForgeTableMenu extends AbstractContainerMenu implements IControlSlotMenu {

    public final ContainerLevelAccess access;
    public final CEForgeRecipe.Inv craftInv;

    public CEForgeTableMenu(int pContainerId, Inventory inv, ContainerLevelAccess access) {
        super(CEMenus.EQUIPMENT_FORGE_TABLE_MENU.get(), pContainerId);
        this.access = access;
        this.craftInv = new CEForgeRecipe.Inv();
        addSlot(slot(craftInv, 0, 16, 36));
        int index = 1;
        for(int row = 0; row < 3; ++row) {
            for(int col = 0; col < 3; ++col) {
                this.addSlot(slot(this.craftInv, index++, 59 + col * 18, 18 + row * 18));
            }
        }
        addSlot(slot(craftInv, OUTPUT, 143, 36));
        addPlayerSlots(inv);
    }

    public static CEForgeTableMenu fromNetwork(MenuType<?> type, int windowId, Inventory inv, FriendlyByteBuf buf) {
        return new CEForgeTableMenu(windowId, inv, ContainerLevelAccess.NULL);
    }

    private void addPlayerSlots(Container playerInv) {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                addSlot(new Slot(playerInv, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            addSlot(new Slot(playerInv, col, 8 + col * 18, 142));
        }
    }

    private void crafting(Level level) {
        if (level.isClientSide()) return;
        var recipe = level.getRecipeManager().getRecipeFor(CERecipes.RT_FORGE.get(), craftInv, level);
        craftInv.setItem(OUTPUT, recipe.map(r -> r.assemble(craftInv, level.registryAccess())).orElse(ItemStack.EMPTY));
        broadcastChanges();
    }

    @Override
    public void onSlotChanged(Slot slot) {
        if (!isOutputSlot(slot.container, slot.getSlotIndex())) {
            access.execute((level, pos) -> crafting(level));
        }
    }

    private boolean isOutputSlot(Container inv, int slot) {
        return inv == craftInv && slot == OUTPUT;
    }

    @Override
    public void onTake(Slot slot, Player player, ItemStack stack) {
        if (isOutputSlot(slot.container, slot.getSlotIndex())) {
            for (int i = 0; i < OUTPUT; i++) {
                craftInv.removeItem(i, 1);
            }
            access.execute((level, pos) -> crafting(level));
            player.level().levelEvent(LevelEvent.SOUND_ANVIL_USED, player.getOnPos(), 0);
        }
    }

    @Override
    public boolean mayPlace(Slot slot, ItemStack stack) {
        return !isOutputSlot(slot.container, slot.getSlotIndex());
    }

    @Override
    public int getMaxStackSize(Slot slot, ItemStack stack) {
        return stack.getMaxStackSize();
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;
        ItemStack slotItem = slot.getItem();
        ItemStack stack = slotItem.copy();
        int start = OUTPUT + 1;
        int hotbar = start + 27;
        if (index < start) {
            if (!moveItemStackTo(slotItem, start, slots.size(), true)) return ItemStack.EMPTY;
        } else if (!moveItemStackTo(slotItem, 0, OUTPUT, false)) {
            if (index < hotbar) {
                if (!moveItemStackTo(slotItem, hotbar, slots.size(), false)) return ItemStack.EMPTY;
            } else if (!moveItemStackTo(slotItem, start, hotbar, false)) return ItemStack.EMPTY;
        }
        if (slotItem.getCount() == stack.getCount()) return ItemStack.EMPTY;
        if (slotItem.isEmpty()) slot.set(ItemStack.EMPTY);
        else slot.setChanged();
        slot.onTake(player, slotItem);
        return stack;
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }

    @Override
    public void removed(Player pPlayer) {
        super.removed(pPlayer);
        craftInv.setItem(OUTPUT, ItemStack.EMPTY);
        Containers.dropContents(pPlayer.level(), pPlayer.getOnPos(), craftInv);
    }
}
