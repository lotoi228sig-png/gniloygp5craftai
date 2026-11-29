package com.gniloygp5craftai.registry;

import com.gniloygp5craftai.Gniloygp5craftai;
import com.gniloygp5craftai.inventory.StackMenu;
import com.gniloygp5craftai.inventory.StackMenuKind;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModMenus {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(ForgeRegistries.MENU_TYPES, Gniloygp5craftai.MOD_ID);

    // Одно меню на все предметы-контейнеры (сумка, фильтр, шайба, противогаз).
    // Какой именно предмет открыт, передаётся в StackMenuKind.
    public static final RegistryObject<MenuType<StackMenu>> STACK_MENU = MENUS.register("stack_menu",
            () -> IForgeMenuType.create((id, inv, buf) -> new StackMenu(id, inv, buf.readEnum(StackMenuKind.class))));

    public static void register(IEventBus bus) {
        MENUS.register(bus);
    }
}
