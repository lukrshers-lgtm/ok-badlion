package com.badlionremake.gui;

import com.badlionremake.Palette;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiSelectWorld;
import net.minecraftforge.fml.client.GuiModList;

import java.io.IOException;

public class BadlionMainMenu extends BLScreen {
    public BadlionMainMenu() { super(null); }

    @Override
    public void initGui() {
        buttonList.clear();
        int cx = width / 2, y = Math.max(height / 2 - 20, 70);
        buttonList.add(new BLButton(1, cx - 100, y, 200, 24, "Singleplayer"));
        buttonList.add(new BLButton(2, cx - 100, y + 30, 200, 24, "Multiplayer"));
        buttonList.add(new BLButton(3, cx - 100, y + 60, 97, 24, "Badlion Mods"));
        buttonList.add(new BLButton(4, cx + 3, y + 60, 97, 24, "Options"));
        buttonList.add(new BLButton(5, cx - 100, y + 90, 97, 24, "Forge Mods"));
        buttonList.add(new BLButton(6, cx + 3, y + 90, 97, 24, "Quit Game"));
    }

    @Override
    protected void actionPerformed(GuiButton b) throws IOException {
        switch (b.id) {
            case 1: mc.displayGuiScreen(new GuiSelectWorld(this)); break;
            case 2: mc.displayGuiScreen(new GuiMultiplayer(this)); break;
            case 3: mc.displayGuiScreen(new ModsScreen(this)); break;
            case 4: mc.displayGuiScreen(new GuiOptions(this, mc.gameSettings)); break;
            case 5: mc.displayGuiScreen(new GuiModList(this)); break;
            case 6: mc.shutdown(); break;
            default: break;
        }
    }

    @Override protected void keyTyped(char c, int key) throws IOException { /* no ESC on the main menu */ }

    @Override
    public void drawScreen(int mx, int my, float pt) {
        backdrop();
        Palette.logo(width / 2, Math.max(10, height / 2 - 90), 1.5f);
        super.drawScreen(mx, my, pt);
    }
}
