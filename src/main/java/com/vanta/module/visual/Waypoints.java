package com.vanta.module.visual;

import com.vanta.module.Module;
import com.vanta.module.Module.Setting;
import com.vanta.module.Category;

import com.vanta.module.*;

import java.util.ArrayList;
import java.util.List;

public class Waypoints extends Module {
    public static class WP {
        public final double x, y, z;
        public final String name;
        public WP(double x, double y, double z, String name) {
            this.x = x; this.y = y; this.z = z; this.name = name;
        }
    }
    public static final List<WP> LIST = new ArrayList<>();
    public final Setting showDistance = add(new Setting("ShowDistance", true));

    public Waypoints() { super("Waypoints", Category.VISUAL); }
}
