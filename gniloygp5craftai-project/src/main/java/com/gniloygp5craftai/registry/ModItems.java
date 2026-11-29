package com.gniloygp5craftai.registry;

import com.gniloygp5craftai.Gniloygp5craftai;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Gniloygp5craftai.MOD_ID);

    // Пример предмета
    public static final RegistryObject<Item> DIGGER_ITEM =
            ITEMS.register("digger_item", () -> new Item(new Item.Properties()));

    // >>> ВСТАВЛЯТЬ СЮДА: новые предметы
    // public static final RegistryObject<Item> ИМЯ = ITEMS.register("id_predmeta", () -> new Item(new Item.Properties()));

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
