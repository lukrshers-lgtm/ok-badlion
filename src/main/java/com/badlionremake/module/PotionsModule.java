package com.badlionremake.module;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;

import java.util.Collection;

public class PotionsModule extends TextModule {
    private final Setting dur;
    public PotionsModule() {
        super("potions", "Potion Effects", true, 90, 4, "Speed 2  1:30\nStrength  0:45");
        dur = add(Setting.bool("duration", "Show duration", true));
    }
    @Override protected String compute(Minecraft mc) {
        Collection<PotionEffect> fx = mc.thePlayer.getActivePotionEffects();
        if (fx.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        int n = 0;
        for (PotionEffect e : fx) {
            if (n++ >= 8) break;
            if (n > 1) sb.append('\n');
            sb.append(I18n.format(e.getEffectName()));
            if (e.getAmplifier() > 0) sb.append(' ').append(e.getAmplifier() + 1);
            if (dur.b()) sb.append("  ").append(Potion.getDurationString(e));
        }
        return sb.toString();
    }
}
