package com.badlionremake.event;

import com.badlionremake.BadlionRemake;
import com.badlionremake.gui.ModsScreen;
import com.badlionremake.module.CpsTracker;
import com.badlionremake.module.Module;
import com.badlionremake.module.ModuleManager;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class TickHandlers {
    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent e) {
        Minecraft mc = Minecraft.getMinecraft();
        if (e.phase == TickEvent.Phase.START) {
            for (Module m : ModuleManager.all()) m.tickStart(mc);
            return;
        }
        while (BadlionRemake.OPEN_MENU.isPressed()) {
            if (mc.currentScreen == null) mc.displayGuiScreen(new ModsScreen(null));
        }
        while (BadlionRemake.TOGGLE_SPRINT.isPressed()) ModuleManager.SPRINT.setEnabled(!ModuleManager.SPRINT.enabled);
        CpsTracker.prune();
        for (Module m : ModuleManager.all()) m.tick(mc);
    }

    @SubscribeEvent
    public void onRenderTick(TickEvent.RenderTickEvent e) {
        if (e.phase == TickEvent.Phase.START) ModuleManager.FREELOOK.renderStart(Minecraft.getMinecraft());
    }
}
