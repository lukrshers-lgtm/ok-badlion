package com.badlionremake.module;

import net.minecraft.client.Minecraft;

public class FpsModule extends TextModule {
    public FpsModule() { super("fps", "FPS Counter", true, 4, 4, "FPS: 120"); }
    @Override protected String compute(Minecraft mc) { return "FPS: " + Minecraft.getDebugFPS(); }
}
