package com.badlionremake;

import com.badlionremake.event.ClientHandlers;
import com.badlionremake.event.TickHandlers;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;

@Mod(modid = BadlionRemake.MODID, name = "Badlion Client Remake", version = "1.0.0",
        clientSideOnly = true, acceptedMinecraftVersions = "[1.8.9]")
public class BadlionRemake {
    public static final String MODID = "badlionremake";
    public static final Logger LOG = LogManager.getLogger("BadlionRemake");
    private static final String CAT = "Badlion Client Remake";

    public static final KeyBinding OPEN_MENU = new KeyBinding("Open mods menu", Keyboard.KEY_RSHIFT, CAT);
    public static final KeyBinding FREELOOK = new KeyBinding("Freelook", Keyboard.KEY_V, CAT);
    public static final KeyBinding TOGGLE_SPRINT = new KeyBinding("Toggle Sprint on/off", Keyboard.KEY_NONE, CAT);

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent e) {
        Config.init(e.getModConfigurationDirectory());
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent e) {
        ClientRegistry.registerKeyBinding(OPEN_MENU);
        ClientRegistry.registerKeyBinding(FREELOOK);
        ClientRegistry.registerKeyBinding(TOGGLE_SPRINT);
        MinecraftForge.EVENT_BUS.register(new ClientHandlers());
        FMLCommonHandler.instance().bus().register(new TickHandlers());
    }
}
