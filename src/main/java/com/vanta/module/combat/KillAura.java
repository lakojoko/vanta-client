package com.vanta.module.combat;

import com.vanta.module.Module;
import com.vanta.module.Module.Setting;
import com.vanta.module.Category;

import com.vanta.module.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;

public class KillAura extends Module {
    private final Setting range  = add(new Setting("Range", 3.2, 1.0, 6.0, 0.1));
    private final Setting cps    = add(new Setting("CPS", 8.0, 1.0, 16.0, 1.0));
    private final Setting jitter = add(new Setting("Jitter", 15.0, 0.0, 60.0, 5.0));
    private final Setting smooth = add(new Setting("Smooth", 0.35, 0.05, 1.0, 0.05));

    private long last;
    private float yaw, pitch;

    public KillAura() { super("KillAura", Category.COMBAT); }

    @Override
    public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return;
        if (mc.currentScreen != null) return;

        Entity target = find(mc);
        if (target == null) return;

        double dx = target.getX() - mc.player.getX();
        double dy = (target.getY() + target.getHeight() * 0.7)
                  - (mc.player.getY() + mc.player.getStandingEyeHeight());
        double dz = target.getZ() - mc.player.getZ();
        float tYaw = (float)(Math.toDegrees(Math.atan2(dz, dx)) - 90);
        float tPitch = (float)(-Math.toDegrees(Math.atan2(dy, Math.hypot(dx, dz))));
        float k = ((Number)smooth.value).floatValue();
        yaw = lerpAngle(yaw, tYaw, k);
        pitch = lerpAngle(pitch, tPitch, k);
        mc.player.setYaw(yaw);
        mc.player.setPitch(pitch);

        long now = System.currentTimeMillis();
        long delay = (long)(1000.0 / ((Number)cps.value).doubleValue()
                          + (Math.random() * ((Number)jitter.value).doubleValue() * 2
                             - ((Number)jitter.value).doubleValue()));
        if (now - last >= Math.max(50, delay)) {
            mc.interactionManager.attackEntity(mc.player, target);
            mc.player.swingHand(Hand.MAIN_HAND);
            last = now;
        }
    }

    private Entity find(MinecraftClient mc) {
        double r = ((Number)range.value).doubleValue();
        Entity best = null; double bestDist = r * r;
        for (Entity e : mc.world.getEntities()) {
            if (e == mc.player || !e.isAlive()) continue;
            if (!(e instanceof PlayerEntity)) continue;
            double d = mc.player.squaredDistanceTo(e);
            if (d <= bestDist) { bestDist = d; best = e; }
        }
        return best;
    }

    private static float lerpAngle(float from, float to, float t) {
        float diff = ((to - from + 540) % 360) - 180;
        return from + diff * t;
    }
}
