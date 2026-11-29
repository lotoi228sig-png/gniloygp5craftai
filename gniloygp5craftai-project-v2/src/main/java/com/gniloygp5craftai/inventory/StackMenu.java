package com.gniloygp5craftai.inventory;

import com.gniloygp5craftai.registry.ModMenus;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;

/** Меню предмета из руки: слоты хранятся в NBT самого предмета. */
public class StackMenu extends AbstractContainerMenu {
    public static final int INV_Y = 94;

    private final StackMenuKind kind;
    private final ItemStack owner;

    public StackMenu(int containerId, Inventory playerInv, StackMenuKind kind) {
        super(ModMenus.STACK_MENU.get(), containerId);
        this.kind = kind;

        ItemStack hand = playerInv.player.getMainHandItem();
        this.owner = kind.accepts(hand) ? hand : ItemStack.EMPTY;

        StackInventory handler = new StackInventory(owner, kind, true);
        for (int i = 0; i < kind.slotCount(); i++) {
            addSlot(new HandlerSlot(handler, i, kind.slotX(i), kind.slotY(i)));
        }

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                addSlot(new Slot(playerInv, col + row * 9 + 9, 8 + col * 18, INV_Y + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            int x = 8 + col * 18;
            int y = INV_Y + 58;
            // Слот с открытым предметом блокируем, чтобы его нельзя было вытащить
            addSlot(col == playerInv.selected ? new LockedSlot(playerInv, col, x, y) : new Slot(playerInv, col, x, y));
        }
    }

    public StackMenuKind getKind() {
        return kind;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = this.slots.get(index);
        if (slot == null || !slot.hasItem() || !slot.mayPickup(player)) return ItemStack.EMPTY;

        ItemStack stack = slot.getItem();
        ItemStack copy = stack.copy();
        int containerSlots = kind.slotCount();

        if (index < containerSlots) {
            if (!this.moveItemStackTo(stack, containerSlots, this.slots.size(), true)) return ItemStack.EMPTY;
        } else {
            if (!this.moveItemStackTo(stack, 0, containerSlots, false)) return ItemStack.EMPTY;
        }

        if (stack.isEmpty()) {
            slot.set(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        return !owner.isEmpty() && player.getMainHandItem() == owner;
    }

    /** Слот инвентаря предмета: лимит стака берём из инвентаря (в шайбе до 8 плёнок). */
    public static class HandlerSlot extends SlotItemHandler {
        public HandlerSlot(IItemHandler handler, int index, int x, int y) {
            super(handler, index, x, y);
        }

        @Override
        public int getMaxStackSize() {
            return getItemHandler().getSlotLimit(getSlotIndex());
        }
    }

    /** Слот, из которого нельзя ничего ни взять, ни положить. */
    public static class LockedSlot extends Slot {
        public LockedSlot(Container container, int index, int x, int y) {
            super(container, index, x, y);
        }

        @Override
        public boolean mayPickup(Player player) {
            return false;
        }

        @Override
        public boolean mayPlace(ItemStack stack) {
            return false;
        }
    }
}
