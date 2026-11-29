package com.gniloygp5craftai.client;

import com.gniloygp5craftai.Gniloygp5craftai;
import com.gniloygp5craftai.inventory.FilterData;
import com.gniloygp5craftai.inventory.GasMaskData;
import com.gniloygp5craftai.inventory.StackMenuKind;
import com.gniloygp5craftai.item.GasMaskItem;
import com.gniloygp5craftai.network.ModNetwork;
import com.gniloygp5craftai.network.OpenMenuPacket;
import com.gniloygp5craftai.registry.ModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Gniloygp5craftai.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class ClientForgeEvents {
    /** Текущая степень запотевания экрана (0..~0.4). */
    public static float fog = 0.0f;

    private static int sniffTicks = 0;

    // ---------- ЛКМ по предметам ----------
    @SubscribeEvent
    public static void onInteraction(InputEvent.InteractionKeyMappingTriggered event) {
        if (!event.isAttack()) return;

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null || mc.screen != null) return;

        ItemStack stack = player.getMainHandItem();
        boolean shift = Screen.hasShiftDown();

        if (stack.is(ModItems.GAS_MASK_BAG.get())) {
            // Сумка: ЛКМ -> мини-игра с двумя пуговицами
            consume(event);
            mc.setScreen(new MiniGameScreen(Component.translatable("gui.gniloygp5craftai.minigame.bag"), StackMenuKind.BAG, 2));
        } else if (stack.is(ModItems.FILM_CASE.get())) {
            // Шайба: ЛКМ -> мини-игра с крышечкой
            consume(event);
            mc.setScreen(new MiniGameScreen(Component.translatable("gui.gniloygp5craftai.minigame.case"), StackMenuKind.CASE, 1));
        } else if (stack.is(ModItems.GP5_FILTER.get())) {
            // Фильтр: Shift + ЛКМ -> меню
            consume(event);
            if (shift) send(StackMenuKind.FILTER);
        } else if (stack.is(ModItems.GP5_MASK.get()) && shift) {
            // Противогаз: Shift + ЛКМ -> меню
            consume(event);
            send(StackMenuKind.MASK);
        }
    }

    private static void consume(InputEvent.InteractionKeyMappingTriggered event) {
        event.setCanceled(true);
        event.setSwingHand(false);
    }

    private static void send(StackMenuKind kind) {
        ModNetwork.CHANNEL.sendToServer(new OpenMenuPacket(kind));
    }

    // ---------- Тики клиента ----------
    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null) {
            sniffTicks = 0;
            fog = 0.0f;
            return;
        }
        tickSniff(mc, player);
        tickFog(player);
    }

    // Удержание ЛКМ с фильтром в руке = понюхать
    private static void tickSniff(Minecraft mc, LocalPlayer player) {
        ItemStack stack = player.getMainHandItem();
        boolean holding = mc.screen == null
                && mc.options.keyAttack.isDown()
                && !Screen.hasShiftDown()
                && stack.is(ModItems.GP5_FILTER.get());

        if (!holding) {
            sniffTicks = 0;
            return;
        }

        sniffTicks++;
        if (sniffTicks >= 20 && sniffTicks % 10 == 0) {
            if (FilterData.isFullyOpen(stack)) {
                player.displayClientMessage(
                        Component.translatable("message.gniloygp5craftai.sniff", FilterData.getDurability(stack)), true);
            } else {
                player.displayClientMessage(Component.translatable("message.gniloygp5craftai.sniff_closed"), true);
            }
        }
    }

    // Бег в противогазе без плёнок на линзах -> экран запотевает
    private static void tickFog(LocalPlayer player) {
        ItemStack head = player.getItemBySlot(EquipmentSlot.HEAD);
        float target = 0.0f;
        if (head.getItem() instanceof GasMaskItem && player.isSprinting()) {
            target = GasMaskData.missingFilms(head) * 0.20f; // 1 линза = 0.2, 2 линзы = 0.4
        }
        if (fog < target) {
            fog = Math.min(target, fog + 0.01f);
        } else {
            fog = Math.max(target, fog - 0.005f);
        }
    }
}
