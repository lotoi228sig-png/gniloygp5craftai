package com.gniloygp5craftai;

import com.gniloygp5craftai.registry.ModBlocks;
import com.gniloygp5craftai.registry.ModCreativeTabs;
import com.gniloygp5craftai.registry.ModItems;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

@Mod(Gniloygp5craftai.MOD_ID)
public class Gniloygp5craftai {
    public static final String MOD_ID = "gniloygp5craftai";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Gniloygp5craftai() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();

        // Регистрация всего контента мода
        ModItems.register(modBus);
        ModBlocks.register(modBus);
        ModCreativeTabs.register(modBus);

        // >>> ВСТАВЛЯТЬ СЮДА: регистрация новых реестров (мобы, звуки, структуры и т.д.)
        // Пример: ModEntities.register(modBus);

        MinecraftForge.EVENT_BUS.register(this);
    }
}
