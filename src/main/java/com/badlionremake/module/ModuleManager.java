package com.badlionremake.module;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ModuleManager {
    private static final List<Module> ALL = new ArrayList<Module>();
    public static final FreelookModule FREELOOK = new FreelookModule();
    public static final CrosshairModule CROSSHAIR = new CrosshairModule();
    public static final SprintModule SPRINT = new SprintModule();
    public static final MotionBlurModule MOTION_BLUR = new MotionBlurModule();

    static {
        ALL.add(new FpsModule());
        ALL.add(new CpsModule());
        ALL.add(new KeystrokesModule());
        ALL.add(new CoordsModule());
        ALL.add(new PingModule());
        ALL.add(new ArmorModule());
        ALL.add(new PotionsModule());
        ALL.add(new DirectionModule());
        ALL.add(SPRINT);
        ALL.add(FREELOOK);
        ALL.add(CROSSHAIR);
        ALL.add(MOTION_BLUR);
    }

    private ModuleManager() {}

    public static List<Module> all() { return Collections.unmodifiableList(ALL); }
}
