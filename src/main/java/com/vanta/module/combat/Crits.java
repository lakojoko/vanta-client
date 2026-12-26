package com.vanta.module.combat;

import com.vanta.module.Module;
import com.vanta.module.Module.Setting;
import com.vanta.module.Category;

import com.vanta.module.*;
import net.minecraft.client.MinecraftClient;

public class Crits extends Module {
    public Crits() { super("Crits", Category.COMBAT); }
    @Override
    public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null && mc.player.isOnGround()) mc.player.jump();
    }
}
