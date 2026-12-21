package com.badlionremake.gui;

import com.badlionremake.Palette;
import com.badlionremake.module.Module;
import com.badlionremake.module.ModuleManager;
import net.minecraft.client.gui.GuiScreen;

import java.io.IOException;
import java.util.List;

/** Drag modules with the mouse/finger. Right click (long press) opens that module's settings. */
public class HudEditorScreen extends BLScreen {
    private Module drag;
    private int ox, oy;

    public HudEditorScreen(GuiScreen parent) { super(parent); }

    @Override public void initGui() { Module.editing = true; }

    @Override public void onGuiClosed() { Module.editing = false; super.onGuiClosed(); }

    private Module at(int mx, int my) {
        List<Module> all = ModuleManager.all();
        for (int i = all.size() - 1; i >= 0; i--) {
            Module m = all.get(i);
            if (m.hud && m.enabled && mx >= m.x && my >= m.y && mx < m.x + m.scaledW() && my < m.y + m.scaledH()) return m;
        }
        return null;
    }

    @Override
    protected void mouseClicked(int mx, int my, int btn) throws IOException {
        Module m = at(mx, my);
        if (m == null) return;
        if (btn == 1) mc.displayGuiScreen(new ModuleSettingsScreen(this, m));
        else if (btn == 0) { drag = m; ox = mx - m.x; oy = my - m.y; }
    }

    @Override
    protected void mouseClickMove(int mx, int my, int btn, long t) {
        if (drag == null) return;
        drag.x = Math.max(0, Math.min(mx - ox, width - drag.scaledW()));
        drag.y = Math.max(0, Math.min(my - oy, height - drag.scaledH()));
    }

    @Override protected void mouseReleased(int mx, int my, int state) { drag = null; }

    @Override
    public void drawScreen(int mx, int my, float pt) {
        if (mc.theWorld == null) drawGradientRect(0, 0, width, height, Palette.BG_TOP, Palette.BG_BOTTOM);
        else drawRect(0, 0, width, height, 0x88000000);
        Module hover = at(mx, my);
        for (Module m : ModuleManager.all()) {
            if (!m.hud || !m.enabled) continue;
            m.render(mc, width, height);
            int c = (m == drag || m == hover) ? Palette.BLUE : Palette.LINE;
            int x2 = m.x + m.scaledW(), y2 = m.y + m.scaledH();
            drawRect(m.x - 1, m.y - 1, x2 + 1, m.y, c);
            drawRect(m.x - 1, y2, x2 + 1, y2 + 1, c);
            drawRect(m.x - 1, m.y, m.x, y2, c);
            drawRect(x2, m.y, x2 + 1, y2, c);
        }
        drawCenteredString(fontRendererObj, "Drag to move  |  Right click: module settings  |  ESC: back",
                width / 2, height / 2 - 4, Palette.MUTED);
    }
}
