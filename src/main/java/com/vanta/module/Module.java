package com.vanta.module;

import java.util.ArrayList;
import java.util.List;

public abstract class Module {
    private final String name;
    private final Category category;
    private boolean enabled;
    protected final List<Setting> settings = new ArrayList<>();

    public Module(String name, Category category) {
        this.name = name;
        this.category = category;
    }

    public String getName() { return name; }
    public Category getCategory() { return category; }
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean e) {
        if (enabled != e) {
            enabled = e;
            onToggle();
        }
    }
    public void toggle() { setEnabled(!enabled); }
    protected void onToggle() {}
    public void onTick() {}
    protected Setting add(Setting s) { settings.add(s); return s; }
    public List<Setting> getSettings() { return settings; }

    public static class Setting {
        public final String name;
        public Object value;
        public final Object min, max, step;

        public Setting(String name, Object v, Object mn, Object mx, Object st) {
            this.name = name;
            this.value = v;
            this.min = mn;
            this.max = mx;
            this.step = st;
        }
        public Setting(String name, Object v) {
            this(name, v, null, null, null);
        }
    }
}
