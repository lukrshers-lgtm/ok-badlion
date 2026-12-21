package com.badlionremake.module;

/** One configurable value. Everything is stored as an int so persistence stays trivial. */
public class Setting {
    public enum Type { BOOL, INT, CHOICE }

    public final String key, label;
    public final Type type;
    public final int def, min, max, step;
    public final String[] options;
    public int value;

    private Setting(String key, String label, Type type, int def, int min, int max, int step, String[] options) {
        this.key = key; this.label = label; this.type = type;
        this.def = def; this.min = min; this.max = max; this.step = step; this.options = options;
        this.value = def;
    }

    public static Setting bool(String key, String label, boolean def) {
        return new Setting(key, label, Type.BOOL, def ? 1 : 0, 0, 1, 1, null);
    }

    public static Setting integer(String key, String label, int def, int min, int max, int step) {
        return new Setting(key, label, Type.INT, def, min, max, step, null);
    }

    public static Setting choice(String key, String label, int def, String[] options) {
        return new Setting(key, label, Type.CHOICE, def, 0, options.length - 1, 1, options);
    }

    public boolean b() { return value != 0; }

    public void set(int v) {
        if (type == Type.BOOL) value = v != 0 ? 1 : 0;
        else value = Math.max(min, Math.min(max, v));
    }

    public void reset() { value = def; }

    public void next() {
        if (type == Type.BOOL) value = 1 - value;
        else { value += step; if (value > max) value = min; }
    }

    public void prev() {
        if (type == Type.BOOL) value = 1 - value;
        else { value -= step; if (value < min) value = max; }
    }

    public String display() {
        switch (type) {
            case BOOL: return label + ": " + (value != 0 ? "ON" : "OFF");
            case CHOICE: return label + ": " + options[value];
            default: return label + ": " + value;
        }
    }
}
