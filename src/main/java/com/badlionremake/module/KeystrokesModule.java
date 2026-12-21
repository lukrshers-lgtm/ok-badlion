package com.badlionremake.module;

import com.badlionremake.Palette;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Keyboard;

public class KeystrokesModule extends Module {
    private final Setting mouse, space, cps;

    public KeystrokesModule() {
        super("keystrokes", "Keystrokes", true, true, 4, 134);
        mouse = add(Setting.bool("mouse", "Mouse buttons", true));
        space = add(Setting.bool("space", "Space bar", true));
        cps = add(Setting.bool("cps", "CPS on mouse", true));
    }

    @Override public int width() { return 58; }
    @Override public int height() { return 38 + (mouse.b() ? 20 : 0) + (space.b() ? 16 : 0); }

    private static String label(KeyBinding k) {
        int c = k.getKeyCode();
        if (c > 0 && c < 256) { String n = Keyboard.getKeyName(c); return n == null ? "?" : n; }
        return "M" + (c + 101);
    }

    private void key(Minecraft mc, int x, int y, int w, int h, String t, boolean down) {
        if (down) Gui.drawRect(x, y, x + w, y + h, 0xB0FFFFFF);
        else if (bg.b()) Gui.drawRect(x, y, x + w, y + h, Palette.bg());
        int tx = x + (w - mc.fontRendererObj.getStringWidth(t)) / 2;
        mc.fontRendererObj.drawString(t, tx, y + (h - 8) / 2, down ? 0xFF000000 : textColor(), !down && shadow.b());
    }

    @Override
    public void draw(Minecraft mc) {
        GameSettings g = mc.gameSettings;
        boolean live = mc.thePlayer != null;
        key(mc, 20, 0, 18, 18, label(g.keyBindForward), live && g.keyBindForward.isKeyDown());
        key(mc, 0, 20, 18, 18, label(g.keyBindLeft), live && g.keyBindLeft.isKeyDown());
        key(mc, 20, 20, 18, 18, label(g.keyBindBack), live && g.keyBindBack.isKeyDown());
        key(mc, 40, 20, 18, 18, label(g.keyBindRight), live && g.keyBindRight.isKeyDown());
        int y = 40;
        if (mouse.b()) {
            key(mc, 0, y, 28, 18, cps.b() ? "L " + CpsTracker.left() : "LMB", live && g.keyBindAttack.isKeyDown());
            key(mc, 30, y, 28, 18, cps.b() ? "R " + CpsTracker.right() : "RMB", live && g.keyBindUseItem.isKeyDown());
            y += 20;
        }
        if (space.b()) key(mc, 0, y, 58, 14, "SPACE", live && g.keyBindJump.isKeyDown());
    }
}
