package com.badlionremake.module;

import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetworkPlayerInfo;

public class PingModule extends TextModule {
    public PingModule() { super("ping", "Ping Display", false, 4, 40, "Ping: 45 ms"); }
    @Override protected String compute(Minecraft mc) {
        NetworkPlayerInfo i = mc.getNetHandler() == null ? null : mc.getNetHandler().getPlayerInfo(mc.thePlayer.getUniqueID());
        return "Ping: " + (i == null ? 0 : i.getResponseTime()) + " ms";
    }
}
