package com.badlionremake.event;

import com.badlionremake.Config;
import com.badlionremake.gui.BadlionLoading;
import com.badlionremake.gui.BadlionMainMenu;
import com.badlionremake.gui.BadlionPauseMenu;
import com.badlionremake.gui.HudEditorScreen;
import com.badlionremake.module.CpsTracker;
import com.badlionremake.module.CrosshairModule;
import com.badlionremake.module.FreelookModule;
import com.badlionremake.module.Module;
import com.badlionremake.module.ModuleManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiDownloadTerrain;
import net.minecraft.client.gui.GuiIngameMenu;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.client.event.EntityViewRenderEvent;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraftforge.client.event.MouseEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class ClientHandlers {
    private final Minecraft mc = Minecraft.getMinecraft();

    @SubscribeEvent
    public void onGuiOpen(GuiOpenEvent e) {
        GuiScreen g = e.gui;
        if (g == null) return;
        if (g instanceof GuiMainMenu && Config.mainMenu) e.gui = new BadlionMainMenu();
        else if (g instanceof GuiIngameMenu && Config.pauseMenu && mc.theWorld != null) e.gui = new BadlionPauseMenu();
        else if (g instanceof GuiDownloadTerrain && !(g instanceof BadlionLoading) && Config.loading && mc.getNetHandler() != null)
            e.gui = new BadlionLoading(mc.getNetHandler());
    }

    @SubscribeEvent
    public void onOverlayPre(RenderGameOverlayEvent.Pre e) {
        if (e.type != RenderGameOverlayEvent.ElementType.CROSSHAIRS) return;
        CrosshairModule c = ModuleManager.CROSSHAIR;
        if (!c.enabled || mc.gameSettings.thirdPersonView != 0 || mc.gameSettings.showDebugInfo) return;
        e.setCanceled(true);
        c.draw(e.resolution);
    }

    @SubscribeEvent
    public void onOverlayPost(RenderGameOverlayEvent.Post e) {
        if (e.type != RenderGameOverlayEvent.ElementType.ALL) return;
        if (mc.gameSettings.showDebugInfo || mc.currentScreen instanceof HudEditorScreen) return;
        int w = e.resolution.getScaledWidth(), h = e.resolution.getScaledHeight();
        for (Module m : ModuleManager.all()) if (m.hud && m.enabled) m.render(mc, w, h);
    }

    @SubscribeEvent
    public void onMouse(MouseEvent e) {
        if (e.buttonstate) CpsTracker.click(e.button);
    }

    @SubscribeEvent
    public void onCamera(EntityViewRenderEvent.CameraSetup e) {
        FreelookModule f = ModuleManager.FREELOOK;
        if (f.active) { e.yaw = f.camYaw + 180f; e.pitch = f.camPitch; }
    }
}
