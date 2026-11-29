package com.gniloygp5craftai.inventory;

import com.gniloygp5craftai.registry.ModItems;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;

import java.util.Locale;

/** Какой предмет открыт и как выглядит его меню. */
public enum StackMenuKind {
    BAG, FILTER, CASE, MASK;

    public int slotCount() {
        return switch (this) {
            case BAG -> 3;
            case FILTER -> 2;
            case CASE -> 1;
            case MASK -> 3;
        };
    }

    public int slotX(int i) {
        return switch (this) {
            case BAG -> 44 + 36 * i;
            case FILTER, CASE -> 80;
            case MASK -> i == 0 ? 36 : (i == 1 ? 124 : 80);
        };
    }

    public int slotY(int i) {
        return switch (this) {
            case BAG, CASE -> 40;
            case FILTER -> i == 0 ? 12 : 68;
            case MASK -> i == 2 ? 70 : 30;
        };
    }

    /** Подпись справа от слота (true) или над слотом (false). */
    public boolean captionRight(int i) {
        return this == FILTER || (this == MASK && i == 2);
    }

    public int slotLimit(int slot) {
        return this == CASE ? 8 : 1;
    }

    /** Этот предмет в руке открывается как данное меню? */
    public boolean accepts(ItemStack s) {
        return switch (this) {
            case BAG -> s.is(ModItems.GAS_MASK_BAG.get());
            case FILTER -> s.is(ModItems.GP5_FILTER.get());
            case CASE -> s.is(ModItems.FILM_CASE.get());
            case MASK -> s.is(ModItems.GP5_MASK.get());
        };
    }

    /** Что можно класть в слот. */
    public boolean isValid(int slot, ItemStack s) {
        return switch (this) {
            case BAG -> slot == 0 ? s.is(ModItems.GP5_MASK.get())
                    : slot == 1 ? s.is(ModItems.GP5_FILTER.get())
                    : s.is(ModItems.FILM_CASE.get());
            case FILTER -> slot == 0 ? s.is(ModItems.FILTER_CAP.get()) : s.is(ModItems.FILTER_SEAL.get());
            case CASE -> s.is(ModItems.ANTIFOG_FILM.get());
            case MASK -> slot == 2 ? s.is(ModItems.GP5_FILTER.get()) : s.is(ModItems.ANTIFOG_FILM.get());
        };
    }

    /** Содержимое нового предмета (если у него ещё нет сохранённых данных). */
    public void fillDefaults(ItemStackHandler h) {
        switch (this) {
            case FILTER -> {
                h.setStackInSlot(0, new ItemStack(ModItems.FILTER_CAP.get()));
                h.setStackInSlot(1, new ItemStack(ModItems.FILTER_SEAL.get()));
            }
            case CASE -> h.setStackInSlot(0, new ItemStack(ModItems.ANTIFOG_FILM.get(), 8));
            default -> { }
        }
    }

    public static StackMenuKind forStack(ItemStack s) {
        for (StackMenuKind k : values()) {
            if (k.accepts(s)) return k;
        }
        return null;
    }

    public String titleKey() {
        return "container.gniloygp5craftai." + name().toLowerCase(Locale.ROOT);
    }

    public String captionKey(int slot) {
        return "gui.gniloygp5craftai." + name().toLowerCase(Locale.ROOT) + ".slot" + slot;
    }
}
