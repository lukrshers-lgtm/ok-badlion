package com.badlionremake.gui;

import com.badlionremake.Palette;
import com.badlionremake.module.Module;
import com.badlionremake.module.ModuleManager;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

import java.io.IOException;
import java.util.List;

public class ModsScreen extends BLScreen {
    private int page;

    public ModsScreen(GuiScreen parent) { super(parent); }

    private int perPage() { return Math.max(1, (height - 44 - 40) / 24) * 2; }

    @Override
    public void initGui() {
        buttonList.clear();
        List<Module> all = ModuleManager.all();
        int per = perPage(), pages = (all.size() + per - 1) / per;
        page = Math.max(0, Math.min(page, pages - 1));
        int left = width / 2 - 155;
        for (int n = 0; n < per && page * per + n < all.size(); n++) {
            int idx = page * per + n;
            Module m = all.get(idx);
            int x = left + (n % 2) * 160, y = 44 + (n / 2) * 24;
            BLButton t = new BLButton(100 + idx, x, y, 112, 20, m.name + ": " + (m.enabled ? "ON" : "OFF"));
            t.accent = m.enabled;
            buttonList.add(t);
            buttonList.add(new BLButton(200 + idx, x + 114, y, 36, 20, "Edit"));
        }
        int by = height - 32;
        buttonList.add(new BLButton(1, width / 2 - 155, by, 100, 20, "Edit HUD"));
        buttonList.add(new BLButton(2, width / 2 - 50, by, 100, 20, "Settings"));
        buttonList.add(new BLButton(3, width / 2 + 55, by, 100, 20, "Done"));
        if (pages > 1) {
            BLButton prev = new BLButton(4, width / 2 - 155, 20, 20, 18, "<");
            BLButton next = new BLButton(5, width / 2 + 135, 20, 20, 18, ">");
            prev.enabled = page > 0; next.enabled = page < pages - 1;
            buttonList.add(prev); buttonList.add(next);
        }
    }

    @Override
    protected void actionPerformed(GuiButton b) throws IOException {
        List<Module> all = ModuleManager.all();
        if (b.id >= 100 && b.id < 200) { Module m = all.get(b.id - 100); m.setEnabled(!m.enabled); initGui(); }
        else if (b.id >= 200 && b.id < 300) mc.displayGuiScreen(new ModuleSettingsScreen(this, all.get(b.id - 200)));
        else if (b.id == 1) mc.displayGuiScreen(new HudEditorScreen(this));
        else if (b.id == 2) mc.displayGuiScreen(new GlobalSettingsScreen(this));
        else if (b.id == 3) close();
        else if (b.id == 4) { page--; initGui(); }
        else if (b.id == 5) { page++; initGui(); }
    }

    @Override
    public void drawScreen(int mx, int my, float pt) {
        backdrop();
        Palette.logo(width / 2, 6, 0.55f);
        drawCenteredString(fontRendererObj, "Mods", width / 2, 28, Palette.MUTED);
        super.drawScreen(mx, my, pt);
    }
}
