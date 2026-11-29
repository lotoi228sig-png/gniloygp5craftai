package com.gniloygp5craftai.inventory;

import com.gniloygp5craftai.registry.ModItems;
import net.minecraft.world.item.ItemStack;

/** Готовые наборы для творческого режима и для тестов. */
public final class GasMaskStacks {
    private GasMaskStacks() { }

    /** Новый фильтр: крышка и пломба на месте. */
    public static ItemStack newFilter(int durability) {
        ItemStack filter = new ItemStack(ModItems.GP5_FILTER.get());
        new StackInventory(filter, StackMenuKind.FILTER, true); // запишет крышку и пломбу
        FilterData.setDurability(filter, durability);
        return filter;
    }

    /** Шайба с 8 плёнками. */
    public static ItemStack fullCase() {
        ItemStack box = new ItemStack(ModItems.FILM_CASE.get());
        new StackInventory(box, StackMenuKind.CASE, true); // запишет 8 плёнок
        return box;
    }

    /** Сумка в сборе: противогаз + новый фильтр + шайба. */
    public static ItemStack fullBag() {
        ItemStack bag = new ItemStack(ModItems.GAS_MASK_BAG.get());
        StackInventory inv = new StackInventory(bag, StackMenuKind.BAG, true);
        inv.setStackInSlot(0, new ItemStack(ModItems.GP5_MASK.get()));
        inv.setStackInSlot(1, newFilter(100));
        inv.setStackInSlot(2, fullCase());
        return bag;
    }
}
