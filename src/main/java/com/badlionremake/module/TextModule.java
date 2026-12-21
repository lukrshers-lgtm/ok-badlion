package com.badlionremake.module;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;

/** Text HUD module. compute() runs once per tick; draw() only prints the cached lines. */
public abstract class TextModule extends Module {
    private final String sample;
    private final String[] sampleLines;
    protected String text = "";
    private String[] lines = new String[]{""};
    private int cachedW = -1;
    private boolean lastEditing;

    protected TextModule(String id, String name, boolean enabled, int x, int y, String sample) {
        super(id, name, true, enabled, x, y);
        this.sample = sample;
        this.sampleLines = sample.split("\n");
        setText(sample);
    }

    protected abstract String compute(Minecraft mc);

    protected void setText(String t) {
        if (t == null) t = "";
        if (t.equals(text) && lines != null) return;
        text = t;
        lines = t.isEmpty() ? new String[]{""} : t.split("\n");
        cachedW = -1;
    }

    @Override
    public void tick(Minecraft mc) {
        if (!enabled || mc.thePlayer == null || mc.theWorld == null) return;
        setText(compute(mc));
    }

    private String[] shown() { return (text.isEmpty() && editing) ? sampleLines : lines; }

    @Override
    public int width() {
        FontRenderer fr = Minecraft.getMinecraft().fontRendererObj;
        if (fr == null) return 60;
        if (cachedW < 0 || lastEditing != editing) {
            int w = 0;
            for (String s : shown()) w = Math.max(w, fr.getStringWidth(s));
            cachedW = w + 8;
            lastEditing = editing;
        }
        return cachedW;
    }

    @Override
    public int height() { return shown().length * 10 + 6; }

    @Override
    public void draw(Minecraft mc) {
        String[] l = shown();
        if (l.length == 1 && l[0].isEmpty()) return;
        box(width(), height());
        for (int i = 0; i < l.length; i++)
            mc.fontRendererObj.drawString(l[i], 4, 4 + i * 10, textColor(), shadow.b());
    }
}
