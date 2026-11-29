package com.gniloygp5craftai.inventory;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/** Логика надетого противогаза. */
public final class GasMaskData {
    /** Раз во сколько тиков фильтр теряет 1% прочности (240 тиков = 12 секунд). */
    public static final int DRAIN_INTERVAL_TICKS = 240;

    private GasMaskData() { }

    /** Сколько линз (0..2) без незапотевающей плёнки. */
    public static int missingFilms(ItemStack mask) {
        StackInventory inv = StackInventory.peek(mask, StackMenuKind.MASK);
        int missing = 0;
        if (inv.getStackInSlot(0).isEmpty()) missing++;
        if (inv.getStackInSlot(1).isEmpty()) missing++;
        return missing;
    }

    /** Вызывается на сервере каждый тик, пока противогаз надет. */
    public static void serverTick(ItemStack mask, Player player) {
        StackInventory inv = StackInventory.peek(mask, StackMenuKind.MASK);
        ItemStack filter = inv.getStackInSlot(2);
        if (filter.isEmpty()) return; // фильтра нет: маска открыта, дышать можно

        if (!FilterData.isWorking(filter)) {
            // Фильтр закрыт (крышка/пломба) или выработан: кислород кончается.
            // Ванильное восстановление даёт +4 за тик, поэтому отнимаем 5: итого -1 за тик.
            int air = player.getAirSupply() - 5;
            if (air <= -20) {
                player.setAirSupply(0);
                player.hurt(player.damageSources().drown(), 2.0F);
            } else {
                player.setAirSupply(air);
            }
            return;
        }

        // Рабочий фильтр медленно вырабатывается.
        if (player.tickCount % DRAIN_INTERVAL_TICKS == 0) {
            FilterData.setDurability(filter, FilterData.getDurability(filter) - 1);
            inv.save();
        }
    }
}
