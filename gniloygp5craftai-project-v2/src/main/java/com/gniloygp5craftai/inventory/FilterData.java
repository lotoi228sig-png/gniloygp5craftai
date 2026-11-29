package com.gniloygp5craftai.inventory;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;

/** Данные фильтра ГП-5: прочность в процентах и состояние крышки/пломбы. */
public final class FilterData {
    public static final String DURABILITY = "Durability";

    private FilterData() { }

    public static int getDurability(ItemStack filter) {
        CompoundTag tag = filter.getTag();
        return (tag != null && tag.contains(DURABILITY)) ? tag.getInt(DURABILITY) : 100;
    }

    public static void setDurability(ItemStack filter, int value) {
        filter.getOrCreateTag().putInt(DURABILITY, Mth.clamp(value, 0, 100));
    }

    /** Крышка и пломба сняты. */
    public static boolean isFullyOpen(ItemStack filter) {
        StackInventory inv = StackInventory.peek(filter, StackMenuKind.FILTER);
        return inv.getStackInSlot(0).isEmpty() && inv.getStackInSlot(1).isEmpty();
    }

    /** Фильтр пропускает воздух: полностью открыт и ещё не выработан. */
    public static boolean isWorking(ItemStack filter) {
        return isFullyOpen(filter) && getDurability(filter) > 0;
    }
}
