package com.vanta.module.combat;

import com.vanta.module.Module;
import com.vanta.module.Module.Setting;
import com.vanta.module.Category;

import com.vanta.module.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.Hand;

public class TriggerBot extends Module {
    private final Setting range = add(new Setting("Range", 3.0, 1.0, 5.0, 0.1));
    private final Setting delay = add(new Setting("Delay", 120, 40, 400, 10));
    private long last;

    public TriggerBot() { super("TriggerBot", Category.COMBAT); }

    @Override
    public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.currentScreen != null) return;
        Entity hit = mc.targetedEntity;
        if (hit == null || !hit.isAlive()) return;
        if (mc.player.squaredDistanceTo(hit) > Math.pow(((Number)range.value).doubleValue(), 2)) return;
        long now = System.currentTimeMillis();
        if (now - last >= ((Number)delay.value).longValue() + (long)(Math.random() * 40)) {
            mc.interactionManager.attackEntity(mc.player, hit);
            mc.player.swingHand(Hand.MAIN_HAND);
            last = now;
        }
    }
}
