package com.gniloygp5craftai.client;

import com.gniloygp5craftai.inventory.StackMenu;
import com.gniloygp5craftai.inventory.StackMenuKind;
import com.gniloygp5craftai.registry.ModItems;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

/** Окно меню предмета. Рисуется без текстур, прямоугольниками. */
public class StackScreen extends AbstractContainerScreen<StackMenu> {

    public StackScreen(StackMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.imageWidth = 176;
        this.imageHeight = 176;
        this.inventoryLabelY = 83;
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        renderBackground(g);
        super.render(g, mouseX, mouseY, partialTick);
        renderTooltip(g, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics g, float partialTick, int mouseX, int mouseY) {
        int x = leftPos;
        int y = topPos;

        // панель
        g.fill(x, y, x + imageWidth, y + imageHeight, 0xFFC6C6C6);
        g.fill(x, y, x + imageWidth, y + 1, 0xFFFFFFFF);
        g.fill(x, y, x + 1, y + imageHeight, 0xFFFFFFFF);
        g.fill(x, y + imageHeight - 1, x + imageWidth, y + imageHeight, 0xFF555555);
        g.fill(x + imageWidth - 1, y, x + imageWidth, y + imageHeight, 0xFF555555);

        // фон слотов
        for (Slot slot : menu.slots) {
            int sx = x + slot.x - 1;
            int sy = y + slot.y - 1;
            g.fill(sx, sy, sx + 18, sy + 18, 0xFF373737);
            g.fill(sx + 1, sy + 1, sx + 17, sy + 17, slot instanceof StackMenu.LockedSlot ? 0xFFB06060 : 0xFF8B8B8B);
        }

        StackMenuKind kind = menu.getKind();

        // большая картинка по центру (фильтр / противогаз)
        if (kind == StackMenuKind.FILTER) {
            drawBig(g, new ItemStack(ModItems.GP5_FILTER.get()), x + 72, y + 32, 2.0f);
        } else if (kind == StackMenuKind.MASK) {
            drawBig(g, new ItemStack(ModItems.GP5_MASK.get()), x + 64, y + 12, 3.0f);
        }

        // подписи слотов
        for (int i = 0; i < kind.slotCount(); i++) {
            Component caption = Component.translatable(kind.captionKey(i));
            int sx = x + kind.slotX(i);
            int sy = y + kind.slotY(i);
            if (kind.captionRight(i)) {
                g.drawString(font, caption, sx + 22, sy + 5, 0x404040, false);
            } else {
                g.drawCenteredString(font, caption, sx + 8, sy - 11, 0x404040);
            }
        }
    }

    private void drawBig(GuiGraphics g, ItemStack stack, int px, int py, float scale) {
        g.pose().pushPose();
        g.pose().translate(px, py, 0);
        g.pose().scale(scale, scale, 1.0f);
        g.renderItem(stack, 0, 0);
        g.pose().popPose();
    }
}
