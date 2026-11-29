package com.gniloygp5craftai.client;

import com.gniloygp5craftai.inventory.StackMenuKind;
import com.gniloygp5craftai.network.ModNetwork;
import com.gniloygp5craftai.network.OpenMenuPacket;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.Random;

/** Мини-игра: нужно нажать на все «пуговицы». Потом открывается меню предмета. */
public class MiniGameScreen extends Screen {
    private static final int PANEL_W = 176;
    private static final int PANEL_H = 110;
    private static final int BTN = 22;

    private final StackMenuKind kind;
    private final int count;
    private final int[] bx;
    private final int[] by;
    private final boolean[] pressed;

    public MiniGameScreen(Component title, StackMenuKind kind, int count) {
        super(title);
        this.kind = kind;
        this.count = count;
        this.bx = new int[count];
        this.by = new int[count];
        this.pressed = new boolean[count];

        Random random = new Random();
        for (int i = 0; i < count; i++) {
            for (int attempt = 0; attempt < 60; attempt++) {
                int x = 16 + random.nextInt(PANEL_W - 32 - BTN);
                int y = 32 + random.nextInt(PANEL_H - 48 - BTN);
                boolean ok = true;
                for (int j = 0; j < i; j++) {
                    if (Math.abs(x - bx[j]) < BTN + 6 && Math.abs(y - by[j]) < BTN + 6) {
                        ok = false;
                        break;
                    }
                }
                bx[i] = x;
                by[i] = y;
                if (ok) break;
            }
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        renderBackground(g);
        int px = (width - PANEL_W) / 2;
        int py = (height - PANEL_H) / 2;

        g.fill(px - 2, py - 2, px + PANEL_W + 2, py + PANEL_H + 2, 0xFF1E1E1E);
        g.fill(px, py, px + PANEL_W, py + PANEL_H, kind == StackMenuKind.BAG ? 0xFF6E5B2A : 0xFF9A9A9A);
        g.drawCenteredString(font, getTitle(), width / 2, py + 10, 0xFFFFFF);

        for (int i = 0; i < count; i++) {
            int x = px + bx[i];
            int y = py + by[i];
            g.fill(x, y, x + BTN, y + BTN, 0xFF1A1A1A);
            g.fill(x + 2, y + 2, x + BTN - 2, y + BTN - 2, pressed[i] ? 0xFF3FA34D : 0xFFB5B5B5);
            g.fill(x + 8, y + 8, x + BTN - 8, y + BTN - 8, pressed[i] ? 0xFF2B7A35 : 0xFF6A6A6A);
        }
        super.render(g, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            int px = (width - PANEL_W) / 2;
            int py = (height - PANEL_H) / 2;
            for (int i = 0; i < count; i++) {
                int x = px + bx[i];
                int y = py + by[i];
                if (mouseX >= x && mouseX < x + BTN && mouseY >= y && mouseY < y + BTN) {
                    pressed[i] = true;
                }
            }
            boolean all = true;
            for (boolean p : pressed) {
                if (!p) all = false;
            }
            if (all) {
                onClose();
                ModNetwork.CHANNEL.sendToServer(new OpenMenuPacket(kind));
            }
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
}
