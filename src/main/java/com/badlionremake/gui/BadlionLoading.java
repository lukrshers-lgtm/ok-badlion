package com.badlionremake.gui;

import com.badlionremake.Palette;
import net.minecraft.client.gui.GuiDownloadTerrain;
import net.minecraft.client.network.NetHandlerPlayClient;

/** "Loading terrain" screen. Keeps vanilla's keep-alive logic by extending the vanilla class. */
public class BadlionLoading extends GuiDownloadTerrain {
    public BadlionLoading(NetHandlerPlayClient handler) { super(handler); }

    @Override protected void keyTyped(char c, int key) { /* not closable */ }

    @Override
    public void drawScreen(int mx, int my, float pt) {
        drawGradientRect(0, 0, width, height, Palette.BG_TOP, Palette.BG_BOTTOM);
        drawRect(0, 0, width, 2, Palette.BLUE);
        Palette.logo(width / 2, height / 2 - 50, 1.5f);
        drawCenteredString(fontRendererObj, "Loading terrain...", width / 2, height / 2 + 4, Palette.MUTED);
        int bw = 160, bx = width / 2 - bw / 2, by = height / 2 + 20;
        drawRect(bx, by, bx + bw, by + 3, Palette.LINE);
        int seg = 40, pos = (int) ((System.currentTimeMillis() / 8L) % (bw + seg)) - seg;
        int l = Math.max(0, pos), r = Math.min(bw, pos + seg);
        if (r > l) drawRect(bx + l, by, bx + r, by + 3, Palette.BLUE);
    }
}
