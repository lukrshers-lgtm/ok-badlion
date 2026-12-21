package com.badlionremake.module;

import net.minecraft.client.Minecraft;

public class CpsModule extends TextModule {
    private final Setting right;
    public CpsModule() {
        super("cps", "CPS Counter", true, 4, 22, "CPS: 8");
        right = add(Setting.bool("right", "Show right click", false));
    }
    @Override protected String compute(Minecraft mc) {
        return right.b() ? "CPS: " + CpsTracker.left() + " | " + CpsTracker.right() : "CPS: " + CpsTracker.left();
    }
}
