package com.badlionremake.module;

import net.minecraft.client.Minecraft;
import net.minecraft.util.MathHelper;

public class DirectionModule extends TextModule {
    private static final String[] N = {"S", "SW", "W", "NW", "N", "NE", "E", "SE"};
    private final Setting deg;
    public DirectionModule() {
        super("direction", "Direction HUD", false, 4, 96, "Facing: NE (-135)");
        deg = add(Setting.bool("degrees", "Show degrees", true));
    }
    @Override protected String compute(Minecraft mc) {
        float yaw = MathHelper.wrapAngleTo180_float(mc.thePlayer.rotationYaw);
        float pos = ((yaw % 360f) + 360f) % 360f;
        int idx = ((int) ((pos + 22.5f) / 45f)) & 7;
        return "Facing: " + N[idx] + (deg.b() ? " (" + (int) yaw + ")" : "");
    }
}
