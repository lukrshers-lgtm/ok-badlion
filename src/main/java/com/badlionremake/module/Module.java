package com.badlionremake.module;

import com.badlionremake.Palette;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;

import java.util.ArrayList;
import java.util.List;

public abstract class Module {
    /** True while the HUD editor is open (lets empty modules show a sample so they can be dragged). */
    public static boolean editing = false;

    public final String id, name;
    public final boolean hud;
    public boolean enabled;
    public int x, y;
    public final int defX, defY;
    public final List<Setting> settings = new ArrayList<Setting>();
    protected Setting scale, color, bg, shadow;

    protected Module(String id, String name, boolean hud, boolean enabled, int x, int y) {
        this.id = id; this.name = name; this.hud = hud; this.enabled = enabled;
        this.x = x; this.y = y; this.defX = x; this.defY = y;
        if (hud) {
            scale = add(Setting.integer("scale", "Scale %", 100, 50, 200, 10));
            color = add(Setting.choice("color", "Color", 0, Palette.COLOR_NAMES));
            bg = add(Setting.bool("bg", "Background", true));
            shadow = add(Setting.bool("shadow", "Text shadow", true));
        }
    }

    protected Setting add(Setting s) { settings.add(s); return s; }

    /** Called at the START of every client tick (before vanilla input handling). */
    public void tickStart(Minecraft mc) {}

    /** Called at the END of every client tick (20/s). Heavy work belongs here, never in draw(). */
    public void tick(Minecraft mc) {}

    /** Draw at local origin (0,0). Must only use cached data. */
    public void draw(Minecraft mc) {}

    public int width() { return 0; }
    public int height() { return 0; }

    public void setEnabled(boolean e) { enabled = e; }

    public int scaledW() { return Math.max(1, (int) (width() * scale.value / 100f)); }
    public int scaledH() { return Math.max(1, (int) (height() * scale.value / 100f)); }

    protected int textColor() { return Palette.COLORS[color.value]; }

    protected void box(int w, int h) { if (bg.b()) Gui.drawRect(0, 0, w, h, Palette.bg()); }

    public void resetPosition() { x = defX; y = defY; }

    public void render(Minecraft mc, int sw, int sh) {
        x = Math.max(0, Math.min(x, sw - scaledW()));
        y = Math.max(0, Math.min(y, sh - scaledH()));
        float s = scale.value / 100f;
        GlStateManager.pushMatrix();
        GlStateManager.translate((float) x, (float) y, 0f);
        GlStateManager.scale(s, s, 1f);
        draw(mc);
        GlStateManager.popMatrix();
        GlStateManager.enableBlend();
        GlStateManager.color(1f, 1f, 1f, 1f);
    }
}
