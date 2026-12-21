package com.badlionremake.module;

import net.minecraft.client.Minecraft;

public class CoordsModule extends TextModule {
    private final Setting dec;
    public CoordsModule() {
        super("coords", "Coordinates", true, 4, 58, "X: 100.5\nY: 64.0\nZ: -230.2");
        dec = add(Setting.integer("decimals", "Decimals", 1, 0, 2, 1));
    }
    private String fmt(double v) {
        int d = dec.value;
        if (d == 0) return Integer.toString((int) Math.floor(v));
        double p = d == 1 ? 10.0 : 100.0;
        return Double.toString(Math.floor(v * p) / p);
    }
    @Override protected String compute(Minecraft mc) {
        return "X: " + fmt(mc.thePlayer.posX) + "\nY: " + fmt(mc.thePlayer.posY) + "\nZ: " + fmt(mc.thePlayer.posZ);
    }
}
