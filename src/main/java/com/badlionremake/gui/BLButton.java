package com.badlionremake.gui;

import com.badlionremake.Palette;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;

/** Flat dark button with a blue underline on hover / when marked as accent (ON). */
public class BLButton extends GuiButton {
    public boolean accent;

    public BLButton(int id, int x, int y, int w, int h, String text) { super(id, x, y, w, h, text); }

    @Override
    public void drawButton(Minecraft mc, int mouseX, int mouseY) {
        if (!visible) return;
        hovered = mouseX >= xPosition && mouseY >= yPosition && mouseX < xPosition + width && mouseY < yPosition + height;
        int fill = !enabled ? Palette.BTN_OFF : hovered ? Palette.BTN_HOVER : Palette.BTN;
        Gui.drawRect(xPosition, yPosition, xPosition + width, yPosition + height, fill);
        Gui.drawRect(xPosition, yPosition + height - 1, xPosition + width, yPosition + height,
                (hovered || accent) && enabled ? Palette.BLUE : Palette.LINE);
        if (accent && enabled) Gui.drawRect(xPosition, yPosition, xPosition + 2, yPosition + height, Palette.BLUE);
        int c = !enabled ? 0xFF5A6675 : hovered ? Palette.WHITE : 0xFFD5DEE9;
        drawCenteredString(mc.fontRendererObj, displayString, xPosition + width / 2, yPosition + (height - 8) / 2, c);
    }
}
