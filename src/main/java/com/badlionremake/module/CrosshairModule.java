package com.badlionremake.module;

import com.badlionremake.Palette;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;

/** Replaces the vanilla crosshair with rectangles (no textures, no shaders). */
public class CrosshairModule extends Module {
    private final Setting style, size, thick, gap, col, outline;

    public CrosshairModule() {
        super("crosshair", "Custom Crosshair", false, false, 0, 0);
        style = add(Setting.choice("style", "Style", 0, new String[]{"Cross", "Dot", "Square"}));
        size = add(Setting.integer("size", "Size", 5, 2, 15, 1));
        thick = add(Setting.integer("thickness", "Thickness", 1, 1, 4, 1));
        gap = add(Setting.integer("gap", "Gap", 2, 0, 8, 1));
        col = add(Setting.choice("color", "Color", 1, Palette.COLOR_NAMES));
        outline = add(Setting.bool("outline", "Outline", true));
    }

    public void draw(ScaledResolution sr) {
        int cx = sr.getScaledWidth() / 2, cy = sr.getScaledHeight() / 2;
        int s = size.value, t = thick.value, g = gap.value, a = t / 2, b = t - a;
        int[][] r;
        switch (style.value) {
            case 1: {
                int d = Math.max(1, s / 3);
                r = new int[][]{{cx - d, cy - d, cx + d, cy + d}};
                break;
            }
            case 2:
                r = new int[][]{
                        {cx - s, cy - s, cx + s, cy - s + t}, {cx - s, cy + s - t, cx + s, cy + s},
                        {cx - s, cy - s, cx - s + t, cy + s}, {cx + s - t, cy - s, cx + s, cy + s}};
                break;
            default:
                r = new int[][]{
                        {cx - g - s, cy - a, cx - g, cy + b}, {cx + g, cy - a, cx + g + s, cy + b},
                        {cx - a, cy - g - s, cx + b, cy - g}, {cx - a, cy + g, cx + b, cy + g + s}};
        }
        if (outline.b()) for (int[] q : r) Gui.drawRect(q[0] - 1, q[1] - 1, q[2] + 1, q[3] + 1, 0xFF000000);
        int c = Palette.COLORS[col.value];
        for (int[] q : r) Gui.drawRect(q[0], q[1], q[2], q[3], c);
    }
}
