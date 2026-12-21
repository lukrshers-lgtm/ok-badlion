package com.badlionremake.gui;

import com.badlionremake.Palette;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiShareToLan;
import net.minecraft.client.multiplayer.WorldClient;

import java.io.IOException;

public class BadlionPauseMenu extends BLScreen {
    public BadlionPauseMenu() { super(null); }

    @Override
    public void initGui() {
        buttonList.clear();
        int cx = width / 2, y = Math.max(height / 2 - 40, 60);
        buttonList.add(new BLButton(1, cx - 100, y, 200, 24, "Back to Game"));
        buttonList.add(new BLButton(2, cx - 100, y + 30, 97, 24, "Mods"));
        buttonList.add(new BLButton(3, cx + 3, y + 30, 97, 24, "Edit HUD"));
        buttonList.add(new BLButton(4, cx - 100, y + 60, 97, 24, "Options"));
        buttonList.add(new BLButton(5, cx + 3, y + 60, 97, 24, "Settings"));
        BLButton lan = new BLButton(6, cx - 100, y + 90, 200, 24, "Open to LAN");
        lan.enabled = mc.isSingleplayer() && mc.getIntegratedServer() != null && !mc.getIntegratedServer().getPublic();
        buttonList.add(lan);
        buttonList.add(new BLButton(7, cx - 100, y + 120, 200, 24, mc.isIntegratedServerRunning() ? "Save and Quit to Title" : "Disconnect"));
    }

    @Override
    protected void actionPerformed(GuiButton b) throws IOException {
        switch (b.id) {
            case 1: mc.displayGuiScreen(null); break;
            case 2: mc.displayGuiScreen(new ModsScreen(this)); break;
            case 3: mc.displayGuiScreen(new HudEditorScreen(this)); break;
            case 4: mc.displayGuiScreen(new GuiOptions(this, mc.gameSettings)); break;
            case 5: mc.displayGuiScreen(new GlobalSettingsScreen(this)); break;
            case 6: mc.displayGuiScreen(new GuiShareToLan(this)); break;
            case 7: {
                boolean local = mc.isIntegratedServerRunning();
                b.enabled = false;
                mc.theWorld.sendQuittingDisconnectingPacket();
                mc.loadWorld((WorldClient) null);
                if (local) mc.displayGuiScreen(new GuiMainMenu());
                else mc.displayGuiScreen(new GuiMultiplayer(new GuiMainMenu()));
                break;
            }
            default: break;
        }
    }

    @Override protected void close() { mc.displayGuiScreen(null); }

    @Override
    public void drawScreen(int mx, int my, float pt) {
        drawRect(0, 0, width, height, 0xD00A0F16);
        drawRect(0, 0, width, 2, Palette.BLUE);
        drawRect(0, height - 18, width, height, 0xB00A0F16);
        drawCenteredString(fontRendererObj, "Game Menu", width / 2, Math.max(height / 2 - 40, 60) - 14, Palette.MUTED);
        Palette.logo(width / 2, Math.max(8, Math.max(height / 2 - 40, 60) - 56), 1.0f);
        super.drawScreen(mx, my, pt);
    }
}
