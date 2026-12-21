package com.badlionremake.gui;

import com.badlionremake.Config;
import com.badlionremake.Palette;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Keyboard;

import java.io.IOException;

public abstract class BLScreen extends GuiScreen {
    protected final GuiScreen parent;

    protected BLScreen(GuiScreen parent) { this.parent = parent; }

    protected void backdrop() {
        drawGradientRect(0, 0, width, height, Palette.BG_TOP, Palette.BG_BOTTOM);
        drawRect(0, 0, width, 2, Palette.BLUE);
        drawRect(0, height - 18, width, height, 0xB00A0F16);
        drawCenteredString(fontRendererObj, "Badlion Client Remake  |  fan-made, not affiliated with Badlion",
                width / 2, height - 13, Palette.MUTED);
    }

    protected void close() { mc.displayGuiScreen(parent); }

    @Override
    protected void keyTyped(char c, int key) throws IOException {
        if (key == Keyboard.KEY_ESCAPE) close(); else super.keyTyped(c, key);
    }

    @Override
    public void onGuiClosed() { Config.save(); }
}
