package com.badlionremake.gui;

import com.badlionremake.Config;
import com.badlionremake.Palette;
import com.badlionremake.module.Module;
import com.badlionremake.module.ModuleManager;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;

import java.io.IOException;

public class GlobalSettingsScreen extends BLScreen {
    public GlobalSettingsScreen(GuiScreen parent) { super(parent); }

    private static String onOff(String n, boolean v) { return n + ": " + (v ? "ON" : "OFF"); }

    @Override
    public void initGui() {
        buttonList.clear();
        int cx = width / 2, y = 44;
        buttonList.add(new BLButton(1, cx - 100, y, 200, 20, onOff("Custom main menu", Config.mainMenu)));
        buttonList.add(new BLButton(2, cx - 100, y + 24, 200, 20, onOff("Custom pause menu", Config.pauseMenu)));
        buttonList.add(new BLButton(3, cx - 100, y + 48, 200, 20, onOff("Custom loading screen", Config.loading)));
        buttonList.add(new BLButton(4, cx - 100, y + 72, 200, 20, "HUD background opacity: " + Config.bgAlpha + "%"));
        buttonList.add(new BLButton(5, cx - 100, y + 96, 200, 20, "Reset all HUD positions"));
        buttonList.add(new BLButton(6, cx - 100, y + 120, 200, 20, "Minecraft options..."));
        buttonList.add(new BLButton(7, cx - 100, height - 32, 200, 20, "Done"));
    }

    @Override
    protected void actionPerformed(GuiButton b) throws IOException {
        switch (b.id) {
            case 1: Config.mainMenu = !Config.mainMenu; break;
            case 2: Config.pauseMenu = !Config.pauseMenu; break;
            case 3: Config.loading = !Config.loading; break;
            case 4: Config.bgAlpha = (Config.bgAlpha + 10) > 100 ? 0 : Config.bgAlpha + 10; break;
            case 5: for (Module m : ModuleManager.all()) if (m.hud) m.resetPosition(); break;
            case 6: mc.displayGuiScreen(new GuiOptions(this, mc.gameSettings)); return;
            case 7: close(); return;
            default: break;
        }
        initGui();
    }

    @Override
    public void drawScreen(int mx, int my, float pt) {
        backdrop();
        Palette.logo(width / 2, 6, 0.55f);
        drawCenteredString(fontRendererObj, "Settings", width / 2, 28, Palette.MUTED);
        super.drawScreen(mx, my, pt);
    }
}
