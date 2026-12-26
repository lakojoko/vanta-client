package com.vanta.module;

import com.vanta.module.combat.*;
import com.vanta.module.visual.*;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    public static final List<Module> MODULES = new ArrayList<>();

    public static void init() {
        MODULES.add(new KillAura());
        MODULES.add(new TriggerBot());
        MODULES.add(new Reach());
        MODULES.add(new Crits());
        MODULES.add(new ESP());
        MODULES.add(new FullBright());
        MODULES.add(new Waypoints());
        MODULES.add(new HUD());
    }

    public static void tick() {
        for (Module m : MODULES) if (m.isEnabled()) m.onTick();
    }

    public static <T extends Module> T get(Class<T> clazz) {
        for (Module m : MODULES) if (clazz.isInstance(m)) return clazz.cast(m);
        return null;
    }
}
