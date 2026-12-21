package com.badlionremake.module;

/** Ring buffers of click timestamps; no allocation per click. */
public final class CpsTracker {
    private static final class Clicks {
        final long[] t = new long[64];
        int head, size;
        void add(long now) {
            t[(head + size) % 64] = now;
            if (size < 64) size++; else head = (head + 1) % 64;
        }
        void prune(long now) {
            while (size > 0 && now - t[head] > 1000L) { head = (head + 1) % 64; size--; }
        }
    }

    private static final Clicks LEFT = new Clicks(), RIGHT = new Clicks();

    private CpsTracker() {}

    public static void click(int button) {
        long now = System.currentTimeMillis();
        if (button == 0) LEFT.add(now); else if (button == 1) RIGHT.add(now);
    }

    public static void prune() {
        long now = System.currentTimeMillis();
        LEFT.prune(now); RIGHT.prune(now);
    }

    public static int left() { return LEFT.size; }
    public static int right() { return RIGHT.size; }
}
