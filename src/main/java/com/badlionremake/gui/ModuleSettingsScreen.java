package com.badlionremake.gui;

import com.badlionremake.Palette;
import com.badlionremake.module.Module;
import com.badlionremake.module.Setting;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

import java.io.IOException;
import java.util.List;

public class ModuleSettingsScreen extends BLScreen {
    private final Module m;

    public ModuleSettingsScreen(GuiScreen parent, Module m) { super(parent); this.m = m; }

    @Override
    public void initGui() {
        buttonList.clear();
        BLButton en = new BLButton(0, width / 2 - 100, 44, 200, 20, "Enabled: " + (m.enabled ? "ON" : "OFF"));
        en.accent = m.enabled;
        buttonList.add(en);
        List<Setting> ss = m.settings;
        int left = width / 2 - 155;
        for (int i = 0; i < ss.size(); i++) {
            int x = left + (i % 2) * 160, y = 72 + (i / 2) * 24;
            buttonList.add(new BLButton(100 + i, x, y, 20, 20, "-"));
            buttonList.add(new BLButton(200 + i, x + 22, y, 106, 20, ss.get(i).display()));
            buttonList.add(new BLButton(300 + i, x + 130, y, 20, 20, "+"));
        }
        int by = height - 32;
        buttonList.add(new BLButton(1, width / 2 - 105, by, 100, 20, "Reset"));
        buttonList.add(new BLButton(2, width / 2 + 5, by, 100, 20, "Done"));
    }

    @Override
    protected void actionPerformed(GuiButton b) throws IOException {
        List<Setting> ss = m.settings;
        if (b.id == 0) m.setEnabled(!m.enabled);
        else if (b.id == 2) { close(); return; }
        else if (b.id == 1) { for (Setting s : ss) s.reset(); if (m.hud) m.resetPosition(); }
        else if (b.id >= 100 && b.id < 200) ss.get(b.id - 100).prev();
        else if (b.id >= 200 && b.id < 300) ss.get(b.id - 200).next();
        else if (b.id >= 300 && b.id < 400) ss.get(b.id - 300).next();
        initGui();
    }

    @Override
    public void drawScreen(int mx, int my, float pt) {
        backdrop();
        Palette.logo(width / 2, 6, 0.55f);
        drawCenteredString(fontRendererObj, m.name + " settings", width / 2, 28, Palette.MUTED);
        super.drawScreen(mx, my, pt);
    }
}
