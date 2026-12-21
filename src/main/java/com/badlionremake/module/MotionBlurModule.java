package com.badlionremake.module;

import com.badlionremake.BadlionRemake;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

/**
 * Experimental. Uses vanilla's own "phosphor" post-processing program (GLSL) with three strengths.
 * Needs working GLSL post-processing; on a renderer that cannot do it the module disables itself.
 */
public class MotionBlurModule extends Module {
    private final Setting strength;
    private int applied = -1, fails;

    public MotionBlurModule() {
        super("motionblur", "Motion Blur (experimental)", false, false, 0, 0);
        strength = add(Setting.choice("strength", "Strength", 1, new String[]{"Low", "Medium", "High"}));
    }

    @Override
    public void tick(Minecraft mc) {
        if (mc.thePlayer == null || mc.theWorld == null) { applied = -1; return; }
        int want = enabled ? strength.value : -1;
        if (want < 0) {
            if (applied >= 0) { mc.entityRenderer.stopUseShader(); applied = -1; }
            fails = 0;
            return;
        }
        if (want == applied && mc.entityRenderer.isShaderActive()) return;
        try {
            mc.entityRenderer.loadShader(new ResourceLocation(BadlionRemake.MODID, "shaders/post/motionblur_" + want + ".json"));
            if (mc.entityRenderer.isShaderActive()) { applied = want; fails = 0; }
            else if (++fails >= 3) giveUp("shader did not load");
        } catch (Throwable t) {
            giveUp(t.toString());
        }
    }

    private void giveUp(String why) {
        BadlionRemake.LOG.warn("Motion blur disabled: " + why);
        enabled = false;
        applied = -1;
        fails = 0;
    }
}
