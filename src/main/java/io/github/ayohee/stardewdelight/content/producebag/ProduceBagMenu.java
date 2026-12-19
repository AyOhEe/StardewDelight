package io.github.ayohee.stardewdelight.content.producebag;

import io.github.ayohee.stardewdelight.SDTags;
import io.github.ayohee.stardewdelight.register.SDMenus;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.items.SlotItemHandler;

public class ProduceBagMenu extends AbstractContainerMenu {
    private Inventory playerInventory;
    private ItemStack originalStack;

    // Client constructor
    public ProduceBagMenu(int containerID, Inventory playerInventory) {
        this(containerID, playerInventory, new ItemStackHandler(ProduceBagItem.PRODUCE_BAG_SLOTS));
    }

    // Server constructor
    public ProduceBagMenu(int containerID, Inventory playerInventory, IItemHandler dataInventory) {
        super(SDMenus.PRODUCE_BAG_MENU.get(), containerID);
        this.playerInventory = playerInventory;
        this.originalStack = playerInventory.getSelected();


        for (int col = 0; col < 9; col++) {
            for (int row = 0; row < 2; row++) {
                addSlot(new SlotItemHandler(dataInventory, (row * 9) + col, 8 + (col * 18), 18 + (row * 18)) {
                    @Override
                    public boolean mayPlace(ItemStack stack) {
                        return super.mayPlace(stack) && stack.is(SDTags.ItemTags.PRODUCE_BAG_ACCEPTS);
                    }
                });
            }
        }

        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                addInventorySlot((row * 9) + col + 9, 8 + (col * 18), 68 + (row * 18));
            }
        }
        for (int hotbarSlot = 0; hotbarSlot < 9; ++hotbarSlot) {
            addInventorySlot(hotbarSlot, 8 + hotbarSlot * 18, 126);
        }
    }

    private void addInventorySlot(int index, int x, int y) {
        if (index == playerInventory.selected) {
            addSlot(new Slot(playerInventory, index, x, y) {
                @Override
                public boolean mayPickup(Player player) {
                    return false;
                }
            });
        } else {
            addSlot(new Slot(playerInventory, index, x, y));
        }
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = this.slots.get(index);
        if (!slot.hasItem()) {
            return ItemStack.EMPTY;
        }

        ItemStack slotStack = slot.getItem();
        ItemStack originalStack = slotStack.copy();
        if (index < 18) {
            if (!this.moveItemStackTo(slotStack, 18, this.slots.size(), true)) {
                return ItemStack.EMPTY;
            }
        } else if (!this.moveItemStackTo(slotStack, 0, 18, false)) {
            return ItemStack.EMPTY;
        }

        if (slotStack.isEmpty()) {
            slot.setByPlayer(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }

        return originalStack;
    }

    @Override
    public boolean stillValid(Player player) {
        return playerInventory.getSelected() == originalStack;
    }
}
