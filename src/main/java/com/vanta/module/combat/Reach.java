package com.vanta.module.combat;

import com.vanta.module.Module;
import com.vanta.module.Module.Setting;
import com.vanta.module.Category;

import com.vanta.module.*;

public class Reach extends Module {
    public final Setting reach = add(new Setting("Reach", 3.5, 3.0, 6.0, 0.1));
    public Reach() { super("Reach", Category.COMBAT); }
}
