package com.badlionremake.module;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Keyboard;

/** Holds the vanilla sprint key down while enabled; vanilla still applies its own rules (hunger, sneaking...). */
public class SprintModule extends TextModule {
    private boolean held;

    public SprintModule() { super("sprint", "Toggle Sprint", false, 4, 114, "[Sprinting (Toggled)]"); }

    @Override
    public void tickStart(Minecraft mc) {
        int code = mc.gameSettings.keyBindSprint.getKeyCode();
        if (enabled && mc.thePlayer != null && mc.currentScreen == null) {
            KeyBinding.setKeyBindState(code, true);
            held = true;
        } else if (held) {
            KeyBinding.setKeyBindState(code, code > 0 && Keyboard.isKeyDown(code));
            held = false;
        }
    }

    @Override protected String compute(Minecraft mc) {
        return mc.thePlayer.isSprinting() ? "[Sprinting (Toggled)]" : "[Sprint: Toggled]";
    }
}
