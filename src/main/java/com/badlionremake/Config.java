package com.badlionremake;

import com.badlionremake.module.Module;
import com.badlionremake.module.ModuleManager;
import com.badlionremake.module.Setting;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/** Plain .properties persistence: config/badlionremake.properties. Loaded once, saved when a screen closes. */
public final class Config {
    public static boolean mainMenu = true, pauseMenu = true, loading = true;
    public static int bgAlpha = 55;
    private static File file;

    private Config() {}

    public static void init(File configDir) {
        file = new File(configDir, "badlionremake.properties");
        load();
    }

    private static int num(Properties p, String k, int def) {
        try { return Integer.parseInt(p.getProperty(k, Integer.toString(def)).trim()); }
        catch (NumberFormatException e) { return def; }
    }

    public static void load() {
        Properties p = new Properties();
        if (file != null && file.exists()) {
            FileInputStream in = null;
            try { in = new FileInputStream(file); p.load(in); }
            catch (IOException e) { BadlionRemake.LOG.warn("Could not read config", e); }
            finally { if (in != null) try { in.close(); } catch (IOException ignored) {} }
        }
        mainMenu = Boolean.parseBoolean(p.getProperty("global.mainMenu", "true"));
        pauseMenu = Boolean.parseBoolean(p.getProperty("global.pauseMenu", "true"));
        loading = Boolean.parseBoolean(p.getProperty("global.loading", "true"));
        bgAlpha = Math.max(0, Math.min(100, num(p, "global.bgAlpha", 55)));
        for (Module m : ModuleManager.all()) {
            m.enabled = Boolean.parseBoolean(p.getProperty(m.id + ".enabled", Boolean.toString(m.enabled)));
            if (m.hud) { m.x = num(p, m.id + ".x", m.x); m.y = num(p, m.id + ".y", m.y); }
            for (Setting s : m.settings) s.set(num(p, m.id + "." + s.key, s.value));
        }
    }

    public static void save() {
        if (file == null) return;
        Properties p = new Properties();
        p.setProperty("global.mainMenu", Boolean.toString(mainMenu));
        p.setProperty("global.pauseMenu", Boolean.toString(pauseMenu));
        p.setProperty("global.loading", Boolean.toString(loading));
        p.setProperty("global.bgAlpha", Integer.toString(bgAlpha));
        for (Module m : ModuleManager.all()) {
            p.setProperty(m.id + ".enabled", Boolean.toString(m.enabled));
            if (m.hud) { p.setProperty(m.id + ".x", Integer.toString(m.x)); p.setProperty(m.id + ".y", Integer.toString(m.y)); }
            for (Setting s : m.settings) p.setProperty(m.id + "." + s.key, Integer.toString(s.value));
        }
        FileOutputStream out = null;
        try {
            file.getParentFile().mkdirs();
            out = new FileOutputStream(file);
            p.store(out, "Badlion Client Remake");
        } catch (IOException e) { BadlionRemake.LOG.warn("Could not save config", e); }
        finally { if (out != null) try { out.close(); } catch (IOException ignored) {} }
    }
}
