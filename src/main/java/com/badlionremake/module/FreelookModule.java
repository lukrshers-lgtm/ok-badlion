package com.badlionremake.module;

import com.badlionremake.BadlionRemake;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.MathHelper;

/**
 * Freelook: while active, mouse movement is diverted from the player to the camera.
 * The player's real rotation is restored before every tick and frame, so the server never sees it change.
 * The camera angles are applied through EntityViewRenderEvent.CameraSetup (see ClientHandlers).
 */
public class FreelookModule extends Module {
    private final Setting mode, persp;
    public boolean active;
    public float camYaw, camPitch;
    private float savedYaw, savedPitch;
    private int prevPersp;
    private boolean toggled;

    public FreelookModule() {
        super("freelook", "Freelook", false, true, 0, 0);
        mode = add(Setting.choice("mode", "Mode", 0, new String[]{"Hold", "Toggle"}));
        persp = add(Setting.choice("persp", "Camera", 1, new String[]{"First person", "Third person"}));
    }

    @Override
    public void tickStart(Minecraft mc) {
        boolean want = false;
        if (enabled && mc.thePlayer != null && mc.currentScreen == null) {
            if (mode.value == 0) want = BadlionRemake.FREELOOK.isKeyDown();
            else { while (BadlionRemake.FREELOOK.isPressed()) toggled = !toggled; want = toggled; }
        } else toggled = false;
        if (want && !active) begin(mc);
        else if (!want && active) end(mc);
        absorb(mc);
    }

    public void renderStart(Minecraft mc) { absorb(mc); }

    private void begin(Minecraft mc) {
        EntityPlayerSP p = mc.thePlayer;
        savedYaw = camYaw = p.rotationYaw;
        savedPitch = camPitch = p.rotationPitch;
        prevPersp = mc.gameSettings.thirdPersonView;
        if (persp.value == 1) mc.gameSettings.thirdPersonView = 1;
        active = true;
    }

    private void end(Minecraft mc) {
        active = false;
        mc.gameSettings.thirdPersonView = prevPersp;
    }

    private void absorb(Minecraft mc) {
        if (!active) return;
        EntityPlayerSP p = mc.thePlayer;
        if (p == null) { active = false; return; }
        camYaw += p.rotationYaw - savedYaw;
        camPitch = MathHelper.clamp_float(camPitch + (p.rotationPitch - savedPitch), -90f, 90f);
        p.rotationYaw = p.prevRotationYaw = savedYaw;
        p.rotationPitch = p.prevRotationPitch = savedPitch;
    }
}
