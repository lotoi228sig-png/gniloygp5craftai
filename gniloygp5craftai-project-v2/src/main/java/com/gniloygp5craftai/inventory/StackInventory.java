package com.gniloygp5craftai.inventory;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;

/** Инвентарь, который хранится прямо в NBT предмета (сумка, фильтр, шайба, противогаз). */
public class StackInventory extends ItemStackHandler {
    public static final String KEY = "Inventory";

    private final ItemStack owner;
    private final StackMenuKind kind;
    private final boolean autosave;

    public StackInventory(ItemStack owner, StackMenuKind kind, boolean autosave) {
        super(kind.slotCount());
        this.owner = owner;
        this.kind = kind;
        this.autosave = autosave;
        CompoundTag tag = owner.getTag();
        if (tag != null && tag.contains(KEY, Tag.TAG_COMPOUND)) {
            deserializeNBT(tag.getCompound(KEY));
        } else {
            kind.fillDefaults(this);
            if (autosave) save();
        }
    }

    /** Только чтение/правка в памяти. Чтобы записать изменения в предмет, вызови save(). */
    public static StackInventory peek(ItemStack owner, StackMenuKind kind) {
        return new StackInventory(owner, kind, false);
    }

    public void save() {
        if (owner.isEmpty()) return;
        owner.getOrCreateTag().put(KEY, serializeNBT());
    }

    @Override
    protected void onContentsChanged(int slot) {
        if (autosave) save();
    }

    @Override
    public boolean isItemValid(int slot, ItemStack stack) {
        return kind.isValid(slot, stack);
    }

    @Override
    public int getSlotLimit(int slot) {
        return kind.slotLimit(slot);
    }
}
