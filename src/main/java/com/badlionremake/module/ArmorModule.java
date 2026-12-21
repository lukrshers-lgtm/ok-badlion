package com.badlionremake.module;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.item.ItemStack;

public class ArmorModule extends Module {
    private final Setting dur, held;
    private final ItemStack[] items = new ItemStack[5]; // 0 = held item, 1..4 = helmet..boots

    public ArmorModule() {
        super("armor", "Armor Status", true, true, 90, 40);
        dur = add(Setting.bool("durability", "Durability", true));
        held = add(Setting.bool("held", "Held item", true));
    }

    @Override public int width() { return dur.b() ? 58 : 20; }
    @Override public int height() { return (held.b() ? 5 : 4) * 18; }

    @Override
    public void tick(Minecraft mc) {
        if (!enabled) return;
        if (mc.thePlayer == null) { for (int i = 0; i < 5; i++) items[i] = null; return; }
        items[0] = mc.thePlayer.getHeldItem();
        for (int i = 0; i < 4; i++) items[1 + i] = mc.thePlayer.inventory.armorInventory[3 - i];
    }

    @Override
    public void draw(Minecraft mc) {
        box(width(), height());
        int start = held.b() ? 0 : 1;
        RenderHelper.enableGUIStandardItemLighting();
        int y = 1;
        for (int i = start; i < 5; i++, y += 18) {
            ItemStack s = items[i];
            if (s == null) { if (editing) Gui.drawRect(2, y, 18, y + 16, 0x40FFFFFF); continue; }
            mc.getRenderItem().renderItemAndEffectIntoGUI(s, 2, y);
            mc.getRenderItem().renderItemOverlayIntoGUI(mc.fontRendererObj, s, 2, y, null);
        }
        RenderHelper.disableStandardItemLighting();
        GlStateManager.disableLighting();
        GlStateManager.enableBlend();
        if (dur.b()) {
            y = 1;
            for (int i = start; i < 5; i++, y += 18) {
                ItemStack s = items[i];
                if (s != null && s.isItemStackDamageable())
                    mc.fontRendererObj.drawString(Integer.toString(s.getMaxDamage() - s.getItemDamage()), 22, y + 4, textColor(), shadow.b());
            }
        }
    }
}
