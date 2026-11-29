package com.gniloygp5craftai.registry;

import com.gniloygp5craftai.Gniloygp5craftai;
import com.gniloygp5craftai.item.GasMaskItem;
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

    // ---- Противогаз ГП-5 ----
    public static final RegistryObject<Item> GAS_MASK_BAG =
            ITEMS.register("gas_mask_bag", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> GP5_MASK =
            ITEMS.register("gp5_mask", () -> new GasMaskItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> GP5_FILTER =
            ITEMS.register("gp5_filter", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> FILTER_CAP =
            ITEMS.register("filter_cap", () -> new Item(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> FILTER_SEAL =
            ITEMS.register("filter_seal", () -> new Item(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> FILM_CASE =
            ITEMS.register("film_case", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> ANTIFOG_FILM =
            ITEMS.register("antifog_film", () -> new Item(new Item.Properties().stacksTo(16)));

    // >>> ВСТАВЛЯТЬ СЮДА: новые предметы
    // public static final RegistryObject<Item> ИМЯ = ITEMS.register("id_predmeta", () -> new Item(new Item.Properties()));

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
