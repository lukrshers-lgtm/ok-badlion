package com.badlionremake;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.util.ResourceLocation;

/** Colours and tiny drawing helpers shared by every screen. Only fixed-function drawing (GL4ES safe). */
public final class Palette {
    public static final int BLUE = 0xFF2F9BFF, BLUE_DARK = 0xFF1B5FA8, BG_TOP = 0xFF0B121B, BG_BOTTOM = 0xFF1A2A40;
    public static final int BTN = 0xFF1B2532, BTN_HOVER = 0xFF263649, BTN_OFF = 0xFF131A23, LINE = 0xFF2B3747;
    public static final int MUTED = 0xFF8A9BB0, WHITE = 0xFFFFFFFF;
    public static final String[] COLOR_NAMES = {"White", "Blue", "Red", "Green", "Yellow", "Orange", "Purple", "Cyan"};
    public static final int[] COLORS = {0xFFFFFFFF, 0xFF2F9BFF, 0xFFFF5555, 0xFF55FF55, 0xFFFFFF55, 0xFFFFAA33, 0xFFB070FF, 0xFF55FFFF};

    private static final ResourceLocation BADLION_LOGO = new ResourceLocation("badlionremake", "textures/gui/badlion-logo");
    private static final String BADLION_LOGO_URL = "https://assets.badlion.net/site/assets/badlion-logo.png";

    private Palette() {}

    public static int bg() {
        int a = Config.bgAlpha * 255 / 100;
        return (a << 24) | 0x0A0F16;
    }

    /** Draws the official Badlion lion-and-diamond mark beside the remake wordmark. */
    public static void logo(int cx, int y, float s) {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.getTextureManager().getTexture(BADLION_LOGO) == null) {
            mc.getTextureManager().loadTexture(BADLION_LOGO,
                    new ThreadDownloadImageData(null, BADLION_LOGO_URL, null, null));
        }

        int tw = mc.fontRendererObj.getStringWidth("BADLION") * 2;
        float total = 40 + tw;
        GlStateManager.pushMatrix();
        GlStateManager.translate(cx - total * s / 2f, y, 0f);
        GlStateManager.scale(s, s, 1f);

        mc.getTextureManager().bindTexture(BADLION_LOGO);
        Gui.drawModalRectWithCustomSizedTexture(0, 0, 0f, 0f, 32, 32, 876f, 876f);

        GlStateManager.pushMatrix();
        GlStateManager.translate(40f, 3f, 0f);
        GlStateManager.scale(2f, 2f, 1f);
        mc.fontRendererObj.drawString("BADLION", 0, 0, WHITE, true);
        GlStateManager.popMatrix();
        mc.fontRendererObj.drawString("CLIENT REMAKE", 41, 23, BLUE, false);
        GlStateManager.popMatrix();
    }
}
