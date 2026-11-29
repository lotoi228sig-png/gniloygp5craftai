package com.gniloygp5craftai.client;

import com.gniloygp5craftai.Gniloygp5craftai;
import com.gniloygp5craftai.registry.ModMenus;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = Gniloygp5craftai.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {

    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> MenuScreens.register(ModMenus.STACK_MENU.get(), StackScreen::new));
    }

    // Запотевание экрана в противогазе без плёнок
    @SubscribeEvent
    public static void registerOverlays(RegisterGuiOverlaysEvent event) {
        event.registerAbove(VanillaGuiOverlay.VIGNETTE.id(), "gas_mask_fog", (gui, graphics, partialTick, width, height) -> {
            float fog = ClientForgeEvents.fog;
            if (fog <= 0.01f) return;
            int alpha = Mth.clamp((int) (fog * 255.0f), 0, 255);
            graphics.fill(0, 0, width, height, (alpha << 24) | 0xDFE8EA);
        });
    }
}
