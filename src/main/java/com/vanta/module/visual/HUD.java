package com.vanta.module.visual;

import com.vanta.module.*;

public class HUD extends Module {
    public final Setting showFPS = add(new Setting("ShowFPS", true));
    public final Setting showCPS = add(new Setting("ShowCPS", true));
    public HUD() { super("HUD", Category.VISUAL); }
}
