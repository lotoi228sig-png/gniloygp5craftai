package com.gniloygp5craftai;

import com.gniloygp5craftai.network.ModNetwork;
import com.gniloygp5craftai.registry.ModBlocks;
import com.gniloygp5craftai.registry.ModCreativeTabs;
import com.gniloygp5craftai.registry.ModItems;
import com.gniloygp5craftai.registry.ModMenus;
import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(Gniloygp5craftai.MOD_ID)
public class Gniloygp5craftai {
    public static final String MOD_ID = "gniloygp5craftai";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Gniloygp5craftai() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.register(modBus);
        ModBlocks.register(modBus);
        ModMenus.register(modBus);
        ModCreativeTabs.register(modBus);

        // >>> ВСТАВЛЯТЬ СЮДА: регистрация новых реестров (мобы, звуки, структуры и т.д.)

        modBus.addListener(this::commonSetup);
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(ModNetwork::register);
    }
}
