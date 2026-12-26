package com.vanta.ui;

import com.vanta.module.Category;
import com.vanta.module.Module;
import com.vanta.module.ModuleManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

import java.util.ArrayList;
import java.util.List;

public class ClickGUI {
    public static boolean open = false;
    public static boolean snowEnabled = true;

    private static Category currentCategory = Category.COMBAT;
    private static Module expandedModule = null;

    private static final List<Snowflake> snowflakes = new ArrayList<>();
    private static boolean initialized = false;

    public static void toggle() {
        open = !open;
        if (open) playSound();
    }

    public static void playSound() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null) {
            mc.player.playSound(net.minecraft.sound.SoundEvents.UI_BUTTON_CLICK.value(), 0.5f, 1.0f);
        }
    }

    private static void initSnow() {
        if (initialized) return;
        initialized = true;
        for (int i = 0; i < 80; i++) {
            snowflakes.add(new Snowflake());
        }
    }

    public static void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        if (!open) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        int w = mc.getWindow().getScaledWidth();
        int h = mc.getWindow().getScaledHeight();

        initSnow();

        // Фон
        ctx.fill(0, 0, w, h, 0x66000000);

        // Снег
        if (snowEnabled) {
            for (Snowflake s : snowflakes) s.render(ctx, w, h);
        }

        // Основная панель
        int panelW = 520;
        int panelH = 380;
        int px = (w - panelW) / 2;
        int py = (h - panelH) / 2;

        // Полупрозрачный фон панели (стекло)
        ctx.fill(px, py, px + panelW, py + panelH, 0xCC151821);
        // Обводка
        ctx.fill(px, py, px + panelW, py + 1, 0xFF7C5CFF);ctx.fill(px, py + panelH - 1, px + panelW, py + panelH, 0xFF7C5CFF);ctx.fill(px, py, px + 1, py + panelH, 0xFF7C5CFF);ctx.fill(px + panelW - 1, py, px + panelW, py + panelH, 0xFF7C5CFF);;

        // Заголовок
        ctx.drawTextWithShadow(mc.textRenderer, "§d§lVANTA §7Client", px + 16, py + 12, 0xFFFFFF);
        ctx.drawTextWithShadow(mc.textRenderer, "§7Right Shift — закрыть", px + panelW - 150, py + 12, 0xAAAAAA);

        // Вкладки категорий
        int tabX = px + 16;
        int tabY = py + 40;
        for (Category cat : Category.values()) {
            boolean active = cat == currentCategory;
            String name = cat.name().charAt(0) + cat.name().substring(1).toLowerCase();
            int color = active ? 0x7C5CFF : 0x505060;
            ctx.fill(tabX, tabY, tabX + 92, tabY + 24, active ? 0xEE7C5CFF : 0xAA1A1D28);
            ctx.drawTextWithShadow(mc.textRenderer, name, tabX + 12, tabY + 8, 0xFFFFFF);
            if (mouseX >= tabX && mouseX <= tabX + 92 && mouseY >= tabY && mouseY <= tabY + 24 && clicked) {
                currentCategory = cat;
                expandedModule = null;
                playSound();
            }
            tabX += 98;
        }

        // Список модулей категории
        int listX = px + 16;
        int listY = py + 80;
        int modIndex = 0;
        for (Module m : ModuleManager.MODULES) {
            if (m.getCategory() != currentCategory) continue;
            int by = listY + modIndex * 26;

            // Кнопка модуля
            ctx.fill(listX, by, listX + 220, by + 22, m.isEnabled() ? 0xEE5F3DFF : 0xAA1A1D28);
            ctx.fill(listX, by, listX + 220, by + 1, m.isEnabled();ctx.fill(listX, by + 22 - 1, listX + 220, by + 22, m.isEnabled();ctx.fill(listX, by, listX + 1, by + 22, m.isEnabled();ctx.fill(listX + 220 - 1, by, listX + 220, by + 22, m.isEnabled(); ? 0xFF9B7BFF : 0xFF333340);
            ctx.drawTextWithShadow(mc.textRenderer, m.getName(), listX + 8, by + 7, 0xFFFFFF);

            if (mouseX >= listX && mouseX <= listX + 220 && mouseY >= by && mouseY <= by + 22 && clicked) {
                m.toggle();
                playSound();
            }

            // Кнопка настроек (если есть)
            if (!m.getSettings().isEmpty()) {
                int sx = listX + 226;
                ctx.fill(sx, by, sx + 60, by + 22, 0xAA1A1D28);
                ctx.fill(sx, by, sx + 60, by + 1, 0xFF333340);ctx.fill(sx, by + 22 - 1, sx + 60, by + 22, 0xFF333340);ctx.fill(sx, by, sx + 1, by + 22, 0xFF333340);ctx.fill(sx + 60 - 1, by, sx + 60, by + 22, 0xFF333340);;
                ctx.drawTextWithShadow(mc.textRenderer, "⚙", sx + 24, by + 6, 0xFFAAAAAA);
                if (mouseX >= sx && mouseX <= sx + 60 && mouseY >= by && mouseY <= by + 22 && clicked) {
                    expandedModule = (expandedModule == m) ? null : m;
                    playSound();
                }
            }
            modIndex++;
        }

        // Настройки выбранного модуля
        if (expandedModule != null) {
            int settingsX = px + 300;
            int settingsY = py + 80;
            ctx.fill(settingsX, settingsY, settingsX + 200, py + panelH - 24, 0xBB1A1D28);
            ctx.fill(settingsX, settingsY, settingsX + 200, settingsY + 1, 0xFF7C5CFF);ctx.fill(settingsX, settingsY + panelH - 104 - 1, settingsX + 200, settingsY + panelH - 104, 0xFF7C5CFF);ctx.fill(settingsX, settingsY, settingsX + 1, settingsY + panelH - 104, 0xFF7C5CFF);ctx.fill(settingsX + 200 - 1, settingsY, settingsX + 200, settingsY + panelH - 104, 0xFF7C5CFF);;
            ctx.drawTextWithShadow(mc.textRenderer, "§d" + expandedModule.getName(), settingsX + 10, settingsY + 8, 0xFFFFFF);

            int sy = settingsY + 28;
            for (Module.Setting s : expandedModule.getSettings()) {
                ctx.drawTextWithShadow(mc.textRenderer, s.name, settingsX + 10, sy, 0xFFAAAAAA);
                if (s.value instanceof Boolean b) {
                    ctx.fill(settingsX + 150, sy - 2, settingsX + 190, sy + 14, b ? 0xFF5F3DFF : 0xFF333340);
                    ctx.drawTextWithShadow(mc.textRenderer, b ? "ON" : "OFF", settingsX + 158, sy + 1, 0xFFFFFF);
                    if (mouseX >= settingsX + 150 && mouseX <= settingsX + 190 && mouseY >= sy - 2 && mouseY <= sy + 14 && clicked) {
                        s.value = !b;
                        playSound();
                    }
                } else if (s.value instanceof Number num) {
                    double min = s.min instanceof Number ? ((Number)s.min).doubleValue() : 0;
                    double max = s.max instanceof Number ? ((Number)s.max).doubleValue() : 100;
                    double step = s.step instanceof Number ? ((Number)s.step).doubleValue() : 1;
                    ctx.drawTextWithShadow(mc.textRenderer, String.format("%.2f", num.doubleValue()), settingsX + 120, sy, 0xFFFFFF);
                    if (mouseX >= settingsX && mouseX <= settingsX + 200 && mouseY >= sy - 2 && mouseY <= sy + 14 && clicked) {
                        double newVal = num.doubleValue() + step;
                        if (newVal > max) newVal = min;
                        s.value = newVal;
                        playSound();
                    }
                }
                sy += 24;
            }
        }

        // Обработка клика (сбрасываем)
        clicked = false;
    }

    public static boolean clicked = false;

    public static void onMouseClick(int button) {
        if (open && button == 0) clicked = true;
    }

    private static class Snowflake {
        float x, y, size, speed, drift, alpha;

        Snowflake() {
            x = (float)(Math.random() * 1000);
            y = (float)(Math.random() * 1000);
            size = 1 + (float)Math.random() * 3;
            speed = 0.3f + (float)Math.random() * 1.2f;
            drift = (float)(Math.random() * 0.4 - 0.2);
            alpha = 0.4f + (float)Math.random() * 0.5f;
        }

        void render(DrawContext ctx, int w, int h) {
            y += speed;
            x += drift;
            if (y > h) { y = -5; x = (float)(Math.random() * w); }
            if (x > w) x = 0;
            if (x < 0) x = w;
            int a = (int)(alpha * 255) << 24;
            int color = a | 0xFFFFFF;
            ctx.fill((int)x, (int)y, (int)(x + size), (int)(y + size), color);
        }
    }
}
