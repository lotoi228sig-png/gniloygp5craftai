package com.gniloygp5craftai.registry;

import com.gniloygp5craftai.Gniloygp5craftai;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Gniloygp5craftai.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MAIN_TAB = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("creativetab.gniloygp5craftai.main"))
                    .icon(() -> new ItemStack(ModItems.DIGGER_ITEM.get()))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.DIGGER_ITEM.get());
                        output.accept(ModBlocks.DIGGER_BLOCK.get());
                        // >>> ВСТАВЛЯТЬ СЮДА: новые предметы/блоки во вкладку
                        // output.accept(ModItems.ИМЯ.get());
                    })
                    .build());

    public static void register(IEventBus bus) {
        TABS.register(bus);
    }
}
