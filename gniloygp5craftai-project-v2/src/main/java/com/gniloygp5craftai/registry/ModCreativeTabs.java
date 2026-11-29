package com.gniloygp5craftai.registry;

import com.gniloygp5craftai.Gniloygp5craftai;
import com.gniloygp5craftai.inventory.GasMaskStacks;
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
                    .icon(() -> new ItemStack(ModItems.GP5_MASK.get()))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.DIGGER_ITEM.get());
                        output.accept(ModBlocks.DIGGER_BLOCK.get());

                        // Противогаз ГП-5
                        output.accept(GasMaskStacks.fullBag());          // сумка в сборе (маска + фильтр + шайба)
                        output.accept(ModItems.GAS_MASK_BAG.get());      // пустая сумка
                        output.accept(ModItems.GP5_MASK.get());
                        output.accept(GasMaskStacks.newFilter(100));     // новый закрытый фильтр
                        output.accept(GasMaskStacks.fullCase());         // шайба с 8 плёнками
                        output.accept(ModItems.FILTER_CAP.get());
                        output.accept(ModItems.FILTER_SEAL.get());
                        output.accept(ModItems.ANTIFOG_FILM.get());

                        // >>> ВСТАВЛЯТЬ СЮДА: новые предметы/блоки во вкладку
                    })
                    .build());

    public static void register(IEventBus bus) {
        TABS.register(bus);
    }
}
